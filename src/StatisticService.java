import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StatisticService {
    public ProcessingStatistics calculate(List<Address> addresses, long processingTime){
        Map<Address, Long> occurrences = new LinkedHashMap<>();
        for (Address address : addresses) {
            Long count = occurrences.get(address);
            if (count != null) {
                occurrences.put(address, count + 1);
            } else {
                occurrences.put(address, 1L);
            }
        }
        Map<Address, Long> duplicates = new LinkedHashMap<>();
        for (Map.Entry<Address, Long> entry : occurrences.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.put(entry.getKey(), entry.getValue());
            }
        }

        Map<String, CityStatistics> cities = new LinkedHashMap<>();
        for(Address address : addresses) {
            CityStatistics city = cities.get(address.city());
            if (city == null) {
                city = new CityStatistics();
                cities.put(address.city(), city);
            }
            city.addBuilding(address.floor());
        }
        return new ProcessingStatistics(addresses.size(), duplicates, cities, processingTime);
    }
}
