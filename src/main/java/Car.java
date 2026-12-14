public class Car {
    private String code;
    private Route fixedRoute;
    private int maxCapicity;


    public Car(Route fixedRoute) {
        this.fixedRoute = fixedRoute;
    }

    public Car() {
    }

    public Car(String code, Route fixedRoute, int maxCapicity) {
        this.code = code;
        this.fixedRoute = fixedRoute;
        this.maxCapicity = maxCapicity;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getFixedRoute() {
        return fixedRoute;
    }

    public void setFixedRoute(Route fixedRoute) {
        this.fixedRoute = fixedRoute;
    }

    public int getMaxCapicity() {
        return maxCapicity;
    }

    public void setMaxCapicity(int maxCapicity) {
        this.maxCapicity = maxCapicity;
    }

}
