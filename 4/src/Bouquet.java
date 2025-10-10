import java.util.ArrayList;
import java.util.List;

public class Bouquet {
    private List<Flower> flowers = new ArrayList<Flower>();
    private List<Accessory> accessoryes = new ArrayList<Accessory>();

    public void addFlower(Flower flower) {
        flowers.add(flower);
    }

    public void addAccesory(Accessory accessory) {
        accessoryes.add(accessory);
    }

    public double allPrice() {
        double summa = 0;
        for (Flower flower : flowers) {
            summa += flower.getPrice();
        }
        for (Accessory accessory : accessoryes) {
            summa += accessory.getPrice();
        }
        return summa;
    }

    public void sortByDays() {
        for (int i = 0; i < flowers.size() - 1; i++) {
            for (int j = 0; j < flowers.size() - 1; j++) {
                Flower f1 = flowers.get(j);
                Flower f2 = flowers.get(j + 1);
                if (f1.days() < f2.days()) {
                    flowers.set(j, f2);
                    flowers.set(j + 1, f1);
                }
            }
        }
    }

    public void stemChoise(double choise){
        boolean flag = false;
        for(Flower flower : flowers){
            if(flower.getLengthStem() == choise){
                flag = true;
                System.out.println(flower.toString());
                break;
            }
        }
        if(!flag){
            System.out.println("Not found(");
        }
    }

    public void show() {
        System.out.println("---------Bouquet--------");
        for (Flower flower : flowers) {
            System.out.println(flower.toString());
        }
        for (Accessory accessory : accessoryes) {
            System.out.println(accessory.toString());
        }
        System.out.println("All price: " + allPrice());
    }

}
