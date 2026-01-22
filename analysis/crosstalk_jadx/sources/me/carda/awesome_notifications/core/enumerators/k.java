package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum k implements q {
    Foreground("Foreground"),
    Background("Background"),
    Terminated("Terminated");
    
    private final String safeName;
    @Deprecated
    public static final k AppKilled = Terminated;
    static k[] valueList = (k[]) k.class.getEnumConstants();

    k(String str) {
        this.safeName = str;
    }

    public static k i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (!p.a(str, length, 0, 't') && !p.a(str, length, 0, 'a')) {
            if (p.a(str, length, 0, 'f')) {
                return Foreground;
            }
            if (p.a(str, length, 0, 'b')) {
                return Background;
            }
            return null;
        }
        return Terminated;
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
