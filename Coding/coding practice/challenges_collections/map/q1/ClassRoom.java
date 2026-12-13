package challenges_collections.map.q1;

import java.util.Map;
import java.util.Objects;

public class ClassRoom {
    private String name;

    public ClassRoom(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ClassRoom classRoom) || (classRoom.name == null || name == null)) return false;
        return name.equalsIgnoreCase(classRoom.name);
    }

    @Override
    public String toString() {
        return "ClassRoom{" +
                "name='" + name + '\'' +
                '}';
    }

    public static void printAll(Map<ClassRoom, Map<Student, Integer>> classroomList) {
        classroomList.forEach((key, val) -> System.out.println(key + " " + val));
    }
}
