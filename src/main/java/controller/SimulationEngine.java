/*package controller;

import model.Ecosystem;
import model.SimulationConfig;
import javafx.application.Platform;
import java.util.Timer;
import java.util.TimerTask;

public class SimulationEngine {
    private static SimulationEngine instance;
    private Ecosystem ecosystem;
    private SimulationConfig config;
    private int simulationSpeed = 100; // ms per tick
    private boolean isRunning = false;
    private Timer timer;
    private Runnable onTickUpdate;

    private SimulationEngine() {}

    public static SimulationEngine getInstance() {
        if (instance == null) {
            instance = new SimulationEngine();
        }
        return instance;
    }

    public void setEcosystem(Ecosystem ecosystem) {
        this.ecosystem = ecosystem;
    }

    public Ecosystem getEcosystem() {
        return ecosystem;
    }

    public void setConfig(SimulationConfig config) {
        this.config = config;
    }
    
    public SimulationConfig getConfig() {
        return config;
    }

    public void setOnTickUpdate(Runnable onTickUpdate) {
        this.onTickUpdate = onTickUpdate;
    }
    
    public void setSimulationSpeed(int speed) {
        this.simulationSpeed = speed;
        if (isRunning) {
            pause();
            start();
        }
    }

    public int getSimulationSpeed() {
        return simulationSpeed;
    }

    public void start() {
        if (!isRunning && ecosystem != null) {
            isRunning = true;
            timer = new Timer(true);
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    step();
                }
            }, 0, simulationSpeed);
        }
    }

    public void pause() {
        if (isRunning) {
            isRunning = false;
            if (timer != null) {
                timer.cancel();
            }
        }
    }

    public void step() {
        if (ecosystem != null && isRunning) {
            ecosystem.tick();
            if (onTickUpdate != null) {
                Platform.runLater(onTickUpdate);
            }
        }
    }

    public boolean isRunning() {
        return isRunning;
    }
}*/

package controller;

import model.Ecosystem;
import model.SimulationConfig;

public class SimulationEngine {
    private static SimulationEngine instance;
    private Ecosystem ecosystem;
    private SimulationConfig config;

    // Singleton Pattern
    private SimulationEngine() {}

    public static SimulationEngine getInstance() {
        if (instance == null) {
            instance = new SimulationEngine();
        }
        return instance;
    }

    public void setEcosystem(Ecosystem ecosystem) {
        this.ecosystem = ecosystem;
    }

    public Ecosystem getEcosystem() {
        return ecosystem;
    }

    public void setConfig(SimulationConfig config) {
        this.config = config;
    }
    
    public SimulationConfig getConfig() {
        return config;
    }

    // Hàm step giờ đây hoàn toàn tự do, UI gọi là chạy!
    public void step() {
        if (ecosystem != null) {
            ecosystem.tick();
        }
    }
}
