//package edu.nku.groupapp
import korlibs.time.*
import korlibs.korge.*
import korlibs.korge.scene.*
import korlibs.korge.tween.*
import korlibs.korge.view.*
import korlibs.korge.ui.*
import korlibs.image.color.*
import korlibs.image.format.*
import korlibs.image.text.*
import korlibs.io.file.std.*
import korlibs.korge.input.*
import korlibs.korge.view.onClick
import korlibs.math.geom.*
import korlibs.math.interpolation.*

suspend fun main() = Korge(virtualSize = Size(600, 800), backgroundColor = Colors["#2b2b2b"], scaleAnchor = Anchor.MIDDLE_CENTER, scaleMode = ScaleMode.SHOW_ALL, clipBorders = false) {
    val sceneContainer = sceneContainer()
    sceneContainer.changeTo { TitleScene() }
}

class TitleScene : Scene() {
    override suspend fun SContainer.sceneMain() {
        // Game title
        text("MY TEXT ADVENTURE") {

            position(views.virtualWidth / 2 , views.virtualHeight / 10)
            scale(2.0) // Alternative to fontSize
            color = Colors.WHITE
            alignment = TextAlignment.CENTER
        }

        // Start game button
        uiButton("START GAME") {
            position((views.virtualWidth / 2) - (size.width /2), (views.virtualHeight / 10) * 9 )
            onClick {
                sceneContainer.changeTo{ GameScene() }
            }

        }
    }
}

//Intro log screen add the introduction
class GameScene : Scene() {

    private lateinit var storyText: Text

    override suspend fun SContainer.sceneMain() {
        // Story text container
        storyText = text("""
            Intro text here
        """.trimIndent()) {
            color = Colors.WHITE
            scale(1.2)

        }

        // Add some interactivity
        uiButton("Room 1") {
            position((views.virtualWidth / 2) - (size.width /2), (views.virtualHeight / 10) * 9 )
            onClick {
                sceneContainer.changeTo{ RoomOne() }
            }
        }

    }
}
