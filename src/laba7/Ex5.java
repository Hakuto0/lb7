package laba7;

class Parent {
    private String text;

    public Parent(String text) {
        this.text = text;
    }

    public void display() {
        System.out.println("Parent: text = " + text);
    }

    protected String getText() {
        return text;
    }
}

class ChildInt extends Parent {
    protected int number;

    public ChildInt(String text, int number) {
        super(text);
        this.number = number;
    }

    @Override
    public void display() {
        System.out.println("ChildInt: text = " + getText() + ", number = " + number);
    }
}

class ChildChar extends Parent {
    protected char symbol;

    public ChildChar(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }

    @Override
    public void display() {
        System.out.println("ChildChar: text = " + getText() + ", symbol = " + symbol);
    }
}

public class Ex5 {
    static void main(String[] args) {
        Parent p = new Parent("Суперкласс");
        ChildInt cInt = new ChildInt("Подкласс Int", 100);
        ChildChar cChar = new ChildChar("Подкласс Char", 'A');

        System.out.println("Прямой вызов методов:");
        p.display();
        cInt.display();
        cChar.display();

        System.out.println("\nВызов через переменную суперкласса:");
        Parent ref;

        ref = cInt;
        ref.display();

        ref = cChar;
        ref.display();
    }
}

