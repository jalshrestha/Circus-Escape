//package edu.nku.groupapp

import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.image.color.*
import korlibs.image.text.*
import korlibs.io.serialization.xml.*
import korlibs.korge.input.*
import korlibs.korge.resources.*
import korlibs.korge.scene.*
import korlibs.korge.view.onClick
import korlibs.logger.*
import korlibs.math.geom.*
import korlibs.io.file.std.*
import korlibs.image.format.readBitmap
import korlibs.io.async.*
import korlibs.time.*

// Base class for all rooms
abstract class RoomScene : Scene() {
    abstract var roomDescription: String
    abstract val roomName: String
    abstract val roomXmlString : String
    lateinit var roomDialogue : Dialogue
    var roomText: TextBlock? = null
    var flags : MutableList<String> = mutableListOf<String>()
    var dialogueButtons : ArrayList<UIButton> = ArrayList<UIButton>()
    var roomTransitionButtons : ArrayList<UIButton> = ArrayList<UIButton>()
    open val roomItems: List<String> = emptyList()
    lateinit var activeItems: MutableMap<String, Container>
    open fun getRoomExits(): Map<String, suspend () -> Unit> = emptyMap()
    
    // New method for custom room initialization - to be overridden in subclasses
    open suspend fun SContainer.customInit() {}

    fun makeOptionsVisible() {
        if (!roomDialogue.enable) {
            for (i in 0..dialogueButtons.size - 1) {
                dialogueButtons.get(i).enabled = false
                dialogueButtons.get(i).visible = false
            }
        }
        else {
            for (i in 0..dialogueButtons.size - 1) {

                if (i > roomDialogue.optionTexts.size - 1) {
                    dialogueButtons.get(i).enabled = false
                    dialogueButtons.get(i).visible = false
                } else {
                    var option = roomDialogue.optionTexts.get(i)
                    if (!option.hasLock()) {
                        //dialogueButtons.get(i).text = option.text
                        dialogueButtons.get(i).enabled = true
                        dialogueButtons.get(i).visible = true
                    } else {

                        dialogueButtons.get(i).enabled = false
                        dialogueButtons.get(i).visible = false

                        if (option.lock?.type == "inventory" && Inventory.hasItem(option.lock?.id)) {
                            // dialogueButtons.get(i).text = option.text
                            dialogueButtons.get(i).enabled = true
                            dialogueButtons.get(i).visible = true
                            //Check if inventory has lock.id and if so, show the option
                        }
                        if (option.lock?.type == "flag" && flags.contains(option.lock?.id)) {
                            // dialogueButtons.get(i).text = option.text
                            dialogueButtons.get(i).enabled = true
                            dialogueButtons.get(i).visible = true
                            //Check if the room's list of flags has lock.id, and if so, show the option
                        }
                    }

                }
            }
        }
    }

    fun updateDialogue(buttonClicked : Int)
    {
        if(roomDialogue.optionTexts.get(buttonClicked).next == "End")
        {
            roomDialogue.enable = false
            for (button in dialogueButtons)
            {
                button.enabled = false
                button.visible = false
            }
            for (button in roomTransitionButtons)
            {
                button.updateState()
                button.enabled = true
                button.visible = true
            }
            //roomText?.text  = RichTextData("Where would you like to go?", color = Colors.WHITE)
        }
        else{
            roomDialogue.changeText(roomDialogue.optionTexts.get(buttonClicked).next)
            roomText?.plainText = roomDialogue.getPartialText()

            if (roomDialogue.flag != null)
            {
                flags.add(roomDialogue.flag!!)
            }
            if (roomDialogue.item != null)
            {
                activeItems[roomDialogue.item]?.visible = true
                activeItems[roomDialogue.item]?.mouseEnabled = true

            }

            //Hide all btns first
            for (i in 0 .. dialogueButtons.size - 1)
            {
                dialogueButtons.get(i).enabled = false
                dialogueButtons.get(i).visible = false
                if (i > roomDialogue.optionTexts.size - 1)
                {
                    // No opts for this one - keep it hidden
                }
                else
                {
                    dialogueButtons.get(i).updateTextAndResize(roomDialogue.optionTexts.get(i).text)
                }
                /*
                //else
                {
                    var option = roomDialogue.optionTexts.get(i)
                    if(!option.hasLock())
                    {

                        dialogueButtons.get(i).enabled = true
                        dialogueButtons.get(i).visible = true
                    }
                    else{
                        dialogueButtons.get(i).enabled = false
                        dialogueButtons.get(i).visible = false

                        if(option.lock?.type  == "inventory" && Inventory.hasItem(option.lock?.id))
                        {
                            dialogueButtons.get(i).text = option.text
                            dialogueButtons.get(i).enabled = true
                            dialogueButtons.get(i).visible = true
                            //Check if inventory has lock.id and if so, show the option
                        }
                        if(option.lock?.type == "flag" && flags.contains(option.lock?.id))
                        {
                            dialogueButtons.get(i).text = option.text
                            dialogueButtons.get(i).enabled = true
                            dialogueButtons.get(i).visible = true
                            //Check if the room's list of flags has lock.id, and if so, show the option
                        }
                    }

                }
                */
            }
        }

    }


