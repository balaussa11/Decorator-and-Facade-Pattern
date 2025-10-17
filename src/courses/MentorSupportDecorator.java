package courses;

// декоратор, добавляющий поддержку ментора
public class MentorSupportDecorator extends CourseDecorator {

    public MentorSupportDecorator(Course wrapped) {
        super(wrapped);
    }

    @Override
    public void deliverContent() {
        //  обычный контент
        super.deliverContent();
        // сообщение от ментора
        System.out.println("Mentor says: I'm here to help — ask questions via chat or schedule a call.");
    }

    // ментор помогает студенту
    public void provideMentorHelp() {
        System.out.println("Mentor is assisting the student with explanations.");
    }

    @Override
    public String getName() {
        // пометка, что есть поддержка ментора
        return wrapped.getName() + " + Mentor Support";
    }
}
