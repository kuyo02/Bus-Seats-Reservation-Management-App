package com.example.busseatreservationmanagementapp.data

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import com.example.busseatreservationmanagementapp.models.Transaction
import com.google.firebase.database.FirebaseDatabase

class PaymentViewModel : ViewModel() {

    fun makePayment(
        passengerId: String,
        amount: String,
        phone: String,
        context: Context,
        onSuccess: () -> Unit
    ) {
        if (amount.isBlank() || phone.isBlank()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val dbRef = FirebaseDatabase.getInstance().getReference("Transactions")
        val id = dbRef.push().key ?: return
        
        // Simulating a transaction ID (e.g., M-Pesa receipt)
        val transactionReceipt = "PAY" + (100000..999999).random().toString()
        
        val transaction = Transaction(
            id = id,
            passengerId = passengerId,
            amount = amount,
            phoneNumber = phone,
            transactionId = transactionReceipt,
            status = "Completed"
        )

        dbRef.child(id).setValue(transaction).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Payment Successful. Receipt: $transactionReceipt", Toast.LENGTH_LONG).show()
                onSuccess()
            } else {
                Toast.makeText(context, "Payment Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
