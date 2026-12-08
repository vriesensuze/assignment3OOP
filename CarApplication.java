import javax.swing.*;
import java.awt.event.ActionEvent;
import java. awt.event.ActionListener;

public class CarApplication {
    private static final int delay = 50;
    private static Timer timer;

    public static void main(String[] args) {
        CarModel model = new CarModel(CarView.X, CarView.Y - 240);

        model.addCar(CarFactory.createVolvo240());
        Car saab = CarFactory.createSaab95();
        saab.setPosition(100, 100);
        model.addCar(saab);

        CarView view = new CarView("CarSim 1.0", model);
        model.addObserver(view);
        new CarController(model, view);

        timer = new Timer(delay, new TimerListener(model));
        timer.start();
    }

    private static class TimerListener implements ActionListener {
        private final CarModel model;

        TimerListener(CarModel model) {
            this.model = model;
        }

        public void actionPerformed(ActionEvent e) {
            model.update();
        }
    }
}