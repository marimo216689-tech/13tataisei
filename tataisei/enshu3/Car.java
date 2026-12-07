package tataisei.enshu3;

public class Car implements Drive {
    @Override
    public void drive() {
        System.out.println("乗用車が走ります。");
    }
}
