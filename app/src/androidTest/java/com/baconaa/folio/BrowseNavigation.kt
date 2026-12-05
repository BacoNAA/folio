package com.baconaa.folio

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule

internal fun ComposeTestRule.clickRecordTool(label: String) = clickInPanel("更多工具", label)

internal fun ComposeTestRule.clickSearchFilter(label: String) = clickInPanel("筛选条件", label)

private fun ComposeTestRule.clickInPanel(panel: String, label: String) {
    val toggle = hasText(panel) and hasClickAction()
    waitUntil(panel, 10_000) { onAllNodes(toggle).fetchSemanticsNodes().isNotEmpty() }
    val button = onNode(toggle)
    if (button.fetchSemanticsNode().config[SemanticsProperties.StateDescription] == "已收起") {
        button.performScrollTo().performClick()
    }
    val action = hasText(label) and hasClickAction() and isEnabled()
    waitUntil(label, 10_000) { onAllNodes(action).fetchSemanticsNodes().isNotEmpty() }
    onNode(action).performScrollTo().assertIsDisplayed().performClick()
}
