package ru.sochasapps.vk_education_create_ui.domain.appdetails

import jakarta.inject.Inject

class ToggleWishlistUseCase @Inject constructor(
    private val appDetailsRepository: AppDetailsRepository
) {
    suspend operator fun invoke(id: String) {
        appDetailsRepository.toggleWishlist(id)
    }
}
