//package edu.nku.groupapp

import korlibs.korge.ui.*
import korlibs.korge.view.*
import korlibs.image.color.*
import korlibs.image.text.*
import korlibs.korge.input.*
import korlibs.korge.scene.*
import korlibs.korge.view.onClick
import korlibs.math.geom.*

// Base class for all rooms
abstract class RoomScene : Scene() {
    abstract val roomDescription: String
    abstract val roomName: String
    open val roomItems: List<String> = emptyList()
    open fun getRoomExits(): Map<String, suspend () -> Unit> = emptyMap()

    override suspend fun SContainer.sceneMain() {
        val roomExits = getRoomExits()
        // Common room layout
        text(roomName) {
            position(50, 50)
            scale(1.5)
            color = Colors.PURPLE
            alignment = TextAlignment.CENTER
        }

        textBlock(
            RichTextData(roomDescription, color = Colors.WHITE),
            size = Size(500f, 100f),
            align = TextAlignment.CENTER
        ){
            position(50, 100)
        }

        if (roomItems.isNotEmpty()) {
            text("You see: ${roomItems.joinToString()}") {
                position(50, 180)
                color = Colors["#ADD8E6"]
            }
        }

        val buttonSpace = (width-(UIButton.DEFAULT_SIZE.width*roomExits.size))/(roomExits.size+2)
        var buttonX = buttonSpace
        roomExits.forEach { (direction, action) ->
            uiButton("Go $direction") {

                position( buttonX, 400)
                onClick {
                    action() // This is now properly suspended
                }
            }
            buttonX += (UIButton.DEFAULT_SIZE.width+buttonSpace)
        }
    }
}

// Concrete room implementations
class RoomOne : RoomScene() {
    override val roomName = "Room One"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomTwo() } }
    )
}

class RoomTwo : RoomScene() {
    override val roomName = "Room Two"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomNine() } },
        "West" to { sceneContainer.changeTo{ RoomThree() } },
    )
}
class RoomThree : RoomScene() {
    override val roomName = "Room Three"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "South" to { sceneContainer.changeTo{ RoomTwelve() } },
        "West" to { sceneContainer.changeTo{ RoomFour() } },
    )
}
class RoomFour : RoomScene() {
    override val roomName = "Room Four"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomFive() } },
    )
}
class RoomFive : RoomScene() {
    override val roomName = "Room Five"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "North" to { sceneContainer.changeTo{ RoomSix() } },
        "West" to { sceneContainer.changeTo{ RoomEleven() } },
        "East" to { sceneContainer.changeTo{ RoomTen() } },
    )
}
class RoomSix : RoomScene() {
    override val roomName = "Room Six"
    override val roomDescription = """
        Add Description
    """.trimIndent()
//    override val roomExits = mapOf(
//        "North" to { sceneContainer.changeTo{ DarkCaveEntrance() } },
//        "East" to { sceneContainer.changeTo{ RiverBank() } }
//    )
}
class RoomSeven : RoomScene() {
    override val roomName = "Room Seven"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "East" to { sceneContainer.changeTo{ RoomSeven() } },
    )
}
class RoomEight : RoomScene() {
    override val roomName = "Room Eight"
    override val roomDescription = """
        Add Description
    """.trimIndent()
//    override val roomExits = mapOf(
//        "North" to { sceneContainer.changeTo{ DarkCaveEntrance() } },
//        "East" to { sceneContainer.changeTo{ RiverBank() } }
//    )
}
class RoomNine : RoomScene() {
    override val roomName = "Room Nine"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "East" to { sceneContainer.changeTo{ RoomEight() } },
        "South" to { sceneContainer.changeTo{ RoomThirteen() } },
    )
}
class RoomTen : RoomScene() {
    override val roomName = "Room Ten"
    override val roomDescription = """
        Add Description
    """.trimIndent()
    override fun getRoomExits(): Map<String, suspend () -> Unit> = mapOf(
        "Exit" to { sceneContainer.changeTo{ RoomEight() } }, // final area, win?
    )
}


class RoomEleven : RoomScene() {
    override val roomName = "Room Eleven"
    override val roomDescription = """
        Add Description
    """.trimIndent()

}

class RoomTwelve : RoomScene() {
    override val roomName = "Room Twelve"
    override val roomDescription = """
        Add Description
    """.trimIndent()

}
class RoomThirteen : RoomScene() {
    override val roomName = "Room Thirteen"
    override val roomDescription = """
        Add Description
    """.trimIndent()

}
class RoomFourteen : RoomScene() {
    override val roomName = "Room Fourteen"
    override val roomDescription = """
        Add Description
    """.trimIndent()
}
