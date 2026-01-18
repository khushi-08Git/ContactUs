package com.example.linkup

import android.media.Image
import android.provider.ContactsContract.CommonDataKinds.Email
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true) val id:Int,
    val image: String,
    val name : String,
    val phoneNumber: String,
    val email: String

)
