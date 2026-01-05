package laba7;

class BaseText {
    private String value;

    public BaseText(String value) {
        this.value = value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public int getLength() {
        return value.length();
    }

    protected String getValue() {
        return value;
    }
}

class ExtendedText extends BaseText {
    public int count;

    public ExtendedText(int count, String value) {
        super(value);
        this.count = count;
    }

    public void setValue() {
        super.setValue("");
        count = 0;
    }

    @Override
    public void setValue(String value) {
        super.setValue(value);
    }

    public void setValue(int count) {
        this.count = count;
    }

    public void setValue(String value, int count) {
        super.setValue(value);
        this.count = count;
    }
}

public class Ex2 {
    static void main(String[] args) {
        ExtendedText obj = new ExtendedText(3, "Строка");

        obj.setValue();
        obj.setValue("Новый текст");
        obj.setValue(7);
        obj.setValue("Еще текст", 15);

        System.out.println(obj.getLength());
        System.out.println(obj.count);
    }
}

