package lab.Consumer

import lab.calculateSumIteratively
import kotlinx.coroutines.*
import org.apache.kafka.clients.consumer.*
import org.apache.kafka.common.serialization.StringDeserializer
import java.time.Duration
import java.util.*

fun main() = runBlocking {
    val props = Properties().apply {
        put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
        put(ConsumerConfig.GROUP_ID_CONFIG, "simple-group")
        put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer::class.java.name)
        put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer::class.java.name)
        put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")
    }

    val consumer = KafkaConsumer<String, String>(props)
    consumer.subscribe(listOf("lab-topic"))

    println("Waiting number from Kafka")

    while (isActive) {
        val records = consumer.poll(Duration.ofMillis(100))

        for (record in records) {
            val n = record.value().toIntOrNull() ?: continue
            println("Number was taken $n. Counting...")
            val numbers = 1 .. n

            launch(Dispatchers.Default) {
                // нечётные
                val oddTask = async(Dispatchers.Default) {
                    numbers.filter { it % 2 != 0 }
                        .sumOf { calculateSumIteratively(it) }
                }

                // чётные
                val evenTask = async(Dispatchers.Default) {
                    numbers.filter { it % 2 == 0 }
                        .sumOf { calculateSumIteratively(it) }
                }

                val oddSumPar = oddTask.await()
                val evenSumPar = evenTask.await()
                val result = oddSumPar + evenSumPar

                println("Answer fon $n is ready: $result")
            }
        }
    }
}