import korlibs.io.file.std.*
import korlibs.io.serialization.xml.*


class Dialogue(
    val textBody: String, ) {
    val optionTexts: ArrayList<DialogueOption> = ArrayList<DialogueOption>()
    val enable = true
    fun addOption( option : DialogueOption)
    {
        optionTexts.add(option)
    }

    companion object Factory {
        suspend fun create(roomNumber : Int): Dialogue {

            when (roomNumber) {
                1 -> {
                    val file: Xml = resourcesVfs["room_1.xml"].readXml()
                    println("Testing Testing!")
                    println(file.child("String")!!.text)
                    val root: Dialogue = Dialogue(file.child("String")!!.text)
                    return root
                }

            }
            return Dialogue("")
        }
    }
}

class DialogueOption(
    val text: String,
    val next: Dialogue
)

