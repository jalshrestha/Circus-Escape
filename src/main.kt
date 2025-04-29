//package edu.nku.groupapp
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

suspend fun main() = Korge(
    windowSize = Size(600, 1200),
    virtualSize = Size(600, 800),
    backgroundColor = Colors["#2b2b2b"],
    scaleAnchor = Anchor.MIDDLE_CENTER,
    scaleMode = ScaleMode.SHOW_ALL,
    clipBorders = false) {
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

    private var storyText: TextBlock? = null


    override suspend fun SContainer.sceneMain() {
        // Story text container
        val imageMap : MutableMap<String, Bitmap> = mutableMapOf(
            "image1.png" to resourcesVfs["image1.png"].readBitmap(),
            "image2.png" to resourcesVfs["image2.png"].readBitmap(),
            "image3.png" to resourcesVfs["image3.png"].readBitmap(),
            "image4.png" to resourcesVfs["image4.png"].readBitmap()
        )

        var background = imageMap["image1.png"]?.let {
            image(it) {
                size(views.actualWidth, views.actualHeight)
                position(0,-(views.actualHeight - views.virtualHeight)/2)
                anchor = Anchor.TOP_LEFT
                alpha = .6
            }
        }

        var introDialogue : Dialogue = Dialogue.create("room_0.xml")
        var textBody = introDialogue.textBody
        var dialogueButtons : ArrayList<UIButton> = ArrayList<UIButton>()

        storyText = textBlock(RichTextData(textBody, color = Colors.WHITE, textSize = 22.0),
            size = Size(460f, 1000f),
            align = TextAlignment.TOP_LEFT
        ) {
            position(50, 10)
            addFixedUpdater(120.timesPerSecond)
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
            var button = uiButton("Dummy") {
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
                        for (i in 0 .. dialogueButtons.size - 1) {
                            dialogueButtons.get(i).enabled = false
                            dialogueButtons.get(i).visible = false
                            if (i > introDialogue.optionTexts.size - 1) {

                            } else {
                                dialogueButtons.get(i).text = introDialogue.optionTexts.get(i).text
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
