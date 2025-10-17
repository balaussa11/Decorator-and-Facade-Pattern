package courses;

// декоратор, который добавляет сертификат после завершения курса
public class CertificateDecorator extends CourseDecorator {

    public CertificateDecorator(Course wrapped) {
        super(wrapped);
    }

    @Override
    public void deliverContent() {
        // показывает материал курса
        super.deliverContent();
    }

    // метод для выдачи сертификата
    public void grantCertificate(String studentName) {
        System.out.printf("Course completed! Certificate granted to %s for %s.%n", studentName, getName());
    }

    @Override
    public String getName() {
        //  пометка, что курс с сертификатом
        return wrapped.getName() + " + Certificate";
    }
}
