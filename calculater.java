class calculater {
    //attributes
    String brands;
    String color;
    String size;

    void powerOn() {
        System.out.println("power on");
    }

    int add(int a,int b){
        return a+b;
    }

    int sub(int a,int b){
        return a-b;
    }
    int mult(int a,int b){
        return a*b;
    }
    int div(int a,int b) {
        return a / b;
    }
    public static void main(String[] args) {
        calculater calc = new calculater();  // create object

        calc.powerOn();  // call method

        System.out.println("Add: " + calc.add(5, 3));
        System.out.println("Sub: " + calc.sub(5, 3));
        System.out.println("Div: " + calc.div(6, 3));
        System.out.println("Mult: " + calc.mult(5, 3));
    }
}


