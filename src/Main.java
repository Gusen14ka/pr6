
import MyLogger.MyLogger;

public class Main {
    public static void main(String[] args){
        MyLogger logger = MyLogger.getInstance();
        logger.info("Программа запущена");
        logger.warn("Это предупреждение");
        logger.info("Программа завершена");
    }
}