package polimorfizim;

public interface Shape {
    double areaCalculate =();

    default double perimeterCalculate (){
        return areaCalculate();
    }
}
