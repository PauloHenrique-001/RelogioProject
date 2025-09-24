public non-sealed class BRLClock extends Clock{

    public void setHour(int hour) {
        if(hour == 24){
            this.hour = 0;
            return;
        }
        this.hour = hour;
    }

    @Override
    public Clock convert(Clock clock) {
        this.second = clock.getSecond();
        this.minute = clock.getMinute();
        switch (clock){
            case USClock usClock -> {
                int hour = usClock.getHour();
                if(usClock.getPeriodIndicator().equals("PM") && hour != 12){
                    hour += 12;
                } else if (usClock.getPeriodIndicator().equals("AM") && hour == 12) {
                    hour = 0;
                }
                this.hour = hour;
            }

            case BRLClock brlClock -> {
                int hour = brlClock.getHour();
                if(hour == 24)
                    hour = 0;

                this.hour = hour;
            }
        }
        return this;
    }
}
