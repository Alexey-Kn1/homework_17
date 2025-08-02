public class LinkedStack {
    private Node tail; // ссылка на последний добавленный узел (обёртку)
    private int size; // размер стека, т.е. количество элементов в нём

    public LinkedStack() {
        tail = null;
        size = 0;
    }

    public void push(int value) {
        Node node = new Node(value); // создаём новый узел
        if (tail != null) { // если в стеке уже есть элементы
            node.setPrev(tail); // связываем новый узел с последним
        }
        tail = node; // назначаем новый узел последним узлом
        size++; // увеличиваем счётчик элементов
    }

    public int pop() {
        int res = tail.getValue();

        tail = tail.getPrev();

        size--;

        return res;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return tail == null;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "EMPTY";
        }

        Node current = tail;

        StringBuilder res = new StringBuilder();

        boolean first = true;

        while (current != null) {
            if (!first) {
                res.append(" -> ");
            }

            res.append(current.getValue());

            current = current.getPrev();

            first = false;
        }

        return res.toString();
    }
}
