package com.example.dealerappnative.ui.components

import com.example.dealerappnative.ui.theme.dealerColor
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.dealerappnative.R
import com.example.dealerappnative.model.PickerProduct
import com.example.dealerappnative.data.historyMoney
import com.example.dealerappnative.ui.theme.DealerDesign
import com.example.dealerappnative.ui.theme.RequestPickerDesign as Design

/** Clear stays inside the input, so typing never changes its width. */
private const val ProductSearchLabel = "Поиск по названию или коду"

@Composable
internal fun RequestPickerSearch(query: String, onQuery: (String) -> Unit) {
    BasicTextField(query, onQuery, singleLine = true, textStyle = Design.body.copy(color = DealerDesign.text),
        cursorBrush = SolidColor(DealerDesign.accent),
        keyboardOptions = KeyboardOptions(autoCorrectEnabled = false),
        modifier = Modifier.fillMaxWidth().height(40.dp)
            .semantics { contentDescription = ProductSearchLabel },
        decorationBox = { input ->
            Row(Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp)).background(DealerDesign.background)
                .padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                DealerIcon(R.drawable.ic_search, size = 24.dp)
                Spacer(Modifier.width(8.dp))
                Box(Modifier.weight(1f)) {
                    if (query.isEmpty()) {
                        Text(ProductSearchLabel, style = Design.body, color = DealerDesign.tertiary,
                            maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    input()
                }
                Spacer(Modifier.width(8.dp))
                if (query.isNotEmpty()) Box(Modifier.size(24.dp).softCardPress { onQuery("") }
                    .semantics { contentDescription = "Очистить поиск" }, contentAlignment = Alignment.Center) {
                    DealerIcon(R.drawable.ic_request_clear, Design.clear)
                } else Spacer(Modifier.width(24.dp))
            }
        })
}

/** A full-width price/action row leaves long titles and quantity controls independent. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun RequestPickerProduct(product: PickerProduct, quantity: Int,
    onStep: (Int) -> Unit, onEditQuantity: () -> Unit,
    unavailableText: String = "Нет в наличии", availableText: String? = "В наличии",
    supportingContent: @Composable ColumnScope.() -> Unit = {}) {
    Column(Modifier.fillMaxWidth()
        .softCardPress(enabled = product.stock > 0 && quantity == 0) { onStep(1) }
        .padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RequestProductThumbnail(product, selected = quantity > 0)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(product.name, style = Design.productTitle, color = DealerDesign.text,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
                product.catalogCodeLabel()?.let { codes ->
                    Text(codes, style = Design.detail, color = DealerDesign.secondary)
                }
                supportingContent()
                if (product.stock <= 0) Text(unavailableText, style = Design.detail,
                    color = DealerDesign.secondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                product.previousPrice?.takeIf { it > product.price }?.let { previous ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        val percent = kotlin.math.round((previous - product.price).toDouble() * 100 / previous).toInt()
                        Box(Modifier.clip(RoundedCornerShape(6.dp)).background(Color.Red)
                            .padding(horizontal = 4.dp, vertical = 1.dp)) {
                            Text("$percent%", style = Design.detail, color = Color.White)
                        }
                        Box {
                            Text(historyMoney(previous) + "/шт", style = Design.detail, color = DealerDesign.text)
                            Box(Modifier.matchParentSize(), contentAlignment = Alignment.Center) {
                                Box(Modifier.fillMaxWidth().height(1.dp).background(dealerColor(Color(0xFFF76659), Color(0xFFFF939D))))
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))
        Row(Modifier.fillMaxWidth().heightIn(min = 40.dp), verticalAlignment = Alignment.CenterVertically) {
            FlowRow(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp),
                itemVerticalAlignment = Alignment.CenterVertically) {
                Text(buildAnnotatedString {
                    append(historyMoney(product.price).removeSuffix(" UZS"))
                    withStyle(Design.unit.toSpanStyle().copy(color = DealerDesign.text)) { append(" UZS/шт") }
                }, style = Design.price, color = DealerDesign.text, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (product.stock > 0 && availableText != null) {
                    Text(availableText, style = Design.detail,
                        color = dealerColor(Color(0xFF167A33), Color(0xFF83D7A3)))
                }
            }
            if (product.stock > 0) {
                Spacer(Modifier.width(12.dp))
                RequestPickerCounter(product, quantity, onStep, onEditQuantity)
            }
        }
    }
}

private fun PickerProduct.catalogCodeLabel(): String? {
    val article = this.article
    val barcode = this.barcode
    return when {
        article != null && barcode != null -> "Артикул: $article · $barcode"
        article != null -> "Артикул: $article"
        barcode != null -> "Штрихкод: $barcode"
        else -> null
    }
}

@Composable
internal fun RequestPickerButton(label: String, enabled: Boolean = true, onClick: () -> Unit) {
    Box(Modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(12.dp))
        .background(if (enabled) DealerDesign.accent else DealerDesign.background)
        .softCardPress(enabled = enabled, onClick = onClick), contentAlignment = Alignment.Center) {
        Text(label, style = Design.button, color = if (enabled) DealerDesign.onAccent else DealerDesign.secondary)
    }
}
