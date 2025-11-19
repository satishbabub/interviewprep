package main.java.com.algo.temp;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestFilterFindingRule {
    public static void main(String[] args) {
        Set<FindingRule> rules = new HashSet<>();
        rules.add(new FindingRule(FindingRuleType.CVE, Stream.of( ScanType.MANUAL).collect(Collectors.toSet()), "10"));
        rules.add(new FindingRule( FindingRuleType.CVE, Stream.of(  ScanType.MANUAL).collect(Collectors.toSet()), "11"));
        rules.add(new FindingRule( FindingRuleType.CVE, Stream.of(ScanType.DYNAMIC).collect(Collectors.toSet()), "12"));
        System.out.println(filterSCARules(rules));
    }

    private static Set<FindingRule> filterSCARules(Set<FindingRule> findingRules){
        return findingRules.stream().filter(rule ->(rule.getScanType().contains(ScanType.SCA))).map(newRule -> {
            FindingRule filteredRule = new FindingRule();
            filteredRule.setType(newRule.getType());
            filteredRule.setValue(newRule.getValue());
            return filteredRule;
        }).collect(Collectors.toSet());
    }
}
