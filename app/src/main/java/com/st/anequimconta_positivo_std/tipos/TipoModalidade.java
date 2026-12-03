package com.st.anequimconta_positivo_std.tipos;

public enum TipoModalidade {
    pgTroco("pgTroco"),
    pgDinheiro("pgDinheiro"),
    pgCartao("pgCartao"),
    pgDebito("pgDebito"),
    pgCredito("pgCredito"),
    pgCreditoP("pgCreditoP"),
    pgCartaoLio("pgCartaoLio"),
    pgDesconto("pgDesconto"),
    pgGorjeta("pgGorjeta"),
    pgPIX("pgPIX"),
    pgQRCode("pgQRCode"),
    pgRefeicao("pgRefeicao");

    public String valor;

    TipoModalidade(String v) {
        valor = v;
    }
}
