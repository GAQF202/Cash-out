package com.pronet.backend_cashout.request;

import java.math.BigDecimal;

public class PagoRequest {

    private String strIdentificador01;
    private String strIdentificador02;
    private String strIdentificador03;
    private BigDecimal dblCashAmount;
    private String strCurrency;
    private String strPin;
    private String strAutorizationCode;

    public PagoRequest() {
    }

    public String getStrIdentificador01() {
        return strIdentificador01;
    }

    public void setStrIdentificador01(String strIdentificador01) {
        this.strIdentificador01 = strIdentificador01;
    }

    public String getStrIdentificador02() {
        return strIdentificador02;
    }

    public void setStrIdentificador02(String strIdentificador02) {
        this.strIdentificador02 = strIdentificador02;
    }

    public String getStrIdentificador03() {
        return strIdentificador03;
    }

    public void setStrIdentificador03(String strIdentificador03) {
        this.strIdentificador03 = strIdentificador03;
    }

    public BigDecimal getDblCashAmount() {
        return dblCashAmount;
    }

    public void setDblCashAmount(BigDecimal dblCashAmount) {
        this.dblCashAmount = dblCashAmount;
    }

    public String getStrCurrency() {
        return strCurrency;
    }

    public void setStrCurrency(String strCurrency) {
        this.strCurrency = strCurrency;
    }

    public String getStrPin() {
        return strPin;
    }

    public void setStrPin(String strPin) {
        this.strPin = strPin;
    }

    public String getStrAutorizationCode() {
        return strAutorizationCode;
    }

    public void setStrAutorizationCode(String strAutorizationCode) {
        this.strAutorizationCode = strAutorizationCode;
    }
}