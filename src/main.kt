/**
 * Circus Escape - Main Game Entry Point
 * 
 * A dark, atmospheric text-based adventure game where players must escape
 * from the mysterious "Time Enders Circus" through exploration and puzzle-solving.
 * 
 * @author Group Project Orange
 * @version 1.0.0
 */
import korlibs.image.bitmap.*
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

/**
 * Main entry point for the Circus Escape game
 * Initializes the game window and starts with the title scene
 */
suspend fun main() = Korge(
    windowSize = Size(600, 1200),
    virtualSize = Size(600, 800),
    backgroundColor = Colors["#2b2b2b"], // Dark background for atmospheric feel
    scaleAnchor = Anchor.MIDDLE_CENTER,
    scaleMode = ScaleMode.SHOW_ALL,
    clipBorders = false
) {
    val sceneContainer = sceneContainer()
    sceneContainer.changeTo { TitleScene() }
}

/**
 * Title scene displayed when the game starts
 * Shows the game logo and start button
 */
class TitleScene : Scene() {
    override suspend fun SContainer.sceneMain() {
        // Game logo display
        image(resourcesVfs["TEClogo.png"].readBitmap()) {
            size(views.virtualWidth * 5/6, size.width /4)
            position(views.virtualWidth * 1/12, views.virtualHeight * 1/10)
            anchor = Anchor.TOP_LEFT
            visible = true
            alpha = 0.6f // Semi-transparent for atmospheric effect
        }

        // Start game button
        dynamicButton("START GAME") {
            position((views.virtualWidth / 2) - (size.width / 2), (views.virtualHeight / 10) * 8)
            onClick {
                sceneContainer.changeTo { GameScene() }
            }
        }
        
        // Credits button
        dynamicButton("CREDITS") {
            position((views.virtualWidth / 2) - (size.width / 2), (views.virtualHeight / 10) * 9)
            onClick {
                sceneContainer.changeTo { CreditsScene() }
            }
        }
    }
}

//Intro log screen add the introduction
class GameScene : Scene() {

    private var storyText: TextBlock? = null


    override suspend fun SContainer.sceneMain() {
        // Story text container
        val imageMap : MutableMap<String, Image> = mutableMapOf(
            "image1.png" to
                image(resourcesVfs["image1.png"].readBitmap())
                {
                    size(views.virtualWidth, views.virtualHeight+500)
                    //size(views.actualWidth, views.actualHeight)
                    position(0,-250)
                    //position(0,-(views.actualHeight - views.virtualHeight)/2)
                    anchor = Anchor.TOP_LEFT
                    visible = true
                    alpha = .6
                },
            "image2.png" to
                image(resourcesVfs["image2.png"].readBitmap())
                {
                    size(views.virtualWidth, views.virtualHeight+500)
                    position(0,-250)
                    anchor = Anchor.TOP_LEFT
                    visible = false
                    alpha = .6
                },
            "image3.png" to
                image(resourcesVfs["image3.png"].readBitmap())
                {
                    size(views.virtualWidth, views.virtualHeight+500)
                    position(0,-250)
                    anchor = Anchor.TOP_LEFT
                    visible = false
                    alpha = .6
                },
            "image4.png" to
                image(resourcesVfs["image4.png"].readBitmap())
                {
                    size(views.virtualWidth, views.virtualHeight+500)
                    position(0,-250)
                    anchor = Anchor.TOP_LEFT
                    visible = false
                    alpha = .6
                },
        )


        var introDialogue : Dialogue = Dialogue.create("room_0.xml")
        var textBody = introDialogue.textBody
        var dialogueButtons : ArrayList<UIButton> = ArrayList<UIButton>()

        storyText = textBlock(RichTextData(textBody, color = Colors.WHITE, textSize = 22.0),
            size = Size(460f, 1000f),
            align = TextAlignment.TOP_LEFT
        ) {
            position(50, 10)
            addFixedUpdater(80.timesPerSecond)
            {
                introDialogue.addTime()
                storyText?.plainText = introDialogue.getPartialText()
                if(introDialogue.fullDialogue())
                {
                    for (i in 0 .. 3)
                    {
                        if (i > introDialogue.optionTexts.size - 1) {
                            dialogueButtons.get(i).enabled = false
                            dialogueButtons.get(i).visible = false
                        } else {
                            var option = introDialogue.optionTexts.get(i)
                            dialogueButtons.get(i).enabled = true
                            dialogueButtons.get(i).visible = true
                        }
                    }
                }
            }
        }

        val buttonNewSpace = 715
        var buttonNewY = buttonNewSpace

        for (i in 0 .. 3 ) {
            var button = dynamicButton("Dummy") {
                visible = false
                enabled = false
                position( 50, buttonNewY)
                onClick {
                    if (introDialogue.optionTexts.get(0).next == "End")
                    {
                        sceneContainer.changeTo{ RoomOne() }
                    }
                    else
                    {
                        introDialogue.changeText(introDialogue.optionTexts.get(0).next)
                        storyText?.plainText = introDialogue.getPartialText()
                        if (introDialogue.flag != null)
                        {
                            for (image in imageMap.values)
                            {
                                image.visible = false
                            }
                            imageMap[introDialogue.flag]?.visible = true
                            
                        }
                        for (i in 0 .. dialogueButtons.size - 1) {
                            dialogueButtons.get(i).enabled = false
                            dialogueButtons.get(i).visible = false
                            if (i > introDialogue.optionTexts.size - 1) {

                            } else {
                                dialogueButtons.get(i).updateTextAndResize(introDialogue.optionTexts.get(i).text)
                            }
                        }
                    }
                }
            }
            if(i <= introDialogue.optionTexts.size -1)
            {
                button.text = introDialogue.optionTexts.get(i).text
            }
            dialogueButtons.add(button)
            buttonNewY += 75
        }
        /*
        // Add some interactivity
        uiButton("Room 1") {
            position((views.virtualWidth / 2) - (size.width /2), (views.virtualHeight / 10) * 9 )
            onClick {
                sceneContainer.changeTo{ RoomOne() }
            }
        }
        */

    }
}
