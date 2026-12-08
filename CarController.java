import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in an appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    private final CarModel model;
    private final CarView frame;

    public CarController(CarModel model, CarView frame) {
        this.model = model;
        this.frame = frame;
        handleInput();
    }

    // Connects every button in the view to a method in the model
    private void handleInput() {
        frame.getGasButton().addActionListener(e -> model.gas(frame.getGasAmount()));
        frame.getBrakeButton().addActionListener(e -> model.brake(frame.getGasAmount()));
        frame.getLeftButton().addActionListener(e -> model.turnLeft());
        frame.getRightButton().addActionListener(e -> model.turnRight());
        frame.getTurboOnButton().addActionListener(e -> model.turboOn());
        frame.getTurboOffButton().addActionListener(e -> model.turboOff());
        frame.getStartButton().addActionListener(e -> model.startAllCars());
        frame.getStopButton().addActionListener(e -> model.stopAllCars());
    }

    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.update();
            frame.update();
        }
    }
}
