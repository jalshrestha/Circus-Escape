import korlibs.io.file.std.*
import korlibs.io.serialization.xml.*


class Dialogue(
    var textBody: String, ) {
    val optionTexts: ArrayList<DialogueOption> = ArrayList<DialogueOption>()
    lateinit var file : Xml
    var flag : String? = null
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
            println(option.child("target")!!.text)
            addOption(DialogueOption(option.child("string")!!.text, option.child("target")!!.text))
        }
        if (file.child(nextString)?.child("flag") != null)
        {
            flag = file.child(nextString)?.child("flag")!!.text
        }
        else flag = null

    }
    companion object Factory {
        suspend fun create(roomXml : String): Dialogue {


            val file = resourcesVfs[roomXml].readXml()
            val root: Dialogue = Dialogue(file.child("start")?.child("dialogue")!!.text)
            root.file = file
            for (option : Xml in file.child("start")!!.children("option"))
            {
                var temp : DialogueOption = DialogueOption(option.child("string")!!.text, option.child("target")!!.text)

                if (option.child("lock") != null)
                {
                    if(option.child("lock")!!.child("inv_id") != null)
                    {
                        temp.lock = Lock("inventory", option.child("lock")?.child("inv_id")!!.text)
                    }
                    if(option.child("lock")!!.child("flag_id") != null)
                    {
                        temp.lock = Lock("flag", option.child("lock")?.child("flag_id")!!.text)
                    }
                }
                root.addOption(temp)
            }
            return root

        }
    }
}

class DialogueOption(
    val text: String,
    val next: String,
    var lock: Lock? = null

) {
    fun hasLock(): Boolean { return lock == null }
}
class Lock(
    val type: String,
    var id: String
)