    override suspend fun SContainer.sceneMain() {

        roomDialogue  = Dialogue.create(roomXmlString)
        roomDescription = roomDialogue.textBody
        val roomExits = getRoomExits()
        // Common room layout
        text(roomName) {
            position(50, -100)
            scale(3.0)
            color = Colors.PURPLE
            alignment = TextAlignment.LEFT
        }


        roomText = textBlock(
            RichTextData(roomDescription, color = Colors.WHITE, textSize = 21.0),
            size = Size(460f, 1000f),
            align = TextAlignment.TOP_LEFT

        ) {
            position(50, 10)
            addFixedUpdater(80.timesPerSecond)
            {
                roomDialogue.addTime()
                roomText?.plainText = roomDialogue.getPartialText()
                if(roomDialogue.fullDialogue())
                {
                    makeOptionsVisible()
                }
            }
        }

        // Add inventory button to each room
        addInventoryButton(sceneContainer.stage)


            /*
        roomText = text(roomDescription) {
          
            position(50, 100)
            color = Colors.WHITE
            alignment = TextAlignment.CENTER
        }
        */
        /*
        if (roomItems.isNotEmpty()) {
            // Display "You see:" text
            text("You see:", textSize = 18.0) {
                position(50, 180)
                color = Colors["#ADD8E6"]
            }
            
            // We don't need to display item icons here - they will be collectible items
        }
        */

        var button : UIButton
        val buttonNewSpace = 695
        var buttonNewY = buttonNewSpace

        for (i in 0 .. 3 )
        {

            if(roomDialogue.optionTexts.size > i) //If there exists a current dialogue option
            {
                val buttonText = roomDialogue.optionTexts.get(i).text
                button = dynamicButton(buttonText) {
                    visible = false
                    enabled = false
                    position( 50, buttonNewY)
                    onClick {
                        updateDialogue(i)
                    }
                }
            }

            else
            {
                button = dynamicButton("Dummy") {
                    visible = false
                    enabled = false
                    position( 50, buttonNewY)
                    onClick {
                        updateDialogue(i)
                    }
                }
            }

            dialogueButtons.add(button)
            buttonNewY += 75
        }

        //updateScene()
        buttonNewY = buttonNewSpace

        val buttonSpace = (width-(UIButton.DEFAULT_SIZE.width*roomExits.size))/(roomExits.size+2)
        //var buttonX = buttonSpace
        roomExits.forEach { (direction, action) ->
             button = dynamicButton("Go $direction") {
                visible = false
                enabled = false
                 position( 50, buttonNewY)
                onClick {
                    action() // This is now properly suspended
                }

            }
            roomTransitionButtons.add(button)
            buttonNewY += 75
        }

        // Call custom initialization for this room
        customInit()
    }
}




// Concrete room implementations
class RoomOne : RoomScene() {

    override val roomName = "Cage"
    override val roomXmlString = "room_1.xml"
    override var roomDescription: String = "Dummy"

    // Add room items
    override val roomItems = listOf("Stake", "Saw")

    // Override the customInit method to position item next to "You see:" text
    override suspend fun SContainer.customInit() {
        // Add a collectible potion to the room near the "You see:" text
        activeItems = mutableMapOf("stake" to createCollectibleItem(
            x = 400.0,
            y = 700.0,
            itemId = "stake"
        ),
        "saw" to createCollectibleItem(
            x = 400.0,
            y = 700.0,
            itemId = "saw"
        ))

    }
    

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomTwo() } }
    )
}


class RoomTwo : RoomScene() {
    override val roomName = "Corner Hallway"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_2.xml"

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomNine() } },
        "West" to { sceneContainer.changeTo{ RoomThree() } },
        "South" to { sceneContainer.changeTo{ RoomE() } },
    )
}


class RoomThree : RoomScene() {
    override val roomName = "South Hallway"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_3.xml"

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "West" to { sceneContainer.changeTo{ RoomFour() } },
    )
}

class RoomFour : RoomScene() {
    override val roomName = "South Practice Room"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_4.xml"
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomFive() } },
    )
}

class RoomFive : RoomScene() {
    override val roomName = "Main Hall"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_5.xml"

    // Add hammer to room items
    override val roomItems = listOf("Leg")
    
    // Override customInit to add the hammer collectible near the "You see:" text
    override suspend fun SContainer.customInit() {
        // Add a collectible hammer to the room
        activeItems = mutableMapOf("leg" to
        createCollectibleItem(
            x = 400.0,
            y = 700.0,
            itemId = "leg"
        ))
    }
    
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomSix() } },
        "East" to { sceneContainer.changeTo{ RoomTen() } },
        "South" to { sceneContainer.changeTo{ RoomFour() } }
    )
}

class RoomSix : RoomScene() {
    override val roomName = "North Practice Room"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_6.xml"

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "East" to { sceneContainer.changeTo{ RoomSeven() } },
        "South" to { sceneContainer.changeTo{ RoomFive() } }
    )

}

class RoomSeven : RoomScene() {
    override val roomName = "North Hallway"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_7.xml"
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "West" to { sceneContainer.changeTo{ RoomSix() } },
        "East" to { sceneContainer.changeTo{ RoomEight() } },
        "South" to { sceneContainer.changeTo{ RoomThirteen() } }
    )
}

class RoomEight : RoomScene() {
    override val roomName = "Bedrooms"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_8.xml"

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "West" to { sceneContainer.changeTo{ RoomSeven() } },
        "South" to { sceneContainer.changeTo{ RoomNine() } }
    )

}

class RoomNine : RoomScene() {
    override val roomName = "Backstage"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_9.xml"
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomEight() } },
        "South" to { sceneContainer.changeTo{ RoomTwo() } },
    )
}

class RoomTen : RoomScene() {
    override val roomName = "Main Stage"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_10.xml"
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "Exit" to { sceneContainer.changeTo{ RoomEight() } }, // final area, win?
    )
}


class RoomThirteen : RoomScene() {
    override val roomName = "Locked Room"
    override var roomDescription = """
        Add Description
    """.trimIndent()

    override val roomXmlString = "room_13.xml"


    // Add room items
    override val roomItems = listOf("Key")


    // Override the customInit method to position item next to "You see:" text
    override suspend fun SContainer.customInit() {
        // Add a collectible green potion to the room near the "You see:" text
        activeItems = mutableMapOf("key" to
        createCollectibleItem(
            x = 400.0,
            y = 700.0,
            itemId = "key"
        ))
    }

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomSeven() } },
    )


}


class RoomE : RoomScene() {
    override val roomName = "Cage"
    override var roomDescription = """
        Add Description
    """.trimIndent()
    override val roomXmlString = "room_e.xml"


    // Add room items
    override val roomItems = listOf("Marionette")

    // Override the customInit method to position item next to "You see:" text
    override suspend fun SContainer.customInit() {
        // Add a collectible green potion to the room near the "You see:" text
        activeItems = mutableMapOf("marionette" to createCollectibleItem(
            x = 400.0,
            y = 700.0,
            itemId = "marionette"
        ))
    }

    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo { RoomTwo() } },
    )
}


class Flag (
    id : String ,
    status : Boolean
)
