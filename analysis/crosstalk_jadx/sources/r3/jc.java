package r3;
/* loaded from: classes.dex */
public final class jc {

    /* renamed from: a  reason: collision with root package name */
    private static jc f14468a;

    private jc() {
    }

    public static synchronized jc a() {
        jc jcVar;
        synchronized (jc.class) {
            if (f14468a == null) {
                f14468a = new jc();
            }
            jcVar = f14468a;
        }
        return jcVar;
    }

    public static final boolean b() {
        return ic.a("mlkit-dev-profiling");
    }
}
