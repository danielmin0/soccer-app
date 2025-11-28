package ie.setu.soccerapp.persistence

interface Serializer {

    @Throws(Exception::class)
    fun write(obj: Any?)

    @Throws(Exception::class)
    fun read(): Any?
}
