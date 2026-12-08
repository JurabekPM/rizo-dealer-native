package com.example.dealerappnative.model

/** Read-only display contract. Each catalog supplies its OWN quantity limit; no saving rules live here. */
internal interface PickerProduct {
    val id: String
    val name: String
    val price: Long
    val stock: Int
    val photo: Int?
    val article: String? get() = null
    val barcode: String? get() = null
    val previousPrice: Long? get() = null
}

internal fun PickerProduct.matchesCatalogQuery(query: String): Boolean =
    name.contains(query, ignoreCase = true) || id.contains(query, ignoreCase = true) ||
        article?.contains(query, ignoreCase = true) == true ||
        barcode?.contains(query, ignoreCase = true) == true
