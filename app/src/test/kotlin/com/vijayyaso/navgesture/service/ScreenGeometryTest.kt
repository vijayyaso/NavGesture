// Copyright (C) 2026  Henrique Almeida <me@h3nc4.com>
//
// This file is part of HyperGesture.
//
// This program is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program.  If not, see <https://www.gnu.org/licenses/>.

package com.vijayyaso.navgesture.service

import com.vijayyaso.navgesture.gesture.ScreenEdge
import org.junit.Assert.assertEquals
import org.junit.Test

class ScreenGeometryTest {

    private val portrait = ScreenGeometry(1080, 2400, 2.625f, navLeftPx = 0, navRightPx = 0, navBottomPx = 126)
    private val landscape = ScreenGeometry(2400, 1080, 2.625f, navLeftPx = 0, navRightPx = 126, navBottomPx = 0)

    @Test
    fun `the bottom strip stands above the navigation buttons`() {
        val geometry = portrait.copy(buttonsBottomPx = 126)
        assertEquals(126, geometry.stripOffsetPx(ScreenEdge.BOTTOM))
        assertEquals(52, geometry.stripThicknessPx(ScreenEdge.BOTTOM, touchPx = 52))
    }

    @Test
    fun `a gesture bar has no buttons, so the strip covers it to the screen edge`() {
        assertEquals(0, portrait.stripOffsetPx(ScreenEdge.BOTTOM))
        assertEquals(178, portrait.stripThicknessPx(ScreenEdge.BOTTOM, touchPx = 52))
    }

    @Test
    fun `buttons on the right in landscape move only the right strip`() {
        val geometry = landscape.copy(buttonsRightPx = 126)
        assertEquals(126, geometry.stripOffsetPx(ScreenEdge.RIGHT))
        assertEquals(52, geometry.stripThicknessPx(ScreenEdge.RIGHT, touchPx = 52))
        assertEquals(0, geometry.stripOffsetPx(ScreenEdge.LEFT))
        assertEquals(0, geometry.stripOffsetPx(ScreenEdge.BOTTOM))
    }

    @Test
    fun `buttons on the left move only the left strip`() {
        val geometry = landscape.copy(navRightPx = 0, navLeftPx = 126, buttonsLeftPx = 126)
        assertEquals(126, geometry.stripOffsetPx(ScreenEdge.LEFT))
        assertEquals(52, geometry.stripThicknessPx(ScreenEdge.LEFT, touchPx = 52))
        assertEquals(0, geometry.stripOffsetPx(ScreenEdge.RIGHT))
    }
}
