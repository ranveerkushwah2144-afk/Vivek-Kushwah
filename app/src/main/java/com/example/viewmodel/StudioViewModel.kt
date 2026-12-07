package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppPreferencesRepository
import com.example.data.StudioContentCatalog
import com.example.model.AppLanguage
import com.example.model.ContactFormState
import com.example.model.ResourceCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StudioViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = AppPreferencesRepository(application.applicationContext)

    val language: StateFlow<AppLanguage> = prefsRepo.languageFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppLanguage.EN)

    val bookmarkedIds: StateFlow<Set<String>> = prefsRepo.bookmarkedIdsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptySet())

    private val _selectedCategory = MutableStateFlow(ResourceCategory.ALL)
    val selectedCategory: StateFlow<ResourceCategory> = _selectedCategory.asStateFlow()

    private val _contactForm = MutableStateFlow(ContactFormState())
    val contactForm: StateFlow<ContactFormState> = _contactForm.asStateFlow()

    fun toggleLanguage() {
        val next = if (language.value == AppLanguage.EN) AppLanguage.HI else AppLanguage.EN
        viewModelScope.launch {
            prefsRepo.setLanguage(next)
        }
    }

    fun setLanguage(target: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setLanguage(target)
        }
    }

    fun toggleBookmark(resourceId: String) {
        viewModelScope.launch {
            prefsRepo.toggleBookmark(resourceId)
        }
    }

    fun selectCategory(category: ResourceCategory) {
        _selectedCategory.value = category
    }

    fun preselectServiceForContact(serviceId: String) {
        _contactForm.update { it.copy(selectedServiceId = serviceId) }
    }

    fun updateContactName(value: String) {
        _contactForm.update { it.copy(name = value, nameError = null) }
    }

    fun updateContactInfo(value: String) {
        _contactForm.update { it.copy(contactInfo = value, contactError = null) }
    }

    fun updateSelectedService(serviceId: String) {
        _contactForm.update { it.copy(selectedServiceId = serviceId) }
    }

    fun updateProjectBrief(value: String) {
        _contactForm.update { it.copy(projectBrief = value, briefError = null) }
    }

    fun validateAndFormatInquiry(): Pair<String, String>? {
        val current = _contactForm.value
        val lang = language.value

        val nameErr = if (current.name.isBlank()) {
            if (lang == AppLanguage.HI) "कृपया अपना नाम लिखें" else "Please enter your name"
        } else null

        val contactErr = if (current.contactInfo.isBlank() || current.contactInfo.trim().length < 5) {
            if (lang == AppLanguage.HI) "कृपया मान्य ईमेल या फोन नंबर लिखें" else "Please enter a valid email or phone"
        } else null

        val briefErr = if (current.projectBrief.isBlank() || current.projectBrief.trim().length < 10) {
            if (lang == AppLanguage.HI) "कृपया अपने प्रोजेक्ट के बारे में कम से कम 10 अक्षर लिखें" else "Please describe your request (at least 10 characters)"
        } else null

        if (nameErr != null || contactErr != null || briefErr != null) {
            _contactForm.update {
                it.copy(nameError = nameErr, contactError = contactErr, briefError = briefErr)
            }
            return null
        }

        val serviceTitle = StudioContentCatalog.serviceTitleById(current.selectedServiceId, lang)
        val subject = "[KEVIV AI] Service Inquiry: $serviceTitle — ${current.name.trim()}"
        val body = buildString {
            appendLine("Hello Vivek (KEVIV AI),")
            appendLine()
            appendLine("Name: ${current.name.trim()}")
            appendLine("Contact: ${current.contactInfo.trim()}")
            appendLine("Service: $serviceTitle")
            appendLine()
            appendLine("Project Brief:")
            appendLine(current.projectBrief.trim())
        }
        return subject to body
    }

    fun clearContactErrors() {
        _contactForm.update { it.copy(nameError = null, contactError = null, briefError = null) }
    }

    fun isNetworkAvailable(): Boolean {
        val cm = getApplication<Application>()
            .getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return true
        val network = cm.activeNetwork ?: return false
        val capabilities = cm.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
