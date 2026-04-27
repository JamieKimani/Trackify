package com.example.subscriptionstracker.models

data class SubscriptionViewModel(
    var subscriptionId: String = "",
    var subscriptionName: String = "",
    var subscriptionAmount: String = "",
    var subscriptionDate: String = "",
    var expiryDate: String = "",
    var nextrenewalDate: String = ""
)
