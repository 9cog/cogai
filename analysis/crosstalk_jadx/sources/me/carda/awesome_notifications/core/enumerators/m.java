package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum m implements q {
    unknown("unknown", -1),
    none("none", 0),
    stopped("stopped", 1),
    paused("paused", 2),
    playing("playing", 3),
    forwarding("forwarding", 4),
    rewinding("rewinding", 5),
    buffering("buffering", 6),
    error("error", 7),
    connecting("connecting", 8),
    previous("previous", 9),
    next("next", 10),
    skippingToQueueItem("skippingToQueueItem", 11);
    
    public final int rawValue;
    private final String safeName;

    m(String str, int i10) {
        this.safeName = str;
        this.rawValue = i10;
    }

    public static m i(Object obj) {
        int i10 = 0;
        if (obj instanceof String) {
            String str = (String) obj;
            m[] values = values();
            int length = values.length;
            while (i10 < length) {
                m mVar = values[i10];
                if (mVar.safeName.equalsIgnoreCase(str)) {
                    return mVar;
                }
                i10++;
            }
            return null;
        } else if (obj instanceof Number) {
            int intValue = ((Number) obj).intValue();
            m[] values2 = values();
            int length2 = values2.length;
            while (i10 < length2) {
                m mVar2 = values2[i10];
                if (mVar2.rawValue == intValue) {
                    return mVar2;
                }
                i10++;
            }
            return null;
        } else {
            return null;
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
