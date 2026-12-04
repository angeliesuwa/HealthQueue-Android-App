package com.healthqueue.app

/**
 * Small in-memory example of FIFO queue assignment for the prototype.
 * Production queue assignment and duplicate-slot prevention must be enforced
 * transactionally by the central server so multiple phones cannot race.
 */
data class QueueEntry(val bookingId: String, val patientId: String, val slotId: String, val queueNumber: Int)

class FifoQueueLogic {
    private val entries = ArrayDeque<QueueEntry>()
    private val reservedSlots = mutableSetOf<String>()
    private var nextNumber = 1

    @Synchronized
    fun addBooking(bookingId: String, patientId: String, slotId: String): QueueEntry? {
        if (!reservedSlots.add(slotId)) return null // Prevent duplicate slot booking in this local demo.
        val entry = QueueEntry(bookingId, patientId, slotId, nextNumber++)
        entries.addLast(entry)
        return entry
    }

    @Synchronized
    fun nextToServe(): QueueEntry? = entries.firstOrNull()

    @Synchronized
    fun markServed(): QueueEntry? {
        val served = if (entries.isEmpty()) null else entries.removeFirst()
        if (served != null) reservedSlots.remove(served.slotId)
        return served
    }

    @Synchronized
    fun currentQueue(): List<QueueEntry> = entries.toList()
}
