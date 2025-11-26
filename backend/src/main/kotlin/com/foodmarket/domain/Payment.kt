package com.foodmarket.domain

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.math.BigDecimal
import java.time.Instant

enum class PaymentStatus {
    PENDING, COMPLETED, FAILED, REFUNDED
}

@Entity
@Table(name = "payments")
data class Payment(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    val order: Order,

    @Column(name = "stripe_payment_intent_id")
    val stripePaymentIntentId: String? = null,

    @Column(nullable = false)
    val amount: BigDecimal,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: PaymentStatus,

    @CreationTimestamp
    @Column(name = "created_at")
    val createdAt: Instant = Instant.now()
)
