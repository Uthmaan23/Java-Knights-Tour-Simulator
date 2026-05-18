package main;

import logic.ClosedTour;
import logic.OpenTour;
import ui.KnightsTourDisplay;
import javax.swing.SwingUtilities;

/**
 * The main class is the entry point for the program
 * It acts as the "Controller" connecting the frontend with the backend
 */
public class Main {
    public static void main(String[] args) {

        // SwingUtilities.invokeLater is used to ensure creation and modification of the GUI happens on the Event Dispatch Thread (EDT), preventing crashes or freezing.
        SwingUtilities.invokeLater(() -> {

            // Initialise the main UI window
            KnightsTourDisplay display = new KnightsTourDisplay();

            // Defines what happens when the user clicks the "Start Simulation Button"
            display.addStartListener(e -> {

                // Disable the start button to prevent multiple overlapping simulations
                display.setStartButtonEnabled(false);

                // Empty the board for a new simulation
                display.resetBoard();

                // Create a new thread for the simulation to prevent freezing or glitches
                Thread simThread = new Thread(() -> {

                    // Check which option of the knights tour has been selected
                    if (display.isClosedMode()){
                        ClosedTour closedTour = new ClosedTour(display);
                        closedTour.run();
                    } else {
                        OpenTour openTour = new OpenTour(display);
                        openTour.run();
                    }
                });

                // Start the simulation
                simThread.start();
            });
        });
    }
}