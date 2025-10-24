/**
 * Game Configuration and Constants
 * 
 * Centralized configuration for game settings, constants, and preferences.
 * 
 * @author Group Project Orange
 * @version 1.0.0
 */
object GameConfig {
    // Game Information
    const val GAME_TITLE = "Circus Escape"
    const val GAME_VERSION = "1.0.0"
    const val GAME_AUTHOR = "Group Project Orange"
    
    // Window Configuration
    const val WINDOW_WIDTH = 600
    const val WINDOW_HEIGHT = 1200
    const val VIRTUAL_WIDTH = 600
    const val VIRTUAL_HEIGHT = 800
    
    // UI Configuration
    const val DIALOGUE_TEXT_SIZE = 22.0
    const val ROOM_TEXT_SIZE = 21.0
    const val BUTTON_TEXT_SIZE = 16.0
    
    // Colors
    const val BACKGROUND_COLOR = "#2b2b2b"
    const val TEXT_COLOR = "#FFFFFF"
    const val TITLE_COLOR = "#800080" // Purple
    const val ACCENT_COLOR = "#ADD8E6" // Light Blue
    
    // Animation Settings
    const val TEXT_SPEED = 80 // Characters per second
    const val FADE_ALPHA = 0.6f
    
    // Inventory Configuration
    const val INVENTORY_GRID_COLS = 4
    const val INVENTORY_GRID_ROWS = 4
    const val INVENTORY_SLOT_SIZE = 64.0
    const val INVENTORY_GRID_SPACING = 5.0
    
    // Game States
    enum class GameState {
        TITLE,
        INTRO,
        PLAYING,
        INVENTORY,
        DIALOGUE
    }
}
