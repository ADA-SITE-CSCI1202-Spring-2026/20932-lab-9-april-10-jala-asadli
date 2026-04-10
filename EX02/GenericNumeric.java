public class GenericNumeric<T extends Number> {

    private T value;

    public GenericNumeric(T value) {
        this.value = value;
    }

    public double reciprocal() {
        return 1.0 / value.doubleValue();
    }

    public double fraction() {
        double d = value.doubleValue();
        return d - (long) d;   
    }

    public <U extends Number> boolean absEqual(U other) {
        return Math.abs(this.value.doubleValue()) == Math.abs(other.doubleValue());
    }

    public static void main(String[] args) {

        GenericNumeric<Integer> intNum = new GenericNumeric<>(4);
        System.out.println("Reciprocal of 4: " + intNum.reciprocal());      

        GenericNumeric<Double> dblNum = new GenericNumeric<>(2.5);
        System.out.println("Reciprocal of 2.5: " + dblNum.reciprocal());    

        GenericNumeric<Double> fracNum = new GenericNumeric<>(9.76);
        System.out.println("Fraction of 9.76: " + fracNum.fraction());      

        GenericNumeric<Float> floatNum = new GenericNumeric<>(3.14f);
        System.out.println("Fraction of 3.14: " + floatNum.fraction());    

        GenericNumeric<Double> a = new GenericNumeric<>(-3.0);
        Float b = 3.0f;
        System.out.println("absEqual(-3.0, 3.0f): " + a.absEqual(b));       

        GenericNumeric<Double> c = new GenericNumeric<>(5.0);
        Integer d = 7;
        System.out.println("absEqual(5.0, 7): " + c.absEqual(d));          
    }
}