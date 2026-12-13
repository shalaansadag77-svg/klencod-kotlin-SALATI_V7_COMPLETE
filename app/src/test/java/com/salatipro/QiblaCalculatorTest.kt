package com.salatipro

import com.salatipro.core.calculation.QiblaCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QiblaCalculatorTest {

    @Test
    fun sanaaQiblaPointsNorthWestTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(15.3694, 44.1910)
        assertTrue("Expected Sana'a Qibla ~326.5 deg, got $bearing", bearing in 324.0..329.0)
    }

    @Test
    fun riyadhQiblaPointsWestSouthWestTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(24.7136, 46.6753)
        assertTrue("Expected Riyadh Qibla ~244 deg, got $bearing", bearing in 241.0..247.0)
    }

    @Test
    fun madinahQiblaPointsSouthTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(24.4672, 39.6111)
        assertTrue("Expected Madinah Qibla ~176.5 deg, got $bearing", bearing in 174.0..179.0)
    }

    @Test
    fun cairoQiblaPointsSouthEastTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(30.0444, 31.2357)
        assertTrue("Expected Cairo Qibla ~136 deg, got $bearing", bearing in 134.0..138.5)
    }

    @Test
    fun londonQiblaPointsSouthEastTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(51.5072, -0.1276)
        assertTrue("Expected London Qibla ~119 deg, got $bearing", bearing in 117.0..121.0)
    }

    @Test
    fun newYorkQiblaPointsNorthEastTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(40.7128, -74.0060)
        assertTrue("Expected New York Qibla ~58.5 deg, got $bearing", bearing in 56.5..60.5)
    }

    @Test
    fun jakartaQiblaPointsWestNorthWestTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(-6.2088, 106.8456)
        assertTrue("Expected Jakarta Qibla ~295 deg, got $bearing", bearing in 293.0..297.5)
    }

    @Test
    fun sydneyQiblaPointsWestNorthWestTowardsMakkah() {
        val bearing = QiblaCalculator.calculateQiblaDirection(-33.8688, 151.2093)
        assertTrue("Expected Sydney Qibla ~277.5 deg, got $bearing", bearing in 275.0..280.0)
    }

    @Test
    fun magneticToTrueHeadingAppliesDeclinationCorrectly() {
        assertEquals(3.5, QiblaCalculator.magneticToTrueHeading(359.0, 4.5), 0.01)
        assertEquals(357.0, QiblaCalculator.magneticToTrueHeading(2.0, -5.0), 0.01)
    }

    @Test
    fun relativeRotationAlwaysTakesShortestSignedArc() {
        assertEquals(20.0, QiblaCalculator.relativeRotationToQibla(10.0, 350.0), 0.01)
        assertEquals(-20.0, QiblaCalculator.relativeRotationToQibla(350.0, 10.0), 0.01)
    }

    @Test
    fun distanceFromRiyadhToMakkahIsAround790Km() {
        val km = QiblaCalculator.distanceToKaabaKm(24.7136, 46.6753)
        assertTrue("Expected ~780-810 km, got $km", km in 775.0..815.0)
    }
}
