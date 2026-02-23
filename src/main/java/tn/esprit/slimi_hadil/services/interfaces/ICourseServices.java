package tn.esprit.slimi_hadil.services.interfaces;
import java.util.List;
import tn.esprit.slimi_hadil.entities.Course;


public interface ICourseServices {

    List<Course> retrieveAllCourses();

    Course addCourse(Course course);

    Course updateCourse(Course course);

    Course retrieveCourse(Long numCourse);

    void deleteCourse(Long numCourse);
}
