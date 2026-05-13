/**
 * Aether-1 Space Station: Life Support System
 * Module: Oxygen Scrubber & Air Quality Management
 *
 * Logic: Validates mixed sensor data, identifies hypoxia risks,
 * and updates oxygen levels while preventing toxicity.
 */

fun main() {
    // Sector-based sensor data (Mixed Types: Sector Name and Oxygen Percentage)
    val airQualityData = arrayOf<Any>(
        "Alpha-Wing", 18.2,
        "Habitat-1", 20.5,
        "Science-Lab", 14.8,
        "Hydroponics", 22.0,
        "Command-Deck", 16.5
    )

    val CRITICAL_HYPOXIA_THRESHOLD = 19.0
    val TARGET_INCREASE_RATE = 1.12 // 12% increase
    val TOXICITY_CAP = 25.0

    var activatedScrubbers = 0
    var totalOxygen = 0.0
    var sensorCount = 0

    println("--- INITIALIZING AETHER-1 AIR QUALITY REPORT ---")

    // Processing the Mixed-Type Array
    for (i in airQualityData.indices) {
        val currentItem = airQualityData[i]

        if (currentItem is Double) {
            // Logic: Check for Hypoxia and apply Scrubber Calibration
            if (currentItem < CRITICAL_HYPOXIA_THRESHOLD) {
                var updatedLevel = currentItem * TARGET_INCREASE_RATE

                // Safety Constraint: Prevent Oxygen Toxicity
                if (updatedLevel > TOXICITY_CAP) {
                    updatedLevel = TOXICITY_CAP
                }

                airQualityData[i] = updatedLevel
                activatedScrubbers++
            }

            // Tracking data for final average calculation
            totalOxygen += airQualityData[i] as Double
            sensorCount++
        }
    }

    // Outputting the Final System State
    println("\nUpdating System Data...")
    println("------------------------------------------------")

    for (i in airQualityData.indices) {
        if (airQualityData[i] is String) {
            val sectorName = airQualityData[i]
            val sectorLevel = airQualityData[i + 1]
            println("Sector: [$sectorName] | Status: ${sectorLevel}% O2")
        }
    }

    println("------------------------------------------------")
    val averageO2 = if (sensorCount > 0) totalOxygen / sensorCount else 0.0
    println("Station Average Oxygen: ${"%.2f".format(averageO2)}%")
    println("Scrubbers Activated: $activatedScrubbers")
    println("--- SYSTEM STABLE ---")
}