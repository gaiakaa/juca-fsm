public class JucaFMS {

    enum State { working, eating, sleeping }
    public static void main(String[] args) throws Exception {
        
        int hunger = 0;
        int fatigue = 0;
        State currentState = State.working;

        System.out.println("Hora de ir para o trabalho!");

        for (int tick = 1; tick <= 30; tick++) {
            System.out.println("------------------------------");

            switch (currentState) {
                case working:
                    hunger += 2;
                    fatigue += 5;
                    System.out.println("Trabalhando...");
                    break;
                case eating:
                    hunger -= 5;
                    System.out.println("Comendo...");
                    break;
                case sleeping:
                    hunger += 1;
                    fatigue -= 10;
                    System.out.println("Dormindo...");
                    break;
            }

            hunger = Math.max(hunger, 0);
            fatigue = Math.max(fatigue, 0);

            System.out.println("Fome: " + hunger + "\nCansaço: " + fatigue);

            switch (currentState) {
                case working:
                    if (fatigue > 50) {
                        currentState = State.sleeping;
                        System.out.println("Bateu um sono...");
                    } else if (hunger > 10) {
                        currentState = State.eating;
                        System.out.println("Bateu uma fome...");
                    }
                    break;
                case eating:
                    if (hunger <= 0) {
                        currentState = State.working;
                        System.out.println("Ufa! Já estou cheio... \nHora de ir para o trabalho!");
                    }
                    break;
                case sleeping:
                    if (fatigue <= 0) {
                        if (hunger > 0) {
                            currentState = State.working;
                            System.out.println("Hora de ir para o trabalho!");
                        } else {
                            currentState = State.eating;
                            System.out.println("Bateu uma fome...");
                        }
                    }
                    break;
            }
        Thread.sleep(1000);
        }
    }
}
