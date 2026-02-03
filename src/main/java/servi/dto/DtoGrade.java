package servi.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class DtoGrade {
    private int courseId;
    private Map<String,Double> grades;
}
