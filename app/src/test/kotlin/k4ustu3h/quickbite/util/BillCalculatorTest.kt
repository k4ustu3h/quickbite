package k4ustu3h.quickbite.util

import k4ustu3h.quickbite.data.model.BillSummary
import k4ustu3h.quickbite.data.model.CartItem
import k4ustu3h.quickbite.data.model.Dish
import org.junit.Assert.assertEquals
import org.junit.Test

class BillCalculatorTest {
    private val masalaDosa = testDish(
        id = "dsh_2001",
        name = "Masala Dosa",
        pricePaise = 9_000,
        isVeg = true,
    )
    private val chicken65 = testDish(
        id = "dsh_1002",
        name = "Chicken 65",
        pricePaise = 19_900,
        isVeg = false,
    )
    private val vegDumBiryani = testDish(
        id = "dsh_1001",
        name = "Veg Dum Biryani",
        pricePaise = 24_900,
        isVeg = true,
    )

    @Test
    fun t1EmptyCartReturnsAllZeros() {
        val bill = calculateBill(emptyList())

        assertEquals(
            BillSummary(
                itemTotalPaise = 0,
                deliveryFeePaise = 0,
                taxesPaise = 0,
                toPayPaise = 0,
                itemCount = 0,
            ),
            bill,
        )
    }

    @Test
    fun t2SingleMasalaDosaChargesHighDeliveryFee() {
        val bill = calculateBill(
            listOf(CartItem(dish = masalaDosa, quantity = 1)),
        )

        assertEquals(
            BillSummary(
                itemTotalPaise = 9_000,
                deliveryFeePaise = 4_000,
                taxesPaise = 450,
                toPayPaise = 13_450,
                itemCount = 1,
            ),
            bill,
        )
    }

    @Test
    fun t3SingleChicken65ChargesMidTierDeliveryFee() {
        val bill = calculateBill(
            listOf(CartItem(dish = chicken65, quantity = 1)),
        )

        assertEquals(
            BillSummary(
                itemTotalPaise = 19_900,
                deliveryFeePaise = 3_000,
                taxesPaise = 995,
                toPayPaise = 23_895,
                itemCount = 1,
            ),
            bill,
        )
    }

    @Test
    fun t4MixedCartAbove499GetsFreeDelivery() {
        val bill = calculateBill(
            listOf(
                CartItem(dish = vegDumBiryani, quantity = 1),
                CartItem(dish = chicken65, quantity = 2),
            ),
        )

        assertEquals(
            BillSummary(
                itemTotalPaise = 64_700,
                deliveryFeePaise = 0,
                taxesPaise = 3_235,
                toPayPaise = 67_935,
                itemCount = 3,
            ),
            bill,
        )
    }

    @Test
    fun t5MaxQuantityMasalaDosaGetsFreeDelivery() {
        val bill = calculateBill(
            listOf(CartItem(dish = masalaDosa, quantity = 10)),
        )

        assertEquals(
            BillSummary(
                itemTotalPaise = 90_000,
                deliveryFeePaise = 0,
                taxesPaise = 4_500,
                toPayPaise = 94_500,
                itemCount = 10,
            ),
            bill,
        )
    }

    @Test
    fun deliveryTierBoundariesAndTaxRounding() {
        val justUnder199 = calculateBill(
            listOf(CartItem(dish = testDish(pricePaise = 19_899), quantity = 1)),
        )
        assertEquals(4_000, justUnder199.deliveryFeePaise)
        assertEquals(995, justUnder199.taxesPaise)

        val justUnder499 = calculateBill(
            listOf(CartItem(dish = testDish(pricePaise = 49_899), quantity = 1)),
        )
        assertEquals(3_000, justUnder499.deliveryFeePaise)
        assertEquals(2_495, justUnder499.taxesPaise)

        val exact499 = calculateBill(
            listOf(CartItem(dish = testDish(pricePaise = 49_900), quantity = 1)),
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
        id = id,
        name = name,
        description = "Test description",
        pricePaise = pricePaise,
        isVeg = isVeg,
        isBestseller = false,
        rating = 4.2,
        category = "Test",
        imageUrl = "",
    )
}
