package com.maadcoding.ubertrip

import org.junit.Assert
import org.junit.Test

class TripPriceTest {
    /*
    * 1- feeling Lucky
    *2- safe zone
    *3- heavy Traffic
    * 4- less than 5 km " shot trip"
    * */

    @Test
    fun testTripPrice_feelingLucky() {
        Assert.assertEquals(103,calculatePrice(10f,20,0.0f)
        )

    }
    @Test
    fun testTripPrice_safeZone() {
        Assert.assertEquals(108,calculatePrice(10f,20,0.05f)
        )

    }
    @Test
    fun testTripPrice_heavyTraffic() {
        Assert.assertEquals(
            113, calculatePrice(10f, 20, 0.1f)
        )
    }
    @Test
    fun testTripPrice_shortTrip() {
        Assert.assertEquals(
            60, calculatePrice(0f, 20, 0.05f)
        )
    }

}