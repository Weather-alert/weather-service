package org.acme.subscription

import jakarta.enterprise.context.ApplicationScoped
import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import jakarta.transaction.Transactional
import java.time.Instant
import java.time.temporal.ChronoUnit

@ApplicationScoped
class SubscriptionRepository {
    @PersistenceContext
    private lateinit var em: EntityManager

    @Transactional
    fun create(sub: Subscription) {
        em.persist(sub)
    }

    fun get(userId: String): Subscription? =
        em.find(Subscription::class.java, userId)

    @Transactional
    fun update(sub: Subscription): Subscription = em.merge(sub)

    @Transactional
    fun delete(userId: String): Boolean {
        val sub = em.find(Subscription::class.java, userId) ?: return false
        em.remove(sub)
        return true
    }

    @Transactional
    fun updateNextTrigger(userId: String): Boolean{
        val sub = get(userId)
        if(sub == null){
            return false
        }
        sub.setNextTrigger()
        return true
    }

    fun listAll(): List<Subscription> =
        em.createQuery("SELECT s FROM Subscription s", Subscription::class.java).resultList

    fun getActiveSubscriptions(): List<Subscription> =
        em.createQuery("SELECT s FROM Subscription s WHERE s.active =TRUE", Subscription::class.java).resultList

}