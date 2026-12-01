import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StatisticService {
    public ProcessingStatistics calculate(List<Address> addresses, long processingTime){
        Map<Address, Long> occurrences = addresses.stream().collect(Collectors
                .groupingBy(address -> address, LinkedHashMap::new, Collectors.counting()));
        Map<Address, Long> duplicates = new LinkedHashMap<>();
        occurrences.forEach((address, count) -> {
            if(count > 1)
                duplicates.put(address, count);
        });

        Map<String, CityStatistics> cities = new LinkedHashMap<>();
        for(Address address : addresses) {
            CityStatistics city = cities.computeIfAbsent(address.city(), ignored -> new CityStatistics());
            city.addBuilding(address.floor());
        }
        return new ProcessingStatistics(addresses.size(), duplicates, cities, processingTime);
    }
}
