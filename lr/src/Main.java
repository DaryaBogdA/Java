class Main{

    public static void main(String[] args) {

        asdf tom = new asdf(); // вызов конструктора по умолчанию

        tom.name = "Tom";
        tom.age = 41;

        tom.print();
    }
}

class asdf{

    String name;
    int age;

    void print(){

        System.out.printf("Name: %s; Age: %d\n", name, age);
    }
}