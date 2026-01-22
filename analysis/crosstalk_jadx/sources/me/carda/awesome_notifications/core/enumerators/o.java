package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum o implements q {
    Local("Local"),
    Schedule("Schedule"),
    ForegroundService("ForegroundService"),
    Firebase("Firebase"),
    OneSignal("OneSignal"),
    CallKit("CallKit");
    
    static o[] valueList = (o[]) o.class.getEnumConstants();
    private final String safeName;

    o(String str) {
        this.safeName = str;
    }

    public static o i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'l')) {
            return Local;
        }
        if (p.a(str, length, 0, 'f')) {
            return p.a(str, length, 1, 'o') ? ForegroundService : Firebase;
        } else if (p.a(str, length, 0, 's')) {
            return Schedule;
        } else {
            if (p.a(str, length, 0, 'c')) {
                return CallKit;
            }
            if (p.a(str, length, 0, 'o')) {
                return OneSignal;
            }
            return null;
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
