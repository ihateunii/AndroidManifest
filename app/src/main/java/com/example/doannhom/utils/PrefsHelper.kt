package com.example.doannhom.utils

import android.content.Context
import com.example.doannhom.models.Booking
import com.example.doannhom.models.Hotel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object PrefsHelper {

    private const val PREFS = "hotel_prefs"
    private const val KEY_USER = "key_user"
    private const val KEY_HOTELS = "key_hotels"
    private const val KEY_BOOKINGS = "key_bookings"

    private val gson = Gson()

    // ---------------- USER LOGIN ----------------

    fun saveUser(context: Context, username: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_USER, username).apply()
    }

    fun getLoggedInUser(context: Context): String? {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_USER, null)
    }

    fun logout(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().remove(KEY_USER).apply()
    }

    // ---------------- HOTELS ----------------

    fun saveHotels(context: Context, hotels: MutableList<Hotel>) {
        val json = gson.toJson(hotels)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_HOTELS, json).apply()
    }

    fun getHotels(context: Context): MutableList<Hotel> {
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_HOTELS, null) ?: return mutableListOf()

        val type = object : TypeToken<MutableList<Hotel>>() {}.type
        return gson.fromJson(json, type)
    }

    // ---------------- BOOKINGS ----------------

    fun saveBookings(context: Context, list: MutableList<Booking>) {
        val json = gson.toJson(list)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_BOOKINGS, json).apply()
    }

    fun getBookings(context: Context): MutableList<Booking> {
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_BOOKINGS, null) ?: return mutableListOf()

        val type = object : TypeToken<MutableList<Booking>>() {}.type
        return gson.fromJson(json, type)
    }
}
