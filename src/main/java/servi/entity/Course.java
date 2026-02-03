package servi.entity;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    private int courseId;
    private String name;
    private List<GradingRule> gradingRules;
}
