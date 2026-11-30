import java.io.IOException;

public class Application {
    private final ConsoleView view;
    private final AddressBookService addressBookService;

    public Application(ConsoleView view, AddressBookService addressBookService){
        this.view = view;
        this.addressBookService = addressBookService;
    }

    public void run() {
        view.showWelcome();
        while(true){
            String input = view.askForPath();
            if (input.equals("0")){
                System.out.println("Работа программы завершена.");
                return;
            }
            if(input.isBlank()){
                System.out.println("Ошибка: Путь не должен быть пустым.");
//                view.showError("Путь не должен быть пустым.");
                continue;
            }

            try {
                ProcessingStatistics statistics = addressBookService.processFile(input);
                view.showStatistics(statistics);
            } catch (IOException | IllegalArgumentException e){
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e){
                System.out.println("Не удалось обработать файл. " + e.getMessage());
            }
        }
    }
}
