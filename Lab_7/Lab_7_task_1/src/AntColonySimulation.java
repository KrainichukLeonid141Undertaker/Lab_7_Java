public class AntColonySimulation {

    public static void main(String[] args) {
        double speed = 2.0;
        double radius = 10.0;

        Thread workerThread = new Thread(new WorkerAnt(20, 20, speed));
        workerThread.setName("Worker");

        Thread warriorThread = new Thread(new WarriorAnt(10, 10, radius, speed));
        warriorThread.setName("Warrior");

        System.out.println("--- Початок симуляції ---");

        workerThread.start();
        warriorThread.start();
    }
}

class WorkerAnt implements Runnable {
    private double startX, startY;
    private double currentX, currentY;
    private double speed;
    private boolean movingToCorner = true;

    public WorkerAnt(double startX, double startY, double speed) {
        this.startX = startX;
        this.startY = startY;
        this.currentX = startX;
        this.currentY = startY;
        this.speed = speed;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                double targetX = movingToCorner ? 0 : startX;
                double targetY = movingToCorner ? 0 : startY;

                double dx = targetX - currentX;
                double dy = targetY - currentY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance <= speed) {
                    currentX = targetX;
                    currentY = targetY;
                    System.out.printf("[%s] Дійшов до %s. Розворот!%n",
                            Thread.currentThread().getName(),
                            movingToCorner ? "кута [0;0]" : "дому");
                    movingToCorner = !movingToCorner;
                } else {
                    currentX += (dx / distance) * speed;
                    currentY += (dy / distance) * speed;
                }

                System.out.printf("[%s] Pos: [%.2f; %.2f]%n",
                        Thread.currentThread().getName(), currentX, currentY);

                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Потік робочого перервано");
        }
    }
}

class WarriorAnt implements Runnable {
    private double centerX, centerY;
    private double radius;
    private double speed;
    private double angle = 0;

    public WarriorAnt(double centerX, double centerY, double radius, double speed) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
        this.speed = speed;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                double x = centerX + radius * Math.cos(angle);
                double y = centerY + radius * Math.sin(angle);

                System.out.printf("[%s] Pos: [%.2f; %.2f] (Angle: %.2f)%n",
                        Thread.currentThread().getName(), x, y, angle);

                double angularSpeed = speed / radius;
                angle += angularSpeed;

                if (angle >= 2 * Math.PI) {
                    angle -= 2 * Math.PI;
                }

                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Потік воїна перервано");
        }
    }
}