package com.sherov.pz11

import com.sherov.pz11.logic.MAX_TITLE_LENGTH
import com.sherov.pz11.logic.checkTitle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TaskTest {
    @Test
    fun emptyTitleIsRejected() {
        assertEquals("Введите текст задачи", checkTitle(""))
        assertEquals("Введите текст задачи", checkTitle("   "))
    }

    @Test
    fun tooLongTitleIsRejected() {
        assertEquals("Не больше $MAX_TITLE_LENGTH символов", checkTitle("а".repeat(MAX_TITLE_LENGTH + 1)))
    }

    @Test
    fun normalTitleIsAccepted() {
        assertNull(checkTitle("Купить хлеб"))
        assertNull(checkTitle("а".repeat(MAX_TITLE_LENGTH)))
    }
}
