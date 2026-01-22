package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum b implements q {
    Ringtone("Ringtone"),
    Notification("Notification"),
    Alarm("Alarm");
    
    static b[] valueList = (b[]) b.class.getEnumConstants();
    private final String safeName;

    b(String str) {
        this.safeName = str;
    }

    public static b i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'n')) {
            return Notification;
        }
        if (p.a(str, length, 0, 'r')) {
            return Ringtone;
        }
        if (p.a(str, length, 0, 'a')) {
            return Alarm;
        }
        return null;
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
