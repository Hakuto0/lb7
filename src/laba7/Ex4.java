package laba7;

class CharClass {
    public char symbol;

    public CharClass(char symbol) {
        this.symbol = symbol;
    }

    public CharClass(CharClass other) {
        this.symbol = other.symbol;
    }

    @Override
    public String toString() {
        return "CharClass: symbol = " + symbol;
    }
}

class StringClass extends CharClass {
    public String text;

    public StringClass(char symbol, String text) {
        super(symbol);
        this.text = text;
    }

    public StringClass(StringClass other) {
        super(other);
        this.text = other.text;
    }

    @Override
    public String toString() {
        return "StringClass: symbol = " + symbol + ", text = " + text;
    }
}

class IntClass extends StringClass {
    public int number;

    public IntClass(char symbol, String text, int number) {
        super(symbol, text);
        this.number = number;
    }

    public IntClass(IntClass other) {
        super(other);
        this.number = other.number;
    }

    @Override
    public String toString() {
        return "IntClass: symbol = " + symbol + ", text = " + text + ", number = " + number;
    }
}

public class Ex4 {
    static void main(String[] args) {
        CharClass a = new CharClass('X');
        CharClass aCopy = new CharClass(a);

        StringClass b = new StringClass('Y', "Текст");
        StringClass bCopy = new StringClass(b);

        IntClass c = new IntClass('Z', "Еще текст", 42);
        IntClass cCopy = new IntClass(c);

        System.out.println(a);
        System.out.println(aCopy);

        System.out.println(b);
        System.out.println(bCopy);

        System.out.println(c);
        System.out.println(cCopy);
    }
}

