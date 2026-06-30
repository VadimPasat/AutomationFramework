package com.endava.automation.atf.accessibility;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


//Results from an accessibility check using axe-core.
@Data
public class AccessibilityResults {

    private List<Map<String, Object>> violations = new ArrayList<>();
    private List<Map<String, Object>> passes = new ArrayList<>();
    private List<Map<String, Object>> incomplete = new ArrayList<>();
    private List<Map<String, Object>> inapplicable = new ArrayList<>();

    public int getViolationCount() {
        return violations != null ? violations.size() : 0;
    }

    public int getPassCount() {
        return passes != null ? passes.size() : 0;
    }

    public int getIncompleteCount() {
        return incomplete != null ? incomplete.size() : 0;
    }

    public boolean hasViolations() {
        return getViolationCount() > 0;
    }

    public boolean hasCriticalViolations() {
        if (violations == null) return false;

        return violations.stream()
                .anyMatch(v -> {
                    String impact = (String) v.get("impact");
                    return "critical".equals(impact) || "serious".equals(impact);
                });
    }
}

