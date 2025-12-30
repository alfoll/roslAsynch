package lab

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun calculateSumIteratively(n: Int): Long {
    var sum: Long = 0
    for (i in 0..n) {
        sum += i
    }
    return sum
}
//fun main() = runBlocking {
//    val numbers = 1..100_000
//
//    var oddSumSeq: Long = 0
//    var evenSumSeq: Long = 0
//
//    val timeSeq = measureTimeMillis {
//        for (i in 0..100_000) {
//            if (i % 2 == 0) evenSumSeq += calculateSumIteratively(i)
//            if (i % 2 != 0) oddSumSeq += calculateSumIteratively(i)
//        }
//    }
//
//    println("regular")
//    println("odds: $oddSumSeq")
//    println("evens: $evenSumSeq")
//    println("sum: ${oddSumSeq + evenSumSeq}")
//    println("time: ${timeSeq / 1000.0}")
//
//
//    var oddSumPar: Long = 0
//    var evenSumPar: Long = 0
//
//    val timePar = measureTimeMillis {
//
//        // нечётные
//        val oddTask = async(Dispatchers.Default) {
//            numbers.filter { it % 2 != 0 }
//                .sumOf { calculateSumIteratively(it) }
//        }
//
//        // чётные
//        val evenTask = async(Dispatchers.Default) {
//            numbers.filter { it % 2 == 0 }
//                .sumOf { calculateSumIteratively(it) }
//        }
//
//        oddSumPar = oddTask.await()
//        evenSumPar = evenTask.await()
//    }
//
//    println("paralel")
//    println("odds: $oddSumPar")
//    println("evens: $evenSumPar")
//    println("sum:  ${oddSumPar + evenSumPar}")
//    println("time: ${timePar / 1000.0}")
//}
