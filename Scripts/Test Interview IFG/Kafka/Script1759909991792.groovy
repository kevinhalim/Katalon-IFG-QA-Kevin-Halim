package com.mycompany.kafka

import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil

import java.time.Duration

public class KafkaConsumerKeywords {


    public String consumeMessageFromKafka(String bootstrapServers, String topicName, String groupId, int timeoutDetik) {
        Properties props = new Properties()
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers)
        props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId)
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest") // Mulai membaca dari awal

        KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)
        consumer.subscribe(Arrays.asList(topicName))

        String lastMessage = null
        try {
            ConsumerRecords<String, String> records = consumer.poll(Duration.ofSeconds(timeoutDetik))
            if (records.isEmpty()) {
                KeywordUtil.logInfo("Tidak ada pesan yang ditemukan di topic '${topicName}' dalam ${timeoutDetik} detik.")
                return null
            }
            records.forEach(record -> {
                KeywordUtil.logInfo("Pesan Diterima: " + record.value())
                lastMessage = record.value()
            })
        } finally {
            consumer.close()
        }
        return lastMessage
    }
}