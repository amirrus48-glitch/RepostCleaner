package com.example.repostcleaner

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class RepostAccessibilityService : AccessibilityService() {

    private var lastClick = 0L

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        val packageName = event.packageName?.toString() ?: return

        if (packageName != "com.zhiliaoapp.musically" &&
            packageName != "com.ss.android.ugc.trill") return

        if (System.currentTimeMillis() - lastClick < 2000) return

        val root = rootInActiveWindow ?: return

        val target = findTarget(root) ?: return

        if (target.isEnabled) {
            if (target.performAction(
                    AccessibilityNodeInfo.ACTION_CLICK
                )) {
                lastClick = System.currentTimeMillis()
            }
        }
    }

    private fun findTarget(
        node: AccessibilityNodeInfo
    ): AccessibilityNodeInfo? {

        val text = node.text?.toString()?.trim()
        val labels = listOf(
            "Удалить репост",
            "Remove repost",
            "Remove Repost"
        )

        if (labels.any { it.equals(text, true) }) {
            return node
        }

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findTarget(child)

            if (result != null) return result
        }

        return null
    }

    override fun onInterrupt() {}
}
