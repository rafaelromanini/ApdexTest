import org.example.Apdex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ApdexTeste {
    //Rafael Romanini de Oliveira
    //RM: 554637

    private Apdex Apdex;
    private float amostras;

    @BeforeEach
    void setUp() {
        // Arrange
        Apdex = new Apdex();
        amostras = 554637;
    }

    @Test
    void validarApdexInaceitavel() {
        // Arrange
        float satisfatorio = 0.10f * 554637;
        float toleravel = 0.20f * 554637;
        // Act
        float score = Apdex.calcularApdex(satisfatorio, toleravel, amostras);
        // Assert
        Assertions.assertEquals(0.20, score, 0.0001);
    }

    @Test
    void validarApdexRazoavel() {
        // Arrange
        float satisfatorio = 0.50f * 554637;
        float toleravel = 0.50f * 554637;
        // Act
        float score = Apdex.calcularApdex(satisfatorio, toleravel, amostras);
        // Assert
        Assertions.assertEquals(0.75, score, 0.0001);
    }

    @Test
    void validarApdexExcelente(){
        // Act
        float score = Apdex.calcularApdex(554637, 0, amostras);
        // Assert
        Assertions.assertEquals(1.0, score, 0.0001);
    }

    @Test
    void validarApdexRuim() {
        // Arrange
        float satisfatorio = 0.40f * 554637;
        float toleravel = 0.30f * 554637;
        // Act
        float score = Apdex.calcularApdex(satisfatorio, toleravel, amostras);
        // Assert
        Assertions.assertEquals(0.55, score, 0.0001);
    }

    @Test
    void validarApdexBom() {
        // Arrange
        float satisfatorio = 0.90f * 554637;
        float toleravel = 0;
        // Act
        float score = Apdex.calcularApdex(satisfatorio, toleravel, amostras);
        // Assert
        Assertions.assertEquals(0.90, score, 0.0001);
    }

}