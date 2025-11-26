package com.foodmarket.domain

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.time.Instant

@Entity
@Table(name = "categories")
data class Category(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val name: String,

    @Column(name = "image_url")
    val imageUrl: String? = null,

    @CreationTimestamp
    @Column(name = "created_at")
    val createdAt: Instant = Instant.now()
)
