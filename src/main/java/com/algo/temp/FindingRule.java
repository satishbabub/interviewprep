package main.java.com.algo.temp; /*******************************************************************************
 * VERACODE.SOURCE.CONFIDENTIAL.agora-policyservice.b5f7196e3c8d51cae90d11c2f37240654e19bcc09da964086d43ce67f1f200de
 * Copyright Veracode Inc., 2017  
 *******************************************************************************/

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Instance of a finding rule
 *
 * @author dpower
 *
 */
public class FindingRule {

    private FindingRuleType type = null;

    private Set<ScanType> scanType = new HashSet<>();

    // to be consistent with VOSP, this validation is commented out, AB-885
    //@Pattern(regexp = "^[a-zA-Z0-9_.-]+$")
    private String value = null;

    private Integer id = null;

    /**
     * Default zero arg constructor
     */
    public FindingRule() {}

    /**
     * Constructor
     *
     * @param type The rule type
     * @param scanType The scan type
     * @param value The value
     */
    public FindingRule(FindingRuleType type, Set<ScanType> scanType, String value) {
        this.setType(type);
        this.setScanType(scanType);
        this.setValue(value);
    }

    public Integer getId() {
        return id;
    }

    /**
     * Sets the id
     *
     * @param id The id
     */
    public void setId(Integer id) {
        this.id = id;
    }



    public FindingRuleType getType() {
        return type;
    }

    /**
     * Sets the finding rule type
     *
     * @param type The rule type
     */
    public void setType(FindingRuleType type) {
        this.type = type;
    }

    public Set<ScanType> getScanType() {
        return scanType;
    }

    /**
     * The type of scan to enforce the rule on
     *
     * @param scanType The scan type
     */
    public void setScanType(Set<ScanType> scanType) {
        this.scanType = scanType;
    }


    public void addScanType(ScanType scanType) {
        this.scanType.add(scanType);
    }
    public String getValue() {
        return value;
    }

    /**
     * Sets the value to enforce the rule against
     *
     * @param value The value
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * @see Object#equals(Object)
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FindingRule findingRule = (FindingRule) o;
        return Objects.equals(this.type, findingRule.type)
                && Objects.equals(this.scanType, findingRule.scanType) && Objects.equals(this.value, findingRule.value);
    }

    /**
     * @see Object#hashCode()
     */
    @Override
    public int hashCode() {
        return Objects.hash(type, scanType, value);
    }
}

