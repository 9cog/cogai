package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum h implements q {
    Alarm("Alarm", "alarm"),
    Call("Call", "call"),
    Email("Email", "email"),
    Error("Error", "err"),
    Event("Event", "event"),
    LocalSharing("LocalSharing", "location_sharing"),
    Message("Message", "msg"),
    MissedCall("MissedCall", "missed_call"),
    Navigation("Navigation", "navigation"),
    Progress("Progress", "progress"),
    Promo("Promo", "promo"),
    Recommendation("Recommendation", "recommendation"),
    Reminder("Reminder", "reminder"),
    Service("Service", "service"),
    Social("Social", "social"),
    Status("Status", "status"),
    StopWatch("StopWatch", "stopwatch"),
    Transport("Transport", "transport"),
    Workout("Workout", "workout");
    
    static h[] valueList = (h[]) h.class.getEnumConstants();
    public final String rawValue;
    private final String safeName;

    h(String str, String str2) {
        this.safeName = str;
        this.rawValue = str2;
    }

    public static h i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'a')) {
            return Alarm;
        }
        if (p.a(str, length, 0, 'c')) {
            return Call;
        }
        if (p.a(str, length, 0, 'm')) {
            return p.a(str, length, 1, 'e') ? Message : MissedCall;
        } else if (p.a(str, length, 0, 'r')) {
            return p.a(str, length, 2, 'c') ? Recommendation : Reminder;
        } else if (p.a(str, length, 0, 'l')) {
            return LocalSharing;
        } else {
            if (p.a(str, length, 0, 'n')) {
                return Navigation;
            }
            if (p.a(str, length, 0, 'p')) {
                return p.a(str, length, 3, 'g') ? Progress : Promo;
            } else if (p.a(str, length, 0, 'e')) {
                return p.a(str, length, 1, 'm') ? Email : p.a(str, length, 1, 'r') ? Error : Event;
            } else if (p.a(str, length, 0, 's')) {
                return p.a(str, length, 1, 'e') ? Service : p.a(str, length, 1, 'o') ? Social : p.a(str, length, 2, 'a') ? Status : StopWatch;
            } else if (p.a(str, length, 0, 'w')) {
                return Workout;
            } else {
                if (p.a(str, length, 0, 't')) {
                    return Transport;
                }
                return null;
            }
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
