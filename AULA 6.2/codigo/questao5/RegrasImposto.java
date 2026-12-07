import java.math.BigDecimal;

// alíquotas simplificadas para o exercício (não é a tabela oficial completa)
public record RegrasImposto(
        BigDecimal aliquotaInss,       // ex.: 0.11
        BigDecimal tetoInss,           // desconto máximo do INSS
        BigDecimal faixaIsencaoIrrf,   // até esse valor não paga IR
        BigDecimal aliquotaIrrf,       // ex.: 0.15 sobre o que passar da faixa
        BigDecimal adicionalHoraExtra) // ex.: 0.50 = hora extra vale 50% a mais
{
}
