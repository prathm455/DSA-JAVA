//Multiple inheritance


interface FitnessTracker{
    void trackSteps();
    void calculateCalories();
}

interface NotificationDevice{
    void receiveMessage();
    void setAlarm();
}


class SmartWatch implements FitnessTracker,NotificationDevice{
    @Override
    public void trackSteps() {
        System.out.println("Today i complete 100 steps.");        
    }

    @Override
    public  void calculateCalories(){
        System.out.println("Calories burned: 250 kcal");
    }

    @Override
    public void receiveMessage(){
        System.out.println("New WhatsApp message received!");
    }

    @Override
    public void setAlarm(){
        System.out.println("Alarm reminder: 7:00 AM");
    }
}

public class Multiple {
        public static void main(String[] args) {
            SmartWatch s1=new SmartWatch();

            System.out.println("Mutliple Inheritance:");
            System.out.println();

            s1.trackSteps();
            s1.calculateCalories();

            System.out.println();
            s1.receiveMessage();
            s1.setAlarm();
        }
}
