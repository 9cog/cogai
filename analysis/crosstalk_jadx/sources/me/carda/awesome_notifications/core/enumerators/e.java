package me.carda.awesome_notifications.core.enumerators;

import java.util.Locale;
/* loaded from: classes.dex */
public enum e implements q {
    All("All"),
    Summary("Summary"),
    Children("Children");
    
    static e[] valueList = (e[]) e.class.getEnumConstants();
    private final String safeName;

    e(String str) {
        this.safeName = str.toLowerCase(Locale.ENGLISH);
    }

    public static e i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'c')) {
            return Children;
        }
        if (p.a(str, length, 0, 'a')) {
            return All;
        }
        if (p.a(str, length, 0, 's')) {
            return Summary;
        }
        return null;
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
