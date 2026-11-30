package com.natanasrat.yilmasystems.referencedata.geography;

import java.util.Objects;

/**
 * Pure ISO 3166-1 country identity (zero cross-package dependencies).
 * All country defaults live in com.myerp.refdata.defaults.
 */
public final class Country {

    private final CountryCode code;
    private final String alpha3Code;
    private final String numericCode;

    public Country(CountryCode code, String alpha3Code, String numericCode) {
        this.code = Objects.requireNonNull(code, "code cannot be null");
        this.alpha3Code = Objects.requireNonNull(alpha3Code, "alpha3Code cannot be null").trim().toUpperCase();
        this.numericCode = Objects.requireNonNull(numericCode, "numericCode cannot be null").trim();
        if (this.alpha3Code.length() != 3) {
            throw new IllegalArgumentException("ISO 3166-1 alpha-3 code must be 3 chars: " + alpha3Code);
        }
        if (this.numericCode.length() != 3) {
            throw new IllegalArgumentException("ISO 3166-1 numeric code must be 3 digits: " + numericCode);
        }
    }

    public CountryCode getCode() { return code; }
    public String getAlpha3Code() { return alpha3Code; }
    public String getNumericCode() { return numericCode; }

    @Override
    public String toString() {
        return "Country[code=" + code.value() + ", alpha3=" + alpha3Code + ", numeric=" + numericCode + "]";
    }
}
