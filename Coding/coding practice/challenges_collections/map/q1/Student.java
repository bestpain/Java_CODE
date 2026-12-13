package challenges_collections.map.q1;

import java.util.Objects;

public class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

//    @Override
//    public boolean equals(Object o) {
//        if (!(o instanceof Student student)) return false;
//        return id == student.id && Objects.equals(name, student.name);
//    }

    @Override
    public int hashCode(){
        return Objects.hash(id, name.toLowerCase());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;
        if (name == null && student.name == null) return id == student.id;
        if (name == null || student.name == null) return false;
        return id == student.id && name.equalsIgnoreCase(student.name);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
