/**
 * Credits Scene for Circus Escape
 * 
 * Displays game credits and acknowledgments.
 * 
 * @author Group Project Orange
 * @version 1.0.0
 */
import korlibs.korge.scene.*
import korlibs.korge.view.*
import korlibs.korge.ui.*
import korlibs.image.color.*
import korlibs.image.text.*
import korlibs.math.geom.*

/**
 * Credits scene showing game information and acknowledgments
 */
class CreditsScene : Scene() {
    override suspend fun SContainer.sceneMain() {
        // Title
        text("CREDITS", textSize = 32.0) {
            position(views.virtualWidth / 2, 50)
            alignment = TextAlignment.CENTER
            color = Colors.PURPLE
        }
        
        // Game Information
        dynamicButton("Circus Escape v1.0.0") {
            position(50, 120)
            enabled = false // Make it non-clickable
            color = Colors.GRAY
        }
        
        // Credits
        val credits = listOf(
            "Game Design: Group Project Orange",
            "Programming: Group Project Orange",
            "Story: Group Project Orange",
            "Art Assets: Custom & Public Domain",
            "",
            "Built with KorGE Game Engine",
            "Inspired by classic text adventures",
            "",
            "Special Thanks:",
            "• KorGE Development Team",
            "• Open Source Community",
            "• Test Players & Feedback"
        )
        
        var yPos = 200.0
        credits.forEach { credit ->
            if (credit.isEmpty()) {
                yPos += 20 // Extra space for empty lines
            } else {
                text(credit, textSize = 16.0) {
                    position(50, yPos)
                    color = Colors.WHITE
                    alignment = TextAlignment.LEFT
                }
                yPos += 25
            }
        }
        
        // Back to main menu button
        dynamicButton("Back to Main Menu") {
            position((views.virtualWidth / 2) - (size.width / 2), views.virtualHeight - 100)
            onClick {
                sceneContainer.changeTo { TitleScene() }
            }
        }
    }
}
