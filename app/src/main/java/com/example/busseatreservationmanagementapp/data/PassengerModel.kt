package com.example.busseatreservationmanagementapp.data

import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.busseatreservationmanagementapp.models.Passenger
import com.example.busseatreservationmanagementapp.navigation.ROUTE_PASSENGERS_LIST
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

class PassengerViewModel : ViewModel() {

    private val cloudinaryUrl = "https://api.cloudinary.com/v1_1/dkpz1iv06/image/upload"
    private val uploadPreset = "image_folder"

    private val _passengers = mutableStateListOf<Passenger>()
    val passengers: List<Passenger> get() = _passengers

    fun uploadPassenger(
        imageUri: Uri?,
        name: String,
        age: String,
        phone: String,
        gender: String,
        date_of_traveling: String,
        context: Context,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (name.isBlank() || age.isBlank() || phone.isBlank() || gender.isBlank() || date_of_traveling.isBlank()) {
            onError("All fields are required")
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) }

                val ref = FirebaseDatabase.getInstance()
                    .getReference("Passengers")
                    .push()

                val passengerData = Passenger(
                    id = ref.key,
                    name = name,
                    age = age,
                    phone = phone,
                    gender = gender,
                    date_of_traveling = date_of_traveling,
                    imageUrl = imageUrl
                )

                ref.setValue(passengerData).await()

                withContext(Dispatchers.Main) {
                    onSuccess()
                }

            } catch (e: Exception) {
                Log.e("UPLOAD_ERROR", e.toString())
                withContext(Dispatchers.Main) {
                    onError(e.message ?: "Passenger not saved")
                }
            }
        }
    }

    private suspend fun uploadToCloudinary(
        context: Context,
        uri: Uri
    ): String = withContext(Dispatchers.IO) {
        val fileBytes = context.contentResolver.openInputStream(uri)?.use {
            it.readBytes()
        } ?: throw Exception("Failed to read image")

        val requestBody = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart(
                "file",
                "image.jpg",
                fileBytes.toRequestBody("image/*".toMediaTypeOrNull())
            )
            .addFormDataPart("upload_preset", uploadPreset)
            .build()

        val request = Request.Builder()
            .url(cloudinaryUrl)
            .post(requestBody)
            .build()

        val client = OkHttpClient()
        val response = client.newCall(request).execute()

        if (!response.isSuccessful) {
            throw Exception("Image upload failed: ${response.code}")
        }

        val responseBody = response.body?.string()
        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody ?: "")
            ?.groupValues
            ?.get(1)

        return@withContext secureUrl
            ?: throw Exception("Failed to extract image URL")
    }

    fun fetchPassengers(context: Context) {
        val ref = FirebaseDatabase.getInstance().getReference("Passengers")
        ref.get()
            .addOnSuccessListener { snapshot ->
                _passengers.clear()
                for (child in snapshot.children) {
                    val passenger = child.getValue(Passenger::class.java)
                    passenger?.let {
                        it.id = child.key
                        _passengers.add(it)
                    }
                }
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to load passengers", Toast.LENGTH_LONG).show()
            }
    }

    fun deletePassenger(passengerId: String, context: Context) {
        val ref = FirebaseDatabase.getInstance().getReference("Passengers").child(passengerId)
        ref.removeValue().addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(context, "Deleted successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Delete failed", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun updatePassenger(
        passengerId: String,
        imageUri: Uri?,
        name: String,
        gender: String,
        nationality: String,
        age: String,
        phone: String,
        date_of_traveling: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) }

                val ref = FirebaseDatabase.getInstance()
                    .getReference("Passengers")
                    .child(passengerId)

                val updates = mutableMapOf<String, Any?>(
                    "name" to name,
                    "gender" to gender,
                    "nationality" to nationality,
                    "age" to age,
                    "phone" to phone,
                    "date_of_traveling" to date_of_traveling
                )
                
                if (imageUrl != null) {
                    updates["imageUrl"] = imageUrl
                }

                ref.updateChildren(updates).await()

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Updated successfully", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
