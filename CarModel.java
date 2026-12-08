import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * The CarModel holds the cars and the screen they drive in
 */

public class CarModel {
    // Size of a car on the screen
    public static final int CAR_WIDTH = 100;
    public static final int CAR_HEIGHT = 60;

    private final List<Car> cars = new ArrayList<>();
    private final List<ModelObserver> observers = new ArrayList<>();
    private final int width;
    private final int height;

    public CarModel(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    // Read-only list, other classes can look at the cars but not change the list
    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void addObserver(ModelObserver o) {
        observers.add(o);
    }

    private void notifyObservers() {
        for (ModelObserver o : observers) {
            o.update();
        }
    }

    public void update() {
        int maxX = width - CAR_WIDTH;
        int maxY = height - CAR_HEIGHT;

        for (Car car : cars) {
            car.move();

            if (car.getX() < 0 || car.getX() > maxX ||
                    car.getY() < 0 || car.getY() > maxY) {
                car.stopEngine();
                car.setPosition(
                        Math.max(0, Math.min(maxX, car.getX())),
                        Math.max(0, Math.min(maxY, car.getY()))
                );
                car.turnRight();
                car.turnRight();
                car.startEngine();
            }
        }
        notifyObservers();
    }

    // amount is 0-100, Car.gas wants 0-1
    public void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }

    public void brake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    // Works for every car with a turbo, not just Saab95
    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOn();
            }
        }
    }

    public void  turboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOff();
            }
        }
    }
}