package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Class of Address
 * @author John Carlo Fabro
 */
@Setter
@Getter
@EqualsAndHashCode
@ToString
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NB, NL, NS, NT, NU, ON, PE, QC, SK, YT
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks if a postal code is valid or no
     * @param postalCode given postal code
     * @return if it's a postal code or not
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode != null && postalCode.length() == 6) {
            for (int i = 0; i < postalCode.length(); i++) {
                char c = postalCode.charAt(i);

                if (i % 2 == 0) {
                    if (!Character.isLetter(c)) {
                        return false;
                    }
                } else {
                    if (!Character.isDigit(c)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Sets postal code only if postal code is valid
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
