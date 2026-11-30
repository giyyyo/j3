import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface AddressFileParser {
    List<Address> parse(Path file) throws IOException;
}
