package crop_management_system.sys;

enum Season {
    WINTER("Winter", Month.OCTOBER.getMonthNum(), Month.FEBRUARY.getMonthNum()),
    SUMMER("Summer", Month.MAY.getMonthNum(), Month.JUNE.getMonthNum()),
    MONSOON("Monsoon", Month.JULY.getMonthNum(), Month.SEPTEMBER.getMonthNum()),
    SPRING("Spring", Month.MARCH.getMonthNum(), Month.APRIL.getMonthNum()),
    UNKNOWN("Unknown", Month.UNKNOWN_MONTH.getMonthNum(), Month.UNKNOWN_MONTH.getMonthNum());

    private String seasonName;
    private int startingMonth;
    private int endingMonth;

    Season(String seasonName, int startingMonth, int endingMonth){
        this.seasonName = seasonName;
        this.startingMonth = startingMonth;
        this.endingMonth = endingMonth;
    }

    public String getSeasonName(){
        return this.seasonName;
    }
    public int getStartingMonth(){
        return this.startingMonth;
    }
    public int getEndingMonth(){
        return this.endingMonth;
    }
}