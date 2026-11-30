import java.util.List;
import java.util.Map;

public record ProcessingStatistics(
        int totalRecords,
        Map<Address, Long> duplicates,
        Map<String, CityStatistics> cities,
        long processingTime,
        List<String> notes) {}
