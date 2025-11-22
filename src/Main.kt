fun shiftAndRemove(list: MutableList<Int>, k: Int) {
    for (i in k until list.size - 1) {
        list[i] = list[i + 1]
    }
    list.removeAt(list.size - 1)
}

fun diff(set1: Set<Any>, set2: Set<Any>, set3: Set<Any>, symmetric: Boolean = true): Set<Any> {
    return if (symmetric) {
        set1.symmetricDifference(set2).symmetricDifference(set3)
    } else {
        set1.minus(set2).minus(set3)
    }
}

fun <T> Set<T>.symmetricDifference(other: Set<T>): Set<T> {
    return this.union(other).minus(this.intersect(other))
}

class GenealogicalTree {
    private val tree = mutableMapOf<String, String>()
    private val heights = mutableMapOf<String, Int>()

    fun addRelationship(child: String, parent: String) {
        tree[child] = parent
    }

    fun calculateHeights() {
        val allPeople = tree.keys + tree.values
        val founder = allPeople.find { it !in tree.keys } ?: return

        heights[founder] = 0

        for (person in allPeople.sorted()) {
            calculateHeight(person)
        }
    }

    private fun calculateHeight(person: String): Int {
        if (person in heights) return heights[person]!!

        val parent = tree[person]
        val height = if (parent != null) {
            calculateHeight(parent) + 1
        } else {
            0
        }

        heights[person] = height
        return height
    }

    fun printHeights() {
        heights.entries.sortedBy { it.key }.forEach { (name, height) ->
            println("$name $height")
        }
    }
}
fun main() {
    println("=== ЗАДАЧА 1: СДВИГ И УДАЛЕНИЕ ===")
    val list = mutableListOf(1, 2, 3, 4, 5)
    println("Исходный список: $list")
    shiftAndRemove(list, 2)
    println("После удаления элемента с индексом 2: $list")
    println()

    println("=== ЗАДАЧА 2: РАЗНОСТЬ МНОЖЕСТВ ===")
    val set1 = setOf(1, 2, 3, 4, 5)
    val set2 = setOf(3, 4, 5, 6, 7)
    val set3 = setOf(5, 6, 7, 8, 9)

    println("Множество 1: $set1")
    println("Множество 2: $set2")
    println("Множество 3: $set3")
    println("Симметричная разность: ${diff(set1, set2, set3, true)}")
    println("Простая разность: ${diff(set1, set2, set3, false)}")
    println()

    println("=== ЗАДАЧА 3: ГЕНЕАЛОГИЧЕСКОЕ ДРЕВО ===")
    val tree = GenealogicalTree()

    tree.addRelationship("Alexei", "PeterI")
    tree.addRelationship("Anna", "PeterI")
    tree.addRelationship("Elizabeth", "PeterI")
    tree.addRelationship("PeterII", "Alexei")
    tree.addRelationship("PeterIII", "Anna")

    tree.calculateHeights()
    tree.printHeights()
}

fun calculateHeightsSimple(relationships: List<Pair<String, String>>) {
    val parentMap = relationships.toMap()
    val allPeople = (parentMap.keys + parentMap.values).toSortedSet()
    val heights = mutableMapOf<String, Int>()

    fun getHeight(person: String): Int {
        if (person in heights) return heights[person]!!
        val parent = parentMap[person]
        val height = if (parent != null) getHeight(parent) + 1 else 0
        heights[person] = height
        return height
    }

    allPeople.forEach { person ->
        getHeight(person)
    }

    allPeople.forEach { person ->
        println("$person ${heights[person]}")
    }
}

fun additionalDemo() {
    println("\n=== ДОПОЛНИТЕЛЬНАЯ ДЕМОНСТРАЦИЯ ===")

    println("Задача 1:")
    val numbers = mutableListOf(10, 20, 30, 40, 50, 60)
    println("До: $numbers")
    shiftAndRemove(numbers, 1)
    println("После удаления индекса 1: $numbers")

    println("\nЗадача 2 со строками:")
    val strSet1 = setOf("a", "b", "c", "d")
    val strSet2 = setOf("c", "d", "e", "f")
    val strSet3 = setOf("d", "e", "f", "g")
    println("Разность: ${diff(strSet1, strSet2, strSet3, false)}")

    println("\nЗадача 3 альтернативная:")
    val relations = listOf(
        "Alexei" to "PeterI",
        "Anna" to "PeterI",
        "Elizabeth" to "PeterI",
        "PeterII" to "Alexei",
        "PeterIII" to "Anna"
    )
    calculateHeightsSimple(relations)
}