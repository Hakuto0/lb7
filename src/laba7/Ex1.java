package laba7;

class SuperClass {
    private String text;

    public SuperClass(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "SuperClass: text = \"" + text + "\"";
    }
}

class SubClass extends SuperClass {
    private String extraText;

    public SubClass(String text) {
        super(text);
        this.extraText = "";
    }

    public SubClass(String text, String extraText) {
        super(text);
        this.extraText = extraText;
    }

    @Override
    public String toString() {
        return "SubClass: text = \"" + super.toString()
                + "\", extraText = \"" + extraText + "\"";
    }
}

public class Ex1 {
    static void main(String[] args) {
        SuperClass obj1 = new SuperClass("Текст суперкласса");
        SubClass obj2 = new SubClass("Текст суперкласса");
        SubClass obj3 = new SubClass("Текст суперкласса", "Текст подкласса");

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
    }
}

