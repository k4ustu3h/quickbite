package k4ustu3h.quickbite.util

import k4ustu3h.quickbite.data.model.BillSummary
import k4ustu3h.quickbite.data.model.CartItem
import k4ustu3h.quickbite.data.model.Dish
import org.junit.Assert.assertEquals
import org.junit.Test

class BillCalculatorTest {
    private val masalaDosa = testDish(
        "dsh_2001",
        "Masala Dosa",
        9_000,
        true,
    )
    private val chicken65 = testDish(
        "dsh_1002",
        "Chicken 65",
        19_900,
        false,
    )
    private val vegDumBiryani = testDish(
        "dsh_1001",
        "Veg Dum Biryani",
        24_900,
        true,
    )

    @Test
    fun t1EmptyCartReturnsAllZeros() {
        val bill = calculateBill(emptyList())

        assertEquals(
            BillSummary(
                0,
                0,
                0,
                0,
                0,
            ),
            bill,
        )
    }

    @Test
    fun t2SingleMasalaDosaChargesHighDeliveryFee() {
        val bill = calculateBill(
            listOf(CartItem(masalaDosa, 1)),
        )

        assertEquals(
            BillSummary(
                9_000,
                4_000,
                450,
                13_450,
                1,
            ),
            bill,
        )
    }

    @Test
    fun t3SingleChicken65ChargesMidTierDeliveryFee() {
        val bill = calculateBill(
            listOf(CartItem(chicken65, 1)),
        )

        assertEquals(
            BillSummary(
                19_900,
                3_000,
                995,
                23_895,
                1,
            ),
            bill,
        )
    }

    @Test
    fun t4MixedCartAbove499GetsFreeDelivery() {
        val bill = calculateBill(
            listOf(
                CartItem(vegDumBiryani, 1),
                CartItem(chicken65, 2),
            ),
        )

        assertEquals(
            BillSummary(
                64_700,
                0,
                3_235,
                67_935,
                3,
            ),
            bill,
        )
    }

    @Test
    fun t5MaxQuantityMasalaDosaGetsFreeDelivery() {
        val bill = calculateBill(
            listOf(CartItem(masalaDosa, 10)),
        )

        assertEquals(
            BillSummary(
                90_000,
                0,
                4_500,
                94_500,
                10,
            ),
            bill,
        )
    }

    @Test
    fun deliveryTierBoundariesAndTaxRounding() {
        val justUnder199 = calculateBill(
            listOf(CartItem(testDish(pricePaise = 19_899), 1)),
        )
        assertEquals(4_000, justUnder199.deliveryFeePaise)
        assertEquals(995, justUnder199.taxesPaise)

        val justUnder499 = calculateBill(
            listOf(CartItem(testDish(pricePaise = 49_899), 1)),
        )
        assertEquals(3_000, justUnder499.deliveryFeePaise)
        assertEquals(2_495, justUnder499.taxesPaise)

        val exact499 = calculateBill(
            listOf(CartItem(testDish(pricePaise = 49_900), 1)),
        )
        assertEquals(0, exact499.deliveryFeePaise)
        assertEquals(2_495, exact499.taxesPaise)
    }

    private fun testDish(
        id: String = "dsh_test",
        name: String = "Test Dish",
        pricePaise: Int,
        isVeg: Boolean = true,
    ): Dish = Dish(
        id,
        name,
        "Test description",
        pricePaise,
        isVeg,
        false,
        4.2,
        "Test",
        "",
    )
}
