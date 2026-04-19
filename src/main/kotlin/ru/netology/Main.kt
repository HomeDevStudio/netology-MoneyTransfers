package ru.netology

fun main() {
    val commission = 0.75   // комиссия за перевод 0.75%
    val commissionMin = 35  // минимальная комиссия 35 руб.
    val amount = 85         // сумма перевода

    val totalCommission = if (amount > commissionMin) (amount * commission).toInt() else commissionMin
    println("${totalCommission / 100F} руб.")
}