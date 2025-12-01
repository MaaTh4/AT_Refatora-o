import org.example.ex1.ClassificacaoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClassificacaoServiceTest {

    private final ClassificacaoService service = new ClassificacaoService();

    @Test
    void deveRetornarMedioQuandoValorForIgualA10() {
        String resultado = service.classificarValor(10);
        assertEquals("MÉDIO", resultado);
    }

    @Test
    void deveRetornarAltoQuandoValorForMaiorQue10() {
        String resultado = service.classificarValor(11);
        assertEquals("ALTO", resultado);
    }

    @Test
    void deveRetornarBaixoQuandoValorForMenorQue10() {
        String resultado = service.classificarValor(5);
        assertEquals("BAIXO", resultado);
    }
}
