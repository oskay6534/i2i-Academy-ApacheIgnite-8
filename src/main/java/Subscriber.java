import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subscriber {

    @JsonProperty("customerId")
    private int customerId; // Primary Key (Benzersiz Müşteri Numarası)

    @JsonProperty("dataUsage")
    private int dataUsage; // Veri kullanımı (MB veya GB cinsinden)

    @JsonProperty("smsUsage")
    private int smsUsage; // Atılan SMS sayısı

    @JsonProperty("callUsage")
    private int callUsage; // Konuşulan dakika süresi
}