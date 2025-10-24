/**
 * Custom UI Components for Circus Escape
 * 
 * Provides enhanced UI components including dynamic buttons and visual effects
 * for the game's interface.
 * 
 * @author Group Project Orange
 * @version 1.0.0
 */
import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.image.color.*
import korlibs.image.text.*
import korlibs.math.geom.*

// Button that changes size based on text length
fun Container.dynamicButton(
    text: String,
    block: @ViewDslMarker UIButton.() -> Unit = {}
): UIButton {
    // Figure out how wide the button should be
    val buttonWidth = calculateButtonWidth(text)
    
    // Make the button and return it
    return uiButton(text, size = Size(buttonWidth, UIButton.DEFAULT_SIZE.height)) {
        this.apply(block)
    }
}

// Helper func to calc button width
fun calculateButtonWidth(text: String): Double {
    return when {
        // Tiny text (Next, OK, etc)
        text.length <= 6 -> 100.0
        text.length in 7..9 -> 150.0
        // Short stuff like "Go North"
        text.length in 10..13 -> 220.0
        
        // Med length - not too long but needs space
        text.length in 14..16 -> 250.0
        text.length in 17..20 -> 280.0
        // Long txt like "Why can't I see anything?"
        text.length in 21..25 -> 290.0
        text.length in 26..30 -> 380.0
        
        // Super long - give it lots of room
        else -> 500.0
    }
}

// Updates btn text and fixes its size - call this when changing btn labels
fun UIButton.updateTextAndResize(newText: String) {
    this.text = newText
    this.size = Size(calculateButtonWidth(newText), UIButton.DEFAULT_SIZE.height)
} 
