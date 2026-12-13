package Generic_Challenge;

public class Test {
    public static void main(String[] args) {
        var nationalUSParks = new Park[]{
                new Park("YellowStone", "34.34,84.56"),
                new Park("Grand Canyon", "88.34,45.56"),
                new Park("Yosemite", "43.34,56.56")
        };

        Layer<Park> parkLayer = new Layer<>(nationalUSParks);
        parkLayer.renderLayer();

        var majorUSRivers = new River[]{
                new River("Mississippi", "39.51, 90.71", "99.88, 66.77"),
                new River("Missouri", "39.51, 90.71", "99.88, 66.77"),
        };

        Layer<River> riverLayer = new Layer<>(majorUSRivers);
        riverLayer.addElements(new River("Colorado", "39.51, 90.71", "99.88, 66.77"),
                new River("Delaware", "39.51, 90.71", "99.88, 66.77"));

        riverLayer.renderLayer();
    }
}
