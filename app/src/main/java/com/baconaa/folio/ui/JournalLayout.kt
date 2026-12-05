package com.baconaa.folio.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.sp

internal val JournalTypography = Typography().let { base ->
    base.copy(
        headlineSmall = base.headlineSmall.copy(fontFamily = FontFamily.Serif, fontSize = 25.sp, lineHeight = 34.sp),
        titleLarge = base.titleLarge.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.SemiBold,
            fontSize = 23.sp, lineHeight = 32.sp),
        titleMedium = base.titleMedium.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.SemiBold,
            fontSize = 19.sp, lineHeight = 28.sp),
        bodyLarge = base.bodyLarge.copy(fontSize = 16.sp, lineHeight = 27.sp),
        bodyMedium = base.bodyMedium.copy(fontSize = 15.sp, lineHeight = 24.sp),
        bodySmall = base.bodySmall.copy(fontSize = 14.sp, lineHeight = 22.sp),
        labelLarge = base.labelLarge.copy(fontSize = 15.sp, lineHeight = 22.sp),
        labelMedium = base.labelMedium.copy(fontSize = 13.sp, lineHeight = 20.sp),
        labelSmall = base.labelSmall.copy(fontSize = 13.sp, lineHeight = 20.sp),
    )
}

internal fun ColorScheme.journalColors() = copy(
    primary = Color(0xFF785037), primaryContainer = Color(0xFFF0E1D1), onPrimaryContainer = Color(0xFF493423),
    secondary = Color(0xFF705D49), onSurfaceVariant = Color(0xFF655C52), outline = Color(0xFF867A6A),
    surfaceContainerLowest = Color(0xFFFFFDF8), surfaceContainerLow = Color(0xFFF6F1E8),
    surfaceContainer = Color(0xFFF1EADF), surfaceContainerHigh = Color(0xFFEBE3D7),
    surfaceContainerHighest = Color(0xFFE6DDCF),
)

@Composable
internal fun PaperPanel(
    modifier: Modifier = Modifier,
    padding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(padding), verticalArrangement = Arrangement.spacedBy(6.dp), content = content)
    }
}

@Composable
internal fun BrowseLayout(toolsScroll: ScrollState = rememberScrollState(),
    tools: @Composable ColumnScope.() -> Unit, results: @Composable ColumnScope.() -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        val toolsHeight = maxHeight * if (maxHeight >= 600.dp) 0.64f else 0.52f
        Column(Modifier.fillMaxSize()) {
            Column(Modifier.fillMaxWidth().heightIn(max = toolsHeight).verticalScroll(toolsScroll)
                .padding(vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = tools)
            HorizontalDivider()
            results()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ToolDisclosure(label: String, expanded: Boolean, toggle: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(onClick = toggle, modifier = modifier.semantics {
        stateDescription = if (expanded) "已展开" else "已收起"
    }) {
        Text(label)
        Spacer(Modifier.width(4.dp))
        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
    }
}

@Composable
internal fun ToolGrid(content: @Composable () -> Unit) {
    Layout(content = content, modifier = Modifier.fillMaxWidth()) { entries, constraints ->
        val gap = 8.dp.roundToPx()
        val cellWidth = ((constraints.maxWidth - gap) / 2).coerceAtLeast(0)
        val rows = entries.map { it.measure(Constraints.fixedWidth(cellWidth)) }.chunked(2)
        val heights = rows.map { row -> row.maxOf { it.height } }
        layout(constraints.maxWidth, heights.sum()) {
            var top = 0
            rows.forEachIndexed { index, row ->
                row.forEachIndexed { column, entry ->
                    entry.placeRelative(column * (cellWidth + gap), top + (heights[index] - entry.height) / 2)
                }
                top += heights[index]
            }
        }
    }
}

@Composable
internal fun SectionHeading(text: String) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text, style = MaterialTheme.typography.titleMedium)
        HorizontalDivider(Modifier.weight(1f))
    }
}

@Composable
internal fun ReadingNote(text: String, modifier: Modifier = Modifier) {
    Text(text, modifier, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}
