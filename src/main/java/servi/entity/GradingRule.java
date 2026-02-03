package servi.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GradingRule {
    private int id;
    private String name;
    private double weight;

}
