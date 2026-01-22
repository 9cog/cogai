package defpackage;
/* compiled from: PG */
/* renamed from: obq  reason: default package */
/* loaded from: classes.dex */
public final class obq {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    static {
        Object obj;
        Class<?> cls;
        obp obpVar;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                obpVar = (obp) cls.asSubclass(obp.class).getConstructor(obr.class).newInstance(obp.a);
            } catch (Throwable th2) {
                obj = th2;
            }
            if (obpVar == null) {
                new obp(obp.a);
            }
            if (obj == null) {
                try {
                    if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                        Class<?> cls2 = Class.forName("java.util.logging.Logger");
                        Object invoke = cls2.getMethod("getLogger", String.class).invoke(null, obq.class.getName());
                        Class<?> cls3 = Class.forName("java.util.logging.Level");
                        cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(invoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            return;
        }
        obpVar = null;
        if (obpVar == null) {
        }
        if (obj == null) {
        }
    }

    private obq() {
    }
}
