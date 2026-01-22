package defpackage;
/* compiled from: PG */
/* renamed from: lrx  reason: default package */
/* loaded from: classes.dex */
public final class lrx {
    public static final lsa a;
    private static final String[] b = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [lsa] */
    static {
        lsb lsbVar;
        int i = 0;
        while (true) {
            if (i < 2) {
                lsbVar = null;
                try {
                    lsbVar = (lsa) Class.forName(b[i]).asSubclass(lsa.class).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                }
                if (lsbVar != null) {
                    break;
                }
                i++;
            } else {
                lsbVar = new lsb();
                break;
            }
        }
        a = lsbVar;
    }
}
