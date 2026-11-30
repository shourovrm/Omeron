package com.omeron.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class RedditTextTest {

    @Test
    fun blocksAreSeparatedByABlankLine() {
        val redditText = RedditText().apply {
            addBlock(Block.TextBlock("Before\n"), HtmlBlock.BlockType.TEXT)
            addBlock(Block.TextBlock("if (a) {\n    b()\n}\n"), HtmlBlock.BlockType.CODE)
        }

        assertEquals("Before\n\nif (a) {\n    b()\n}", redditText.toPlainText())
    }

    @Test
    fun tableCellsAreSeparatedByTabs() {
        val table = Block.TableBlock().apply {
            addRow(row("Name", "Score"))
            addRow(row("Ann", "3"))
        }
        val redditText = RedditText().apply { addBlock(table, HtmlBlock.BlockType.TABLE) }

        assertEquals("Name\tScore\nAnn\t3", redditText.toPlainText())
    }

    @Test
    fun commentWithOnlyAnImageHasNoText() {
        val redditText = RedditText().apply {
            addBlock(Block.TextBlock(Char(0xFFFC).toString()), HtmlBlock.BlockType.TEXT)
        }

        assertEquals("", redditText.toPlainText())
    }

    private fun row(vararg cells: String): Block.TableBlock.Row {
        return Block.TableBlock.Row().apply {
            cells.forEach { addColumn(it) }
        }
    }
}
