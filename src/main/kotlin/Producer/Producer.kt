package lab.Producer

import lab.calculateSumIteratively
import org.apache.kafka.clients.producer.*
import org.apache.kafka.common.serialization.StringSerializer
import java.util.*

fun main() {
    val props = Properties().apply {
        put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
        put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer::class.java.name)
        put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer::class.java.name)
    }

    val producer = KafkaProducer<String, String>(props)

    println("Enter some number:")

    while (true) {
        val line = readLine() ?: break
        if (line == "exit") break
        producer.send(ProducerRecord("lab-topic", "key", line))
        println("Number $line was sent to Kafka")
    }
    producer.close()
}