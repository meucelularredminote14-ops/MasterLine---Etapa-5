package masterline;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Classe
 * utilitária com toda a lógica de cálculo elétrico. Não possui atributos —
 * apenas métodos estáticos.
 *
 * Regras de negócio implementadas: - Fórmula: I = (Potência Total / Tensão) *
 * 1,2 - Tensão aceita: 220V ou 380V - Resfriados em 220V: 4 disjuntores C10 por
 * ponto (2 equip + 2 IDR) - Resfriados em 380V: 2 disjuntores C10 por ponto (1
 * equip + 1 IDR) - IDR: sempre 1 por ponto independente da tensão
 *
 * @author MasterLine
 * @version 1.0
 */
public class Calculadora {

    // ════════════════════════════════════════════════════════
    // CÁLCULO GERAL
    // ════════════════════════════════════════════════════════
    /**
     * Calcula a potência total do painel somando todas as cargas.
     *
     * @param potResf Potência total dos resfriados em Watts
     * @param potCong Potência total dos congelados em Watts
     * @param potCasa Potência da casa de máquinas em Watts
     * @return potência total em Watts
     */
    public static double calcularPotenciaTotal(double potResf,
            double potCong,
            double potCasa) {
        return potResf + potCong + potCasa;
    }

    /**
     * Calcula a corrente elétrica com fator de segurança de 1,2. Fórmula: I =
     * (Potência Total / Tensão) * 1,2
     *
     * @param potenciaTotal Potência total em Watts
     * @param tensao Tensão em Volts (220 ou 380)
     * @return corrente em Ampères
     */
    public static double calcularCorrente(double potenciaTotal, int tensao) {
        if (tensao == 0) {
            throw new ArithmeticException("A tensão não pode ser zero.");
        }
        return (potenciaTotal / tensao) * 1.2;
    }

    /**
     * Recomenda o disjuntor geral com base na corrente calculada. Utiliza a
     * tabela de disjuntores disponíveis na empresa.
     *
     * @param corrente Corrente calculada em Ampères
     * @return String com o disjuntor recomendado
     */
    public static String recomendarDisjuntor(double corrente) {
        if (corrente <= 50) {
            return "Disjuntor Caixa Moldada 50 A";
        }
        if (corrente <= 80) {
            return "Disjuntor Caixa Moldada 80 A";
        }
        if (corrente <= 100) {
            return "Disjuntor Caixa Moldada 100 A";
        }
        if (corrente <= 125) {
            return "Disjuntor Caixa Moldada 125 A";
        }
        if (corrente <= 160) {
            return "Disjuntor Caixa Moldada 160 A";
        }
        if (corrente <= 250) {
            return "Disjuntor Caixa Moldada 250 A";
        }
        if (corrente <= 320) {
            return "Disjuntor Caixa Moldada 320 A";
        }
        if (corrente <= 400) {
            return "Disjuntor Caixa Moldada 400 A";
        }
        return "Corrente excede 400 A — consultar engenheiro";
    }

    /**
     * Recomenda o tipo de distribuição com base na corrente calculada.
     *
     * @param corrente Corrente calculada em Ampères
     * @return String com bloco de distribuição ou barramento de cobre
     * recomendado
     */
    public static String recomendarDistribuicao(double corrente) {
        if (corrente <= 125) {
            return "Bloco de Distribuicao 125 A";
        }
        if (corrente <= 160) {
            return "Barramento de Cobre 1/4 x 1/2\"";
        }
        if (corrente <= 250) {
            return "Barramento de Cobre 1/4 x 3/4\"";
        }
        if (corrente <= 320) {
            return "Barramento de Cobre 1/4 x 1\"";
        }
        if (corrente <= 400) {
            return "Barramento de Cobre 1/4 x 1 1/4\"";
        }
        return "Consultar engenheiro";
    }

    // ════════════════════════════════════════════════════════
    // RESFRIADOS — BALCÕES E EXPOSITORES
    // ════════════════════════════════════════════════════════
    /**
     * Calcula a quantidade de disjuntores C10 dos equipamentos resfriados. 220V
     * = 2 disjuntores C10 por ponto 380V = 1 disjuntor C10 por ponto
     *
     * @param qtdPontos Quantidade de pontos resfriados
     * @param tensao Tensão em Volts (220 ou 380)
     * @return quantidade de disjuntores C10 dos equipamentos
     */
    public static int calcularDisjEquipResf(int qtdPontos, int tensao) {
        return tensao == 220 ? qtdPontos * 2 : qtdPontos;
    }

    /**
     * Calcula a quantidade de IDRs 25A. Sempre 1 IDR por ponto, independente da
     * tensão.
     *
     * @param qtdPontos Quantidade de pontos resfriados
     * @return quantidade de IDRs 25A
     */
    public static int calcularIDR(int qtdPontos) {
        return qtdPontos;
    }

    /**
     * Calcula a quantidade de disjuntores C10 dos IDRs. 220V = 2 disjuntores
     * C10 por IDR 380V = 1 disjuntor C10 por IDR
     *
     * @param qtdPontos Quantidade de pontos resfriados
     * @param tensao Tensão em Volts (220 ou 380)
     * @return quantidade de disjuntores C10 dos IDRs
     */
    public static int calcularDisjIDR(int qtdPontos, int tensao) {
        return tensao == 220 ? qtdPontos * 2 : qtdPontos;
    }

    /**
     * Calcula o total de disjuntores C10 dos resfriados. Total = disjuntores do
     * equipamento + disjuntores do IDR 220V = 4 por ponto | 380V = 2 por ponto
     *
     * @param qtdPontos Quantidade de pontos resfriados
     * @param tensao Tensão em Volts (220 ou 380)
     * @return total de disjuntores C10
     */
    public static int calcularTotalC10(int qtdPontos, int tensao) {
        return calcularDisjEquipResf(qtdPontos, tensao)
                + calcularDisjIDR(qtdPontos, tensao);
    }

    // ════════════════════════════════════════════════════════
    // CONGELADOS — CÂMARAS FRIAS
    // ════════════════════════════════════════════════════════
    /**
     * Calcula a corrente média por câmara congelada. Fórmula: I = (Potência
     * Total Congelados / Qtd. Câmaras / Tensão) * 1,2
     *
     * @param potTotalCong Potência total dos congelados em Watts
     * @param qtdCamaras Quantidade de câmaras congeladas
     * @param tensao Tensão em Volts (220 ou 380)
     * @return corrente estimada por câmara em Ampères
     */
    public static double calcularCorrenteCamara(double potTotalCong,
            int qtdCamaras,
            int tensao) {
        if (qtdCamaras == 0 || tensao == 0) {
            throw new ArithmeticException(
                    "Quantidade de camaras e tensao nao podem ser zero.");
        }
        return (potTotalCong / qtdCamaras / tensao) * 1.2;
    }
}
