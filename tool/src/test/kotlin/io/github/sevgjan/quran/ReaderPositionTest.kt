package io.github.sevgjan.quran

import kotlin.test.Test
import kotlin.test.assertEquals

class ReaderPositionTest {
    private val last = AyahRef(1, 7)
    private val next = AyahRef(2, 1)
    private val listening = ReaderPosition(1).update(last, true, null)

    @Test
    fun followsPlaybackAcrossBoundariesInBothDirections() {
        val advanced = listening.update(next, true, null)
        assertEquals(ReaderPosition(2, next), advanced)
        assertEquals(listening, advanced.update(last, true, null))
        assertEquals(ReaderPosition(2), advanced.update(null, true, null))
    }

    @Test
    fun browsingElsewhereDoesNotFollowAudio() {
        val browsing = ReaderPosition(3).update(last, true, null)
        assertEquals(ReaderPosition(3), browsing.update(next, true, null))
        assertEquals(ReaderPosition(1), ReaderPosition(1).update(next, true, null))
    }

    @Test
    fun disabledAdvanceAndRepeatStayOnTheCurrentSurah() {
        assertEquals(ReaderPosition(1), listening.update(next, false, null))
        assertEquals(listening, listening.update(next, true, last))
    }
}
