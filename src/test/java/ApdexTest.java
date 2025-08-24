import org.example.Apdex;
import org.junit.jupiter.api.*;

// Nome: Augusto Lopes Lyra
// RM: 558209

public class ApdexTest {

    private Apdex apdex;
    private final double TOTAL_AMOSTRAS = 558209; // Meu RM

    @BeforeEach
    public void setup() {
        apdex = new Apdex();
    }

    @Test
    public void calcApdexExcelente() {
        double score = apdex.calcularApdex(524716.46, 0, TOTAL_AMOSTRAS);
        Assertions.assertEquals(0.94, score, 0.001);
    }

    @Test
    public void calcApdexBom() {
        double score = apdex.calcularApdex(474477.65, 0, TOTAL_AMOSTRAS);
        Assertions.assertEquals(0.85, score, 0.001);
    }

    @Test
    public void calcApdexRazoavel() {
        double score = apdex.calcularApdex(390746.3, 0, TOTAL_AMOSTRAS);
        Assertions.assertEquals(0.70, score, 0.001);
    }

    @Test
    public void calcApdexRuim() {
        double score = apdex.calcularApdex(278519.41, 0, TOTAL_AMOSTRAS);
        Assertions.assertEquals(0.50, score, 0.001);
    }

    @Test
    public void calcApdexInaceitavel() {
        double score = apdex.calcularApdex(273522.41, 0, TOTAL_AMOSTRAS);
        Assertions.assertEquals(0.49, score, 0.001);
    }
}
