import config.Appconfig;
import model.Student;
import service.StudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.StudentService;

public class Main {
    public static void main(String[] args){
        ApplicationContext context = new AnnotationConfigApplicationContext(Appconfig.class);
        StudentService s =context.getBean(StudentService.class);
        s.displayStudent();
    }
}
