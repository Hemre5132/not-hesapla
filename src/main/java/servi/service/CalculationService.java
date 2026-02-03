package servi.service;

import org.springframework.stereotype.Service;
import servi.dto.DtoGrade;
import servi.entity.GradingRule;
import servi.exception.InvalidGradeException;

import java.util.List;
import java.util.Map;

@Service
public class CalculationService {

    public double calculate(List<GradingRule> rules, Map<String, Double> grades) {
        double total = 0;
        for(GradingRule g : rules) {

            if(!grades.containsKey(g.getName())) {
                throw new InvalidGradeException(g.getName() + " notu girilmedi!");
            }

            Double grade = grades.get(g.getName());
            if(grade < 0 || grade > 100) {
                throw new InvalidGradeException(g.getName() + " 0-100 arasında olmalı");
            }
            if(grade != null) {
                total += grade * g.getWeight();
            }
        }
        return total;
    }

}
