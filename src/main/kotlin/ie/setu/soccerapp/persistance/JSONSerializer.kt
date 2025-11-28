package ie.setu.soccerapp.persistence

import com.thoughtworks.xstream.XStream
import com.thoughtworks.xstream.io.json.JettisonMappedXmlDriver
import ie.setu.soccerapp.models.Player
import ie.setu.soccerapp.models.Training
import ie.setu.soccerapp.models.TrainingPlayers
import java.io.File
import java.io.FileReader
import java.io.FileWriter

class JSONSerializer(private val file: File) : Serializer {

    @Throws(Exception::class)
    override fun read(): Any? {
        val xStream = XStream(JettisonMappedXmlDriver())
        xStream.allowTypes(
            arrayOf(
                Player::class.java,
                Training::class.java,
                TrainingPlayers::class.java
            )
        )
        val inputStream = xStream.createObjectInputStream(FileReader(file))
        val obj = inputStream.readObject()
        inputStream.close()
        return obj
    }

    @Throws(Exception::class)
    override fun write(obj: Any?) {
        val xStream = XStream(JettisonMappedXmlDriver())
        val outputStream = xStream.createObjectOutputStream(FileWriter(file))
        outputStream.writeObject(obj)
        outputStream.close()
    }
}
