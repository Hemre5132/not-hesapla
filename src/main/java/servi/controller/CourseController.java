package servi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import servi.dto.DtoGrade;
import servi.entity.Course;
import servi.entity.GradingRule;
import servi.service.CalculationService;
import servi.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/not-hesapla/api")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CalculationService calculationService;

    @GetMapping("/health")
    public String health() {
        return "Backend is running!";
    }

    @GetMapping("/courses")
    public List<Course> listAllCourses() {
        return courseService.listAllCourses();
    }

    @GetMapping("courses/{id}/rules")
    public List<GradingRule> listRulesByCourseId(@PathVariable(name = "id") int id){
        return courseService.listRulesByCourseId(id);
    }

    @GetMapping("/calculate")
    public double calculate(@RequestBody DtoGrade dtoGrade) {
        List<GradingRule> rules = courseService.listRulesByCourseId(dtoGrade.getCourseId());
        return calculationService.calculate(rules, dtoGrade.getGrades());
    }
}
