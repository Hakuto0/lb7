package laba7;

class FirstClass {
    public int number;

    public FirstClass(int number) {
        this.number = number;
    }

    public void setValue(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "FirstClass: number = " + number;
    }
}

class SecondClass extends FirstClass {
    public char symbol;

    public SecondClass(int number, char symbol) {
        super(number);
        this.symbol = symbol;
    }

    public void setValue(int number, char symbol) {
        this.number = number;
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "SecondClass: number = " + number + ", symbol = " + symbol;
    }
}

class ThirdClass extends SecondClass {
    public String text;

    public ThirdClass(int number, char symbol, String text) {
        super(number, symbol);
        this.text = text;
    }

    public void setValue(int number, char symbol, String text) {
        this.number = number;
        this.symbol = symbol;
        this.text = text;
    }

    @Override
    public String toString() {
        return "ThirdClass: number = " + number + ", symbol = " + symbol + ", text = " + text;
    }
}

public class Ex3 {
    static void main(String[] args) {
        FirstClass a = new FirstClass(10);
        SecondClass b = new SecondClass(20, 'A');
        ThirdClass c = new ThirdClass(30, 'B', "Текст");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}

