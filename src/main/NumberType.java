public class NumberType {
    int number;
    public void setNumber(Integer n) {
        number = n;
    }

    public Boolean isOdd() {
        return number % 2 != 0;
    }
}
