import korlibs.io.file.std.*
import korlibs.io.serialization.xml.*


class Dialogue(
    var textBody: String, ) {
    val optionTexts: ArrayList<DialogueOption> = ArrayList<DialogueOption>()
    lateinit var file : Xml
    val enable = true
    fun addOption( option : DialogueOption)
    {
        optionTexts.add(option)
    }

    fun changeText(nextString : String)
    {
        textBody = file.child(nextString)?.child("dialogue")!!.text
        optionTexts.clear()
        for (option : Xml in file.child(nextString)!!.children("option"))
        {
            addOption(DialogueOption(option.child("string")!!.text, option.child("target")!!.text))
        }

    }
    companion object Factory {
        suspend fun create(roomXml : String): Dialogue {


            val file = resourcesVfs[roomXml].readXml()
            val root: Dialogue = Dialogue(file.child("start")?.child("dialogue")!!.text)
            root.file = file
            for (option : Xml in file.child("start")!!.children("option"))
            {
                println(option.child("string")!!.text)
                println(option.child("target")!!.text)
                root.addOption(DialogueOption(option.child("string")!!.text, option.child("target")!!.text))
            }
            return root

        }
    }
}

class DialogueOption(
    val text: String,
    val next: String
)

