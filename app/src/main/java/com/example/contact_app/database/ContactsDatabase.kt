package com.example.contact_app.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.contact_app.model.Contact

@Database(entities = [Contact::class], version = 1)

abstract class ContactsDatabase: RoomDatabase() {

}