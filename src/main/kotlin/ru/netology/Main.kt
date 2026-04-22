package ru.netology

fun main() {
    val commissionPercent = 0.75   // комиссия за перевод 0.75%
    val commissionMin = 35  // минимальная комиссия 35 руб.
    //val amount = 85
    val amount = 85_000_125         // сумма перевода
    var totalCommission = String.format("%.0f", amount / 100 * commissionPercent).toInt()
    if (totalCommission < commissionMin) {
        totalCommission = commissionMin
    }
    println("Комиссия составит: $totalCommission руб.")   // Комиссия составит: 637501 руб.
}