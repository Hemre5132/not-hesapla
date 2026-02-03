package servi.service;

import org.springframework.stereotype.Service;
import servi.entity.Course;
import servi.entity.GradingRule;

import java.util.List;

@Service
public class CourseService {

    GradingRule gr1 = new GradingRule(1, "vize1", 0.3);
    GradingRule gr2 = new GradingRule(2, "vize1", 0.4);
    GradingRule gr3 = new GradingRule(3, "final", 0.4);
    GradingRule gr4 = new GradingRule(4, "vize2", 0.3);
    GradingRule gr5 = new GradingRule(5, "vize2", 0.2);
    GradingRule gr6 = new GradingRule(6, "lab", 0.3);


    Course mat1 = new Course(1, "mat1", List.of(gr2, gr5, gr3));
    Course fiz1 = new Course(2,"fiz1", List.of(gr1,gr4,gr3));
    Course bbg = new Course(3, "BBG", List.of(gr1,gr6,gr3));

    List<Course> courseList = List.of(mat1, fiz1, bbg);

    public Course findCourseById(int id) {
        for(Course e : courseList) {
            if(e.getCourseId() == id)
                return e;
        }
        return null;
    }

    // TO-DO: Tüm kursları listele
    public List<Course> listAllCourses() {
        return courseList;
    }

    public List<GradingRule> listRulesByCourseId(int id) {
        Course theCourse = findCourseById(id);
        if(theCourse != null) {
            return theCourse.getGradingRules();
        }
        return null;
    }

}
