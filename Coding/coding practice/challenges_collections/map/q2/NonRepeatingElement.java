package challenges_collections.map.q2;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class NonRepeatingElement {

    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "java",
                "spring",
                "java",
                "react",
                "spring",
                "docker"
        );

        System.out.println(getNonRepeatingElementUsingStreams(names));
    }

    public static String getNonRepeatingElement(List<String> skills) {
        if(skills == null || skills.isEmpty()) return "";

        Map<String, Integer> frequency = new LinkedHashMap<>();
        skills.forEach((String skill) -> {
            frequency.put(skill, frequency.getOrDefault(skill, 0) + 1);
        });

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        return "";
    }

    public static String getNonRepeatingElementUsingStreams(List<String> skills) {
        if (skills.isEmpty()) return "";
        if (skills.size() == 1) return skills.get(0);

        Map<String, Long> frequency = skills.stream()
                .collect(Collectors.groupingBy((skill) -> new String(skill),
                        ()-> new LinkedHashMap<>(), Collectors.counting()));
        String single = frequency.entrySet().stream().filter((skill)->skill.getValue() == 1)
                .map(skill-> skill.getKey()).findFirst().orElse("");

        return single;

    }
}
