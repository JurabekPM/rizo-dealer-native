package com.example.dealerappnative.data

import com.example.dealerappnative.R
import com.example.dealerappnative.model.PickerProduct
import com.example.dealerappnative.model.matchesCatalogQuery

internal data class ReturnCatalogProduct(
    override val name: String, override val price: Long, val available: Int, override val barcode: String,
    val originalQuantity: Int = available, override val photo: Int? = null
) : PickerProduct {
    override val id: String get() = barcode
    override val article: String? get() = returnCatalogArticleByBarcode[barcode]
    override val stock: Int get() = available
    // Stable sample source document, independent of the quantity being returned.
    val orderNumber: String get() = (40_873_230L + barcode.takeLast(4).toLong()).toString()
}

// Known catalog models and the explicit codes of the extended demo rows.
private val returnCatalogArticleByBarcode = mapOf(
    "2300000000001" to "GSR 120-LI",
    "2300000000002" to "D25134K",
    "2300000000006" to "EVN-A200-2",
    "2300000000007" to "EMM-800",
    "2300000000008" to "EMM-200",
    "2300000000009" to "GWS 750",
    "2300000000010" to "4329",
    "2300000000021" to "CXT-12V-2X2AH-BRUSHLESS-CASE-SERVICE-EXTENDED",
    "2300000000022" to "D25134K-SDSPLUS-CASE-DEPTHSTOP-SERVICE-EXTENDED",
)

/** Existing rows retain their previous positions and prices. */
internal val standardReturnCatalog = listOf(
    ReturnCatalogProduct("Дрель-шуруповёрт Bosch GSR 120-LI", 350_000L, 25, "2300000000001", 30),
    ReturnCatalogProduct("Перфоратор DeWalt D25134K", 425_000L, 12, "2300000000002", 15, R.drawable.return_dewalt),
    ReturnCatalogProduct("Аккумуляторная пила Makita CXT", 500_000L, 20, "2300000000003", 24),
    ReturnCatalogProduct("Аккумулятор Makita 12V", 275_000L, 18, "2300000000004", 20),
    ReturnCatalogProduct("Аккумуляторная дрель-шуруповёрт Makita CXT", 500_000L, 20, "2300000000005", 24, R.drawable.return_makita),
    ReturnCatalogProduct("Насос водяной автоматический EPA EVN-A200-2, 200 Вт", 412_500L, 6, "2300000000006", 8),
    ReturnCatalogProduct("Молоток EPA EMM-800, 800 г", 110_000L, 14, "2300000000007", 20),
    ReturnCatalogProduct("Молоток EPA EMM-200, 200 г", 55_000L, 9, "2300000000008", 12),
    ReturnCatalogProduct("Угловая шлифмашина Bosch GWS 750", 680_000L, 7, "2300000000009", 10),
    ReturnCatalogProduct("Электролобзик Makita 4329", 720_000L, 5, "2300000000010", 6),
    ReturnCatalogProduct("Рулетка EPA 5 м", 38_000L, 32, "2300000000011", 40),
    ReturnCatalogProduct("Набор отвёрток EPA, 6 предметов", 125_000L, 16, "2300000000012", 20),
    ReturnCatalogProduct("Плоскогубцы EPA 180 мм", 65_000L, 22, "2300000000013", 30),
    ReturnCatalogProduct("Ключ разводной EPA 250 мм", 98_000L, 11, "2300000000014", 15),
    ReturnCatalogProduct("Диск отрезной по металлу 125 мм", 15_000L, 48, "2300000000015", 60),
    ReturnCatalogProduct("Набор свёрл по металлу, 13 шт", 145_000L, 13, "2300000000016", 18),
    ReturnCatalogProduct("Уровень строительный EPA 60 см", 88_000L, 8, "2300000000017", 10),
    ReturnCatalogProduct("Удлинитель электрический 10 м", 175_000L, 10, "2300000000018", 12),
    ReturnCatalogProduct("Перчатки рабочие усиленные", 22_000L, 45, "2300000000019", 50),
    ReturnCatalogProduct("Набор шестигранных ключей, 9 шт", 79_000L, 17, "2300000000020", 20)
)

// Keep these after the regular catalogs so saved draft positions remain stable.
internal val extendedReturnProducts = listOf(
    ReturnCatalogProduct(
        name = "Расширенный комплект Makita CXT: аккумуляторная дрель-шуруповёрт с бесщёточным двигателем, " +
            "двумя аккумуляторами, кейсом, быстрозажимным патроном и муфтой регулировки момента",
        price = 1_275_000L,
        available = 12,
        barcode = "2300000000021",
        originalQuantity = 15,
        photo = R.drawable.return_makita,
    ),
    ReturnCatalogProduct(
        name = "Расширенный комплект DeWalt D25134K: профессиональный перфоратор SDS-Plus " +
            "с кейсом, сменным патроном, боковой рукояткой и ограничителем глубины",
        price = 1_895_000L,
        available = 3,
        barcode = "2300000000022",
        originalQuantity = 5,
        photo = R.drawable.return_dewalt,
    ),
    ReturnCatalogProduct(
        name = "Расширенный комплект Ryobi ONE+: аккумуляторная дрель-шуруповёрт R18DD3 для работы с деревом и металлом, " +
            "с набором бит, запасным аккумулятором, зарядным устройством и органайзером для оснастки",
        price = 1_475_000L,
        available = 0,
        barcode = "2300000000023",
        originalQuantity = 8,
        photo = R.drawable.request_ryobi,
    ),
)

internal val returnCatalog = standardReturnCatalog + extendedReturnProducts

internal fun returnPickerIndexes(query: String): List<Int> {
    val search = query.trim()
    return returnCatalog.indices.filter { returnCatalog[it].matchesCatalogQuery(search) }
        .sortedBy { returnCatalog[it].available <= 0 }
}

/** Restored drafts can predate catalogue additions; missing positions start unselected. */
internal fun normalizeReturnQuantities(values: List<Int>): List<Int> = returnCatalog.mapIndexed { index, product ->
    values.getOrElse(index) { 0 }.coerceIn(0, product.available)
}

/** Returns keep their own stock limits and draft indexes, independent of request availability. */
internal fun stepReturnPickerQuantity(values: List<Int>, index: Int, step: Int): List<Int> =
    normalizeReturnQuantities(values).toMutableList().apply {
        this[index] = (this[index].toLong() + step).coerceIn(0L, returnCatalog[index].available.toLong()).toInt()
    }

internal fun returnPickerTotal(values: List<Int>): Long = normalizeReturnQuantities(values)
    .mapIndexed { index, quantity -> returnCatalog[index].price * quantity.toLong() }.sum()
