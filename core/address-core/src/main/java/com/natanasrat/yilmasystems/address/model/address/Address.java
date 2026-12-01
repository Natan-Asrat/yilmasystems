package com.natanasrat.yilmasystems.address.model.address;

import com.natanasrat.yilmasystems.referencedata.geography.city.CityCode;
import com.natanasrat.yilmasystems.referencedata.geography.country.CountryCode;
import com.natanasrat.yilmasystems.referencedata.geography.county.CountyCode;
import com.natanasrat.yilmasystems.referencedata.geography.region.RegionCode;

import java.time.ZoneId;
import java.util.Objects;
import java.util.Optional;

/**
 * Normalized central postal address entity.
 * References CountryCode, optional RegionCode, optional CountyCode, and optional CityCode
 * without duplicating city or county names.
 */
public final class Address {

    private final AddressId id;
    private final AddressVersion version;
    private final String name1;
    private final String name2;
    private final String street;
    private final String houseNumber;
    private final String postalCode;
    private final String poBox;
    private final String poBoxPostalCode;
    private final CityCode cityCode;
    private final CountyCode countyCode;
    private final RegionCode regionCode;
    private final CountryCode countryCode;
    private final ZoneId timeZone;

    public Address(
            AddressId id,
            AddressVersion version,
            String name1,
            String name2,
            String street,
            String houseNumber,
            String postalCode,
            String poBox,
            String poBoxPostalCode,
            CityCode cityCode,
            CountyCode countyCode,
            RegionCode regionCode,
            CountryCode countryCode,
            ZoneId timeZone
    ) {
        this.id = Objects.requireNonNull(id, "id cannot be null");
        this.version = Objects.requireNonNull(version, "version cannot be null");
        this.countryCode = Objects.requireNonNull(countryCode, "countryCode cannot be null");

        if (regionCode != null && !regionCode.countryCode().equals(countryCode)) {
            throw new IllegalArgumentException(
                    "Region country " + regionCode.countryCode() + " does not match address country " + countryCode
            );
        }
        if (countyCode != null) {
            if (!countyCode.regionCode().countryCode().equals(countryCode)) {
                throw new IllegalArgumentException(
                        "County country " + countyCode.regionCode().countryCode() + " does not match address country " + countryCode
                );
            }
            if (regionCode != null && !countyCode.regionCode().equals(regionCode)) {
                throw new IllegalArgumentException(
                        "County region " + countyCode.regionCode() + " does not match address region " + regionCode
                );
            }
        }
        if (cityCode != null) {
            if (!cityCode.regionCode().countryCode().equals(countryCode)) {
                throw new IllegalArgumentException(
                        "City country " + cityCode.regionCode().countryCode() + " does not match address country " + countryCode
                );
            }
            if (regionCode != null && !cityCode.regionCode().equals(regionCode)) {
                throw new IllegalArgumentException(
                        "City region " + cityCode.regionCode() + " does not match address region " + regionCode
                );
            }
        }

        this.name1 = name1;
        this.name2 = name2;
        this.street = street;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.poBox = poBox;
        this.poBoxPostalCode = poBoxPostalCode;
        this.cityCode = cityCode;
        this.countyCode = countyCode;
        this.regionCode = regionCode;
        this.timeZone = timeZone;
    }

    public AddressId getId() { return id; }
    public AddressVersion getVersion() { return version; }
    public Optional<String> getName1() { return Optional.ofNullable(name1); }
    public Optional<String> getName2() { return Optional.ofNullable(name2); }
    public Optional<String> getStreet() { return Optional.ofNullable(street); }
    public Optional<String> getHouseNumber() { return Optional.ofNullable(houseNumber); }
    public Optional<String> getPostalCode() { return Optional.ofNullable(postalCode); }
    public Optional<String> getPoBox() { return Optional.ofNullable(poBox); }
    public Optional<String> getPoBoxPostalCode() { return Optional.ofNullable(poBoxPostalCode); }
    public Optional<CityCode> getCityCode() { return Optional.ofNullable(cityCode); }
    public Optional<CountyCode> getCountyCode() { return Optional.ofNullable(countyCode); }
    public Optional<RegionCode> getRegionCode() { return Optional.ofNullable(regionCode); }
    public CountryCode getCountryCode() { return countryCode; }
    public Optional<ZoneId> getTimeZone() { return Optional.ofNullable(timeZone); }

    @Override
    public String toString() {
        return "Address[id=" + id.value()
                + ", version=" + version.value()
                + ", street=" + street
                + ", cityCode=" + cityCode
                + ", countyCode=" + countyCode
                + ", regionCode=" + regionCode
                + ", countryCode=" + countryCode.value()
                + "]";
    }
}
