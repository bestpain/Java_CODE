package com.example.hello.helloworld.Rest;

import com.example.hello.helloworld.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private Coach myCoach;
    private Coach yourCoach;

//   @Autowired
//   public DemoController(@Qualifier("baseballCoach") Coach theCoach,@Qualifier("baseballCoach") Coach theSecondCoach){
//       myCoach = theCoach;
//       yourCoach = theSecondCoach;
//       System.out.println("Demo Controller Constructor");
//   }

//    @Autowired
//    public DemoController(Coach theCoach){
//        myCoach = theCoach;
//    }

//   @GetMapping("/dailyworkout")
//    public String getDailyWorkout(){
//       return myCoach == yourCoach ? "equal": "not equal";
//   }

    @Autowired
    public DemoController(@Qualifier("getSwimming") Coach theCoach) {
        myCoach = theCoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return myCoach.getDailyWorkout();
    }
}
