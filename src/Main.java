public class Main {
    public static void main(String[] args) {
        Clock brlClock = new BRLClock();
        brlClock.setSecond(10);
        brlClock.setMinute(20);
        brlClock.setHour(24);

        System.out.println(brlClock.getTime());
        System.out.println(new USClock().convert(brlClock).getTime());
        System.out.println("-----------------------------------------");

        brlClock = new BRLClock();
        brlClock.setSecond(10);
        brlClock.setMinute(20);
        brlClock.setHour(12);

        System.out.println(brlClock.getTime());
        System.out.println(new USClock().convert(brlClock).getTime());
        System.out.println("-----------------------------------------");

        brlClock.setSecond(30);
        brlClock.setMinute(40);
        brlClock.setHour(3);

        System.out.println(brlClock.getTime());
        System.out.println(new USClock().convert(brlClock).getTime());
        System.out.println("-----------------------------------------");

        Clock usClock = new USClock();
        usClock.setSecond(10);
        usClock.setMinute(20);
        usClock.setHour(24);

        System.out.println(usClock.getTime());
        System.out.println(new BRLClock().convert(usClock).getTime());
        System.out.println("-----------------------------------------");

        usClock = new USClock();
        usClock.setSecond(10);
        usClock.setMinute(20);
        usClock.setHour(12);

        System.out.println(usClock.getTime());
        System.out.println(new BRLClock().convert(usClock).getTime());
        System.out.println("-----------------------------------------");

        usClock.setSecond(30);
        usClock.setMinute(40);
        usClock.setHour(3);

        System.out.println(usClock.getTime());
        System.out.println(new BRLClock().convert(usClock).getTime());
        System.out.println("-----------------------------------------");
    }
}
