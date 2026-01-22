package me.carda.awesome_notifications.core.enumerators;

import java.util.Locale;
/* loaded from: classes.dex */
public enum f implements q {
    Asc("Asc"),
    Desc("Desc");
    
    static f[] valueList = (f[]) f.class.getEnumConstants();
    private final String safeName;

    f(String str) {
        this.safeName = str.toLowerCase(Locale.ENGLISH);
    }

    public static f i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'a')) {
            return Asc;
        }
        if (p.a(str, length, 0, 'd')) {
            return Desc;
        }
        return null;
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
