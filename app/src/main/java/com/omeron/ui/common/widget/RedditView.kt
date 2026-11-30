package com.omeron.ui.common.widget

import android.content.Context
import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.style.BackgroundColorSpan
import android.util.AttributeSet
import android.view.View
import android.widget.HorizontalScrollView
import androidx.annotation.ColorInt
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.core.view.children
import androidx.core.view.descendants
import com.google.android.material.color.MaterialColors
import com.omeron.data.model.Block.*
import com.omeron.data.model.HtmlBlock
import com.omeron.data.model.RedditText
import com.omeron.util.ClickableMovementMethod

class RedditView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayoutCompat(context, attrs, defStyleAttr), ClickableMovementMethod.OnClickListener {

    interface OnLinkClickListener {
        fun onLinkClick(link: String)

        fun onLinkLongClick(link: String)
    }

    private val childParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)

    private val clickableMovementMethod = ClickableMovementMethod(this)

    private var onLinkClickListener: OnLinkClickListener? = null

    init {
        orientation = VERTICAL
    }

    fun setText(redditText: RedditText) {
        removeAllViews()

        val blocks = redditText.blocks
        for (block in blocks) {
            when (block.type) {
                HtmlBlock.BlockType.TEXT -> {
                    addText(block.block as TextBlock)
                }
                HtmlBlock.BlockType.CODE -> {
                    addCode(block.block as TextBlock)
                }
                HtmlBlock.BlockType.TABLE -> {
                    addTable(block.block as TableBlock)
                }
            }
        }
    }

    /** Makes the text shown now selectable. Call it again after each [setText]. */
    fun enableSelection() {
        descendants.filterIsInstance<RedditTextView>().forEach { it.enableSelection() }
    }

    fun setPreviewText(textBlock: TextBlock) {
        removeAllViews()
        addText(textBlock)
    }

    fun setTextColor(@ColorInt color: Int) {
        for (child in children) {
            if (child is RedditTextView) {
                child.setTextColor(color)
            }
        }
    }

    /**
     * Marks every case-insensitive occurrence of [query] in the text and code blocks. Tables are
     * left alone because their cells are separate views. A blank [query] clears the marks.
     */
    fun highlight(query: String) {
        val highlightColor = MaterialColors.getColor(
            this,
            com.google.android.material.R.attr.colorTertiaryContainer,
            Color.YELLOW
        )
        for (textView in textViewsIncludingCode()) {
            val marked = SpannableString(textView.text)
            marked.getSpans(0, marked.length, FindHighlightSpan::class.java).forEach {
                marked.removeSpan(it)
            }
            if (query.isNotBlank()) {
                var matchStart = marked.indexOf(query, ignoreCase = true)
                while (matchStart >= 0) {
                    val matchEnd = matchStart + query.length
                    marked.setSpan(
                        FindHighlightSpan(highlightColor),
                        matchStart,
                        matchEnd,
                        Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                    )
                    matchStart = marked.indexOf(query, matchEnd, ignoreCase = true)
                }
            }
            textView.text = marked
        }
    }

    private fun textViewsIncludingCode(): List<RedditTextView> {
        return children.mapNotNull { child ->
            when (child) {
                is RedditTextView -> child
                is HorizontalScrollView -> child.getChildAt(0) as? RedditTextView
                else -> null
            }
        }.toList()
    }

    private class FindHighlightSpan(color: Int) : BackgroundColorSpan(color)

    private fun addText(textBlock: TextBlock) {
        val redditTextView = RedditTextView(context).apply {
            layoutParams = childParams
            text = textBlock.text
            movementMethod = this@RedditView.clickableMovementMethod
        }
        addView(redditTextView)
    }

    private fun addCode(codeBlock: TextBlock) {
        val redditTextView = RedditTextView(context).apply {
            layoutParams = childParams
            text = codeBlock.text
        }
        addView(wrapWithScrollView(redditTextView))
    }

    private fun addTable(tableBlock: TableBlock) {
        addView(wrapWithScrollView(tableBlock.getTableLayout(context, clickableMovementMethod)))
    }

    private fun wrapWithScrollView(view: View): View {
        return HorizontalScrollView(context).apply {
            layoutParams = childParams
            overScrollMode = OVER_SCROLL_NEVER
            isVerticalScrollBarEnabled = false
            isHorizontalScrollBarEnabled = false
            addView(view)
        }
    }

    fun setOnLinkClickListener(onLinkClickListener: OnLinkClickListener?) {
        this.onLinkClickListener = onLinkClickListener
    }

    override fun onLinkClick(link: String) {
        onLinkClickListener?.onLinkClick(link)
    }

    override fun onLinkLongClick(link: String) {
        onLinkClickListener?.onLinkLongClick(link)
    }

    override fun onClick() {
        performClick()
    }

    override fun onLongClick() {
        performLongClick()
    }
}
