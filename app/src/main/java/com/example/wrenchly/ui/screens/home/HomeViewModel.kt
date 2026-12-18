package com.example.wrenchly.ui.screens.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.wrenchly.ui.navigation.NavigationItem

class HomeViewModel : ViewModel() {
    private val _selectedNavigationItem =
        MutableLiveData(NavigationItem.HOME)

    val selectedNavigationItem: LiveData<String> =
        _selectedNavigationItem

    fun onNavigationItemSelected(item: String) {
        _selectedNavigationItem.value = item
    }
}