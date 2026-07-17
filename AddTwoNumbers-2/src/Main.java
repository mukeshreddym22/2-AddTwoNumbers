import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        /*LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(2);
        l1.add(3);
        l1.add(4);
        LinkedList<Integer> l2 = new LinkedList<>();
        l2.add(6);
        l2.add(7);
        l2.add(8);
        System.out.println(addTwoNumbers(l1,l2));*/
        Circle circle = new Circle();
        circle.render();
        Polygon polygon = new Polygon();
        polygon.render();
    }
    public static LinkedList<Integer> addTwoNumbers(LinkedList<Integer> l1, LinkedList<Integer> l2) {
        StringBuilder sb1 = new StringBuilder();
        for (Integer digit : l1) {
            sb1.append(digit);
        }
        sb1.reverse();
        StringBuilder sb2 = new StringBuilder();
        for (Integer digit : l2) {
            sb2.append(digit);

        }
        sb2.reverse();
        int num1 = Integer.parseInt(sb1.toString());
        int num2 = Integer.parseInt(sb2.toString());

        int sum = num1+num2;

        LinkedList<Integer> ll = new LinkedList<>();

        while(sum != 0){
            ll.add(sum%10);
            sum/=10;
        }

        return ll;
    }
}