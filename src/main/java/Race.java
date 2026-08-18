public class Race {
    String leader = "";
    int leaderDistance = 0;

    public void checkLeader(Car car) {
        int distance = car.speed * 24;
        if (distance > leaderDistance) {
            leader = car.brand;
            leaderDistance = distance;
        }
    }
}
