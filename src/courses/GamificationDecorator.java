package courses;

// декоратор, добавляющий систему Gamification
public class GamificationDecorator extends CourseDecorator {

    private int pointsOnCompletion = 100; // очки за прохождение

    public GamificationDecorator(Course wrapped) {
        super(wrapped);
    }

    @Override
    public void deliverContent() {
        //  показывает материал курса
        super.deliverContent();

    }

    // начисление очков
    public int awardPoints() {
        return pointsOnCompletion;
    }

    @Override
    public String getName() {
        // пометка, что курс с Gamification
        return wrapped.getName() + " + Gamification";
    }
}
