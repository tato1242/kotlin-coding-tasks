class FastDeleteSet {
    private val map = mutableMapOf<Int, Int>()
    private val list = mutableListOf<Int>()

    fun insert(value: Int) {
        if (!map.containsKey(value)) {
            list.add(value)
            map[value] = list.lastIndex
        }
    }

    fun delete(value: Int): Boolean {
        val index = map[value] ?: return false
        val lastValue = list.last()
        list[index] = lastValue
        map[lastValue] = index
        list.removeAt(list.lastIndex)
        map.remove(value)
        return true
    }

    fun contains(value: Int): Boolean = map.containsKey(value)

    fun getAll(): List<Int> = list.toList()
}

fun main() {
    val set = FastDeleteSet()
    set.insert(10)
    set.insert(20)
    set.insert(30)
    println("Set after inserts: ${set.getAll()}")
    set.delete(20)
    println("Set after delete(20): ${set.getAll()}")
}
