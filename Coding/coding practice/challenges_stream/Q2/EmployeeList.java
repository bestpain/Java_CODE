package challenges_stream.Q2;

import java.util.List;

public class EmployeeList {
    public static List<Employee> employees = List.of(
            new Employee(
                    1,
                    "Alice",
                    "Engineering",
                    List.of(

                            new Project(
                                    "Payments",
                                    12,
                                    List.of(
                                            new Task("API", Status.COMPLETED, 30),
                                            new Task("Bug Fix", Status.COMPLETED, 20),
                                            new Task("Testing", Status.IN_PROGRESS, 10)
                                    )
                            ),

                            new Project(
                                    "Migration",
                                    8,
                                    List.of(
                                            new Task("DB", Status.COMPLETED, 40),
                                            new Task("Deploy", Status.CANCELLED, 5)
                                    )
                            )

                    )
            ),

            new Employee(
                    2,
                    "Bob",
                    "Engineering",
                    List.of(

                            new Project(
                                    "Payments",
                                    10,
                                    List.of(
                                            new Task("Frontend", Status.COMPLETED, 25),
                                            new Task("Backend", Status.COMPLETED, 35)
                                    )
                            ),

                            new Project(
                                    "Portal",
                                    6,
                                    List.of(
                                            new Task("UI", Status.COMPLETED, 15),
                                            new Task("UX", Status.IN_PROGRESS, 5)
                                    )
                            )

                    )
            ),

            new Employee(
                    3,
                    "Charlie",
                    "QA",
                    List.of(

                            new Project(
                                    "Payments",
                                    9,
                                    List.of(
                                            new Task("Regression", Status.COMPLETED, 22),
                                            new Task("Automation", Status.COMPLETED, 28)
                                    )
                            ),

                            new Project(
                                    "Portal",
                                    5,
                                    List.of(
                                            new Task("Smoke", Status.CANCELLED, 6),
                                            new Task("Sanity", Status.COMPLETED, 12)
                                    )
                            )

                    )
            ),

            new Employee(
                    4,
                    "David",
                    "QA",
                    List.of(

                            new Project(
                                    "Migration",
                                    7,
                                    List.of(
                                            new Task("Performance", Status.COMPLETED, 18),
                                            new Task("Security", Status.COMPLETED, 24)
                                    )
                            )

                    )
            ),

            new Employee(
                    5,
                    "Eva",
                    "HR",
                    List.of(

                            new Project(
                                    "Hiring",
                                    4,
                                    List.of(
                                            new Task("Screening", Status.COMPLETED, 14),
                                            new Task("Interview", Status.COMPLETED, 18)
                                    )
                            ),

                            new Project(
                                    "Portal",
                                    3,
                                    List.of(
                                            new Task("Policy", Status.IN_PROGRESS, 8)
                                    )
                            )

                    )
            ),

            new Employee(
                    6,
                    "Frank",
                    "HR",
                    List.of(

                            new Project(
                                    "Hiring",
                                    5,
                                    List.of(
                                            new Task("Offer", Status.COMPLETED, 16),
                                            new Task("Onboarding", Status.CANCELLED, 7)
                                    )
                            )

                    )
            ),

            // Employee with no projects
            new Employee(
                    7,
                    "Grace",
                    "Engineering",
                    List.of()
            )
    );
}
