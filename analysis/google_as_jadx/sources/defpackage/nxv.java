package defpackage;
/* compiled from: PG */
/* renamed from: nxv  reason: default package */
/* loaded from: classes.dex */
public interface nxv {
    public static final nxv a;

    static {
        nxv npmVar;
        try {
            npmVar = new nrq(Class.forName("java.time.Instant"));
        } catch (ClassNotFoundException unused) {
            npmVar = new npm();
        }
        a = npmVar;
    }

    long a();
}
