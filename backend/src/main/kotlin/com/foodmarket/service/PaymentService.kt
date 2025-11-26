package com.foodmarket.service

import com.foodmarket.domain.Order
import com.foodmarket.domain.Payment
import com.foodmarket.domain.PaymentStatus
import com.foodmarket.repository.PaymentRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class PaymentService(
    private val paymentRepository: PaymentRepository
) {

    fun processPayment(order: Order): Payment {
        // Mock Stripe Interaction
        val stripeId = "pi_" + UUID.randomUUID().toString()
        
        val payment = Payment(
            order = order,
            stripePaymentIntentId = stripeId,
            amount = order.totalAmount,
            status = PaymentStatus.COMPLETED // Auto-complete for demo
        )
        
        return paymentRepository.save(payment)
    }
}
