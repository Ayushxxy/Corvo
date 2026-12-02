package com.carvo.app;

import java.util.ArrayList;
import java.util.List;

/** Selection rules only; no persisted state is modified until the user saves. */
final class RestDaySelection {
    private RestDaySelection() {}

    static ArrayList<String> switchDefault(List<String> selected, String oldDefault,
                                            String newDefault, String today) {
        ArrayList<String> next = new ArrayList<String>(selected);
        if (oldDefault != null && !oldDefault.equals(newDefault)
                && oldDefault.compareTo(today) >= 0) next.remove(oldDefault);
        if (newDefault.compareTo(today) >= 0 && !next.contains(newDefault)) {
            // Keep past days intact; if necessary, discard a later editable extra.
            while (next.size() >= 2) {
                int remove = -1;
                for (int i = next.size() - 1; i >= 0; i--) {
                    if (next.get(i).compareTo(today) >= 0) { remove = i; break; }
                }
                if (remove < 0) return null;
                next.remove(remove);
            }
            next.add(newDefault);
        }
        return next;
    }

    static boolean toggleExtra(ArrayList<String> selected, String day,
                               String defaultDay, String today) {
        if (day.compareTo(today) < 0 || day.equals(defaultDay)) return false;
        if (selected.contains(day)) { selected.remove(day); return true; }
        // Reserve one slot for the default, including when the default date is in the past.
        int extras = selected.size() - (selected.contains(defaultDay) ? 1 : 0);
        if (extras >= 1 || selected.size() >= 2) return false;
        selected.add(day);
        return true;
    }
}
