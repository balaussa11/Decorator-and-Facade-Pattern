package courses;

public interface Course {
    void deliverContent();  // показывает материал
    boolean complete();     // выполняет задание, возвращает true/false
    String getName();       // имя курса
}

