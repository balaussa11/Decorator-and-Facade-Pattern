package courses;

// абстрактный декоратор, оборачивает обычный курс
public abstract class CourseDecorator implements Course {
    protected final Course wrapped; // основной курс, который мы дополняем

    // через конструктор передаём курс, который будет обёрнут
    protected CourseDecorator(Course wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void deliverContent() {
        // вызывание метода у базового курса
        wrapped.deliverContent();
    }

    @Override
    public String getName() {
        // возвращение имени базового курса
        return wrapped.getName();
    }

    // завершение курса
    @Override
    public boolean complete() {
        return wrapped.complete();
    }
}
