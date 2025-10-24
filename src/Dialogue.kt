/**
 * Dialogue System for Circus Escape
 * 
 * Handles XML-based dialogue parsing, text progression, and choice management.
 * Supports branching conversations, item rewards, and flag-based conditions.
 * 
 * @author Group Project Orange
 * @version 1.0.0
 */
import korlibs.io.file.std.*
import korlibs.io.serialization.xml.*
import korlibs.time.*
import kotlin.time.*


class Dialogue(
    var textBody: String, ) {
    val optionTexts: ArrayList<DialogueOption> = ArrayList<DialogueOption>()
    lateinit var file : Xml
    var flag : String? = null
    var item: String? = null
    var enable = true
    var timeElapsed : Int = 0
    fun addOption( option : DialogueOption)
    {
        optionTexts.add(option)
    }

    fun fullDialogue() : Boolean
    {
        return timeElapsed > textBody.length
    }
    fun addTime()
    {
        if(timeElapsed <= textBody.length) timeElapsed++
    }

    fun getPartialText(): String {
        if(timeElapsed > textBody.length) return textBody
        return textBody.substring(0, timeElapsed)
    }
    fun changeText(nextString : String)
    {
        timeElapsed = 0
        textBody = file.child(nextString)?.child("dialogue")!!.text
        optionTexts.clear()
        for (option : Xml in file.child(nextString)!!.children("option"))
        {
            var temp = DialogueOption(option.child("string")!!.text, option.child("target")!!.text)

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
            addOption(temp)

        }

        if (file.child(nextString)?.child("item")!= null)
        {
            item = file.child(nextString)?.child("item")!!.text
        }
        else item = null
        if (file.child(nextString)?.child("flag") != null)
        {
            flag = file.child(nextString)?.child("flag")!!.text
        }
        else flag = null

    }


    companion object Factory {
        suspend fun create(roomXml : String): Dialogue {


            val file = resourcesVfs[roomXml].readXml()
            val root = Dialogue(file.child("start")?.child("dialogue")!!.text)
            root.file = file
            for (option : Xml in file.child("start")!!.children("option"))
            {
                var temp : DialogueOption = DialogueOption(option.child("string")!!.text, option.child("target")!!.text)
                if (option.child("lock") != null)
                {
                    println("has lock")
                    if(option.child("lock")!!.child("inv_id") != null)
                    {
                        temp.lock = Lock("inventory", option.child("lock")?.child("inv_id")!!.text)
                    }
                    if(option.child("lock")!!.child("flag_id") != null)
                    {
                        println("has lock")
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
    fun hasLock(): Boolean { return lock != null }
}
class Lock(
    val type: String,
    var id: String
)

