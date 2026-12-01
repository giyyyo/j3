import java.util.Map;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public String askForPath() {
        System.out.println("\n Введите полный путь к CSV/XML-файлу или 0 для выхода: ");
        return scanner.nextLine().trim();
    }

    public void showStatistics(ProcessingStatistics statistics){
        System.out.println("\n --- Результат обработки ---");
        System.out.println("Всего записей: " + statistics.totalRecords());

        if(statistics.duplicates().isEmpty()) {
            System.out.println("Дубликаты не найдены");
        } else {
            System.out.println("\n Дублирующиеся записи: ");
            for (Map.Entry<Address, Long> entry : statistics.duplicates().entrySet()) {
                Address address = entry.getKey();
                System.out.printf("- %s, этажей: %d — повторений: %d%n",
                        address.getFullAddress(), address.floor(), entry.getValue());
            }
        }

        System.out.println("\n Количество зданий по городам: ");
        if(statistics.cities().isEmpty())
            System.out.println("Записей для статистики нет.");
        for(Map.Entry<String, CityStatistics> entry : statistics.cities().entrySet()){
            System.out.println("Город: " + entry.getKey());
            for (int floor = 1; floor <=5 ; floor++){
                System.out.printf("  %d этаж(ей): %d%n", floor,
                        entry.getValue().getFloorCounts().get(floor));
            }
        }
        if (!statistics.notes().isEmpty()){
            System.out.println("\n Примечания");
            statistics.notes().forEach( note -> System.out.println("- " + note));
        }
        System.out.println("\nВремя обработки: " + statistics.processingTime() + " мс\n\n");
    }
}
