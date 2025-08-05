package com.example.simplebanking.config

import com.mongodb.client.MongoClient
import com.mongodb.client.MongoClients
import de.bwaldvogel.mongo.MongoServer
import de.bwaldvogel.mongo.backend.memory.MemoryBackend
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories
import org.springframework.lang.NonNull

@Configuration
@EnableMongoRepositories(basePackages = ["com.example.simplebanking"])
class MongoConfig : AbstractMongoClientConfiguration() {
    @NonNull
    override fun getDatabaseName(): String {
        return "test"
    }

    @Bean
    @NonNull
    override fun mongoClient(): MongoClient {
        val server = MongoServer(MemoryBackend())
        val mongoConnectionString = server.bindAndGetConnectionString()
        return MongoClients.create(mongoConnectionString)
    }
}