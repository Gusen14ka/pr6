package MyLogger;

/**
 * Класс SimpleLogger служит для простого логирования сообщений в консоль.
 * Реализован как синглтон — один экземпляр на всё приложение.
 * Поддерживает информационные и предупреждающие сообщения.
 * 
 * @author Глеб
 * @version 1.0
 */
public class MyLogger {
    
    // Единственный экземпляр логгера
    private static final MyLogger instance = new MyLogger();

    // Приватный конструктор, чтобы запретить создание новых экземпляров
    private MyLogger() {}

    /**
     * Функция инициализации логгера
     * @return экземпляр MyLogger
     */
    public static MyLogger getInstance(){
        return instance;
    }

    /**
     * Выводит информационное сообщение в консоль
     * @param message сообщение для логирования
     */
    public void info(String message){
        System.out.println("[INFO] " + message);
    }

    /**
     * Выводит предупреждающее сообщение в консоль
     * @param message сообщение для логирования
     */
    public void warn(String message){
        System.out.println("[WARN] " + message);
    }
}
