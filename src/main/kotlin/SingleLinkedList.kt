package org.example

class SingleLinkedList : CustomList {

    // Узел списка — хранит значение и ссылку на следующий узел
    private data class Node(var value: Int, var next: Node? = null)

    private var head: Node? = null      // первый узел
    private var _size: Int = 0          // внутренний счётчик размера

    // Размер списка
    override val size: Int
        get() = _size

    // Добавить элемент в конец
    override fun add(element: Int) {
        val newNode = Node(element)
        if (head == null) {
            head = newNode
        } else {
            var current = head
            while (current!!.next != null) {
                current = current.next
            }
            current!!.next = newNode
        }
        _size++
    }

    // Добавить элемент в начало
    override fun addFirst(element: Int) {
        val newNode = Node(element, head)
        head = newNode
        _size++
    }

    // Получить элемент по индексу
    override fun get(index: Int): Int {
        checkIndex(index)
        var current = head
        repeat(index) { current = current!!.next }
        return current!!.value
    }

    // Установить значение по индексу
    override fun set(index: Int, value: Int) {
        checkIndex(index)
        var current = head
        repeat(index) { current = current!!.next }
        current!!.value = value
    }

    // Найти индекс первого вхождения элемента (-1 если не найден)
    override fun indexOf(element: Int): Int {
        var current = head
        var index = 0
        while (current != null) {
            if (current.value == element) return index
            current = current.next
            index++
        }
        return -1
    }

    // Удалить первое вхождение элемента
    override fun remove(element: Int): Boolean {
        if (head == null) return false

        // Случай: удаляем голову
        if (head!!.value == element) {
            head = head!!.next
            _size--
            return true
        }

        // Ищем узел перед нужным
        var current = head
        while (current!!.next != null) {
            if (current.next!!.value == element) {
                current.next = current.next!!.next
                _size--
                return true
            }
            current = current.next
        }
        return false
    }

    // Итератор для перебора элементов (нужен для Iterable<Int>)
    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            var current = head

            override fun hasNext(): Boolean = current != null

            override fun next(): Int {
                val value = current?.value
                    ?: throw NoSuchElementException()
                current = current!!.next
                return value
            }
        }
    }

    // Вспомогательная проверка индекса
    private fun checkIndex(index: Int) {
        if (index < 0 || index >= _size)
            throw IndexOutOfBoundsException("Index: $index, Size: $_size")
    }

    companion object {
        fun singleLinkedListOf(vararg items: Int) =
            items.fold(SingleLinkedList()) { list, item ->
                list.also { it.add(item) }
            }
    }
}