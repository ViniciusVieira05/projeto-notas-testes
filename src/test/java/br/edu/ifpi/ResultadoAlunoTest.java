package br.edu.ifpi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultadoAlunoTest {
    @Test
    void deveAprovarNotaOito() {
        // Arrange: preparar o objeto e a entrada.
        ResultadoAluno aluno = new ResultadoAluno();
        double nota = 8.0;

        // Act: executar o comportamento que queremos verificar.
        String resultado = aluno.classificar(nota);

        // Assert: comparar o resultado esperado com o obtido.
        assertEquals("Aprovado", resultado);
    }

    @Test
    void deveReprovarNotaSeis() {
        ResultadoAluno aluno = new ResultadoAluno();
        String resultado = aluno.classificar(6.0);
        assertEquals("Reprovado", resultado);
    }

    @Test
    void deveAprovarNotaSete() {
        ResultadoAluno aluno = new ResultadoAluno();
        String resultado = aluno.classificar(7.0);
        assertEquals("Aprovado", resultado);
    }

    //CT01 - NOTAS IGUAI
    @Test
    void devecalcularMedia() {
        ResultadoAluno aluno = new ResultadoAluno();
        double media = aluno.calcularMedia(8.0, 8.0);
        assertEquals(8.0, aluno.calcularMedia(8.0, 8.0), 0.01);
    }

    @Test // CT02 - notas diferentes
    void deveCalcularMediaDeNotasDiferentes() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(7.0, aluno.calcularMedia(6.0, 8.0), 0.01);
    }

    @Test // CT03 - notas decimais
    void deveCalcularMediaDeNotasDecimais() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(7.75, aluno.calcularMedia(7.5, 8.0), 0.01);
    }

    @Test // CT04 - extremo inferior do domínio
    void deveCalcularMediaComNotasZero() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(0.0, aluno.calcularMedia(0.0, 0.0), 0.01);
    }

    @Test // CT05 - extremo superior do domínio
    void deveCalcularMediaComNotasDez() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(10.0, aluno.calcularMedia(10.0, 10.0), 0.01);
    }

    @Test // CT06 - extremos combinados
    void deveCalcularMediaComZeroEDez() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertEquals(5.0, aluno.calcularMedia(0.0, 10.0), 0.01);
    }

    @Test
    void deveClassificarInsuficiente() {
        assertEquals("Insuficiente", new ResultadoAluno().classificarDesempenho(3.0));
    }

    @Test
    void deveClassificarRegular() {
        assertEquals("Regular", new ResultadoAluno().classificarDesempenho(6.0));
    }

    @Test
    void deveClassificarBom() {
        assertEquals("Bom", new ResultadoAluno().classificarDesempenho(8.0));
    }

    @Test
    void deveClassificarExcelente() {
        assertEquals("Excelente", new ResultadoAluno().classificarDesempenho(9.5));
    }

    @Test // R1: V V V -> aprovado
    void r1_todasCondicoesAtendidas() {
        assertTrue(new ResultadoAluno().verificarAprovacao(8.0, 80.0, true));
    }

    @Test // R2: V V F
    void r2_semAtividades() {
        assertFalse(new ResultadoAluno().verificarAprovacao(8.0, 80.0, false));
    }

    @Test // R3: V F V
    void r3_frequenciaInsuficiente() {
        assertFalse(new ResultadoAluno().verificarAprovacao(8.0, 60.0, true));
    }

    @Test // R4: V F F
    void r4_frequenciaInsuficienteESemAtividades() {
        assertFalse(new ResultadoAluno().verificarAprovacao(8.0, 60.0, false));
    }

    @Test // R5: F V V
    void r5_mediaInsuficiente() {
        assertFalse(new ResultadoAluno().verificarAprovacao(5.0, 80.0, true));
    }

    @Test // R6: F V F
    void r6_mediaInsuficienteESemAtividades() {
        assertFalse(new ResultadoAluno().verificarAprovacao(5.0, 80.0, false));
    }

    @Test // R7: F F V
    void r7_mediaEFrequenciaInsuficientes() {
        assertFalse(new ResultadoAluno().verificarAprovacao(5.0, 60.0, true));
    }

    @Test // R8: F F F
    void r8_nenhumaCondicaoAtendida() {
        assertFalse(new ResultadoAluno().verificarAprovacao(5.0, 60.0, false));
    }

    // Extra: fronteiras exatas (7,0 e 75%) devem aprovar
    @Test
    void deveAprovarNoLimiteExatoDeMediaEFrequencia() {
        assertTrue(new ResultadoAluno().verificarAprovacao(7.0, 75.0, true));
    }

    @Test
    void deveReprovarLogoAbaixoDosLimites() {
        ResultadoAluno aluno = new ResultadoAluno();
        assertFalse(aluno.verificarAprovacao(6.9, 75.0, true));
        assertFalse(aluno.verificarAprovacao(7.0, 74.9, true));
    }
}
