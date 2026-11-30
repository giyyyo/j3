public class Main {
    public static void main(String[] args){
        ConsoleView  view = new ConsoleView();
        AddressBookService addressBookService = new AddressBookService(
                new ParserFactory(),
                new StatisticService()
        );
        Application application = new Application(view, addressBookService);
        application.run();
    }
}
