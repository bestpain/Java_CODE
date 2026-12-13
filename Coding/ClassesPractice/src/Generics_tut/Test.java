package Generics_tut;

record BaseballPlayer(String name, String position) implements Player{}
record CricketPlayer(String name, String role) implements Player{}

public class Test {
    public static void main(String[] args){
        BaseballTeam phillies = new BaseballTeam("Philadelphia Phillies");
        BaseballTeam astros = new BaseballTeam("Houston Astros");
        scoreResult(phillies , 3 , astros , 5);

        var harper = new BaseballPlayer("B Harper", "Right Fielder");
        var marsh = new BaseballPlayer("B Marsh", "Right Fielder");
        phillies.addTeamMember(harper);
        phillies.addTeamMember(marsh);
        phillies.listTeamMembers();

        System.out.println("--".repeat(20));

        SportsTeam india = new SportsTeam("Indian Cricket Team");
        SportsTeam england = new SportsTeam("England Cricket Team");
        Player virat = new CricketPlayer("Virat Kohli","Captain Bastman");
        Player bumrah = new CricketPlayer("Bumrah","Fast Bolwer");
        india.addTeamMember(virat);
        india.addTeamMember(bumrah);
        india.addTeamMember(harper);
        india.listTeamMembers();
        scoreResult(india,680,england,320);

        System.out.println("Genric usage"+"--".repeat(20));

        Affiliation India = new Affiliation("India","International","+91");
        Team<CricketPlayer,Affiliation> indiaA = new Team<>("Indian Cricket Team",India);
        Team<CricketPlayer, String> englandA = new Team<>("England Cricket Team","National");
        var viratK = new CricketPlayer("Virat Kohli","Captain Bastman");
        var jBumrah = new CricketPlayer("Bumrah","Fast Bolwer");
        var root = new CricketPlayer("J Root","Bastman");
        indiaA.addTeamMember(viratK);
        indiaA.addTeamMember(jBumrah);
        englandA.addTeamMember(root);
//        indiaA.addTeamMember(harper); // error bcz of wrong genric type
        englandA.listTeamMembers();
        indiaA.listTeamMembers();
        scoreResult(indiaA,680,englandA,320);

//        System.out.println("Genric String type"+"--".repeat(20));
//        var usa = new Team<String>("United nation");
//        var canada = new Team<String>("Canada");
//        usa.addTeamMember("baba");
//        usa.listTeamMembers();
//        scoreResult(usa,100,canada, 200);


    }

    public static void scoreResult(BaseballTeam team1 , int teamScore1 , BaseballTeam team2 , int teamScore2){
        String message = team1.setScore(teamScore1, teamScore2);
        team2.setScore(teamScore2, teamScore1);
        System.out.printf("%s %s %s %n", team1 , message , team2);
    }

    public static void scoreResult(SportsTeam team1 , int teamScore1 , SportsTeam team2 , int teamScore2){
        String message = team1.setScore(teamScore1, teamScore2);
        team2.setScore(teamScore2, teamScore1);
        System.out.printf("%s %s %s %n", team1 , message , team2);
    }

    public static void scoreResult(Team team1 , int teamScore1 , Team team2 , int teamScore2){
        String message = team1.setScore(teamScore1, teamScore2);
        team2.setScore(teamScore2, teamScore1);
        System.out.printf("%s %s %s %n", team1 , message , team2);
    }
}
