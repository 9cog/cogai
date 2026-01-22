package defpackage;
/* compiled from: PG */
/* renamed from: mir  reason: default package */
/* loaded from: classes.dex */
public enum mir {
    UNKNOWN(-1),
    YEAR(0),
    MONTH(1),
    WEEK(2),
    DAY(3),
    HOUR(4),
    MINUTE(5),
    SECOND(6);
    
    public static final lgy i;
    public final int j;

    static {
        mir[] values;
        lgu lguVar = new lgu();
        for (mir mirVar : values()) {
            lguVar.h(Integer.valueOf(mirVar.j), mirVar);
        }
        i = lguVar.b();
    }

    mir(int i2) {
        this.j = i2;
    }
}
