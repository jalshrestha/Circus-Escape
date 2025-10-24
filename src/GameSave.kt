/**
 * Game Save System
 * 
 * Handles saving and loading game progress, including inventory items,
 * room flags, and story progression.
 * 
 * @author Group Project Orange
 * @version 1.0.0
 */
import korlibs.io.file.std.*
import korlibs.io.serialization.json.*

/**
 * Represents the save data structure for the game
 */
data class GameSaveData(
    val inventoryItems: List<String> = emptyList(),
    val roomFlags: Map<String, List<String>> = emptyMap(),
    val currentRoom: String = "RoomOne",
    val storyProgress: Int = 0,
    val saveTimestamp: Long = System.currentTimeMillis()
)

/**
 * Manages game save and load functionality
 */
object GameSave {
    private const val SAVE_FILE = "savegame.json"
    
    /**
     * Save the current game state
     */
    suspend fun saveGame(saveData: GameSaveData): Boolean {
        return try {
            val json = Json.encodeToString(saveData)
            resourcesVfs[SAVE_FILE].writeString(json)
            true
        } catch (e: Exception) {
            println("Failed to save game: ${e.message}")
            false
        }
    }
    
    /**
     * Load the saved game state
     */
    suspend fun loadGame(): GameSaveData? {
        return try {
            if (resourcesVfs[SAVE_FILE].exists()) {
                val json = resourcesVfs[SAVE_FILE].readString()
                Json.decodeFromString<GameSaveData>(json)
            } else {
                null
            }
        } catch (e: Exception) {
            println("Failed to load game: ${e.message}")
            null
        }
    }
    
    /**
     * Check if a save file exists
     */
    suspend fun hasSaveFile(): Boolean {
        return resourcesVfs[SAVE_FILE].exists()
    }
    
    /**
     * Delete the save file
     */
    suspend fun deleteSave(): Boolean {
        return try {
            if (resourcesVfs[SAVE_FILE].exists()) {
                resourcesVfs[SAVE_FILE].delete()
                true
            } else {
                false
            }
        } catch (e: Exception) {
            println("Failed to delete save: ${e.message}")
            false
        }
    }
}
