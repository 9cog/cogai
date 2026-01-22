package defpackage;

import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: okk  reason: default package */
/* loaded from: classes.dex */
public final class okk {
    public static final boolean a;
    public static final boolean b;
    public static final AtomicLong c;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
        if (r0.equals("on") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
        if (r0.equals("") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
        r0 = true;
     */
    static {
        boolean z;
        String a2 = ors.a("kotlinx.coroutines.debug");
        boolean z2 = true;
        if (a2 != null) {
            int hashCode = a2.hashCode();
            if (hashCode != 0) {
                if (hashCode != 3551) {
                    if (hashCode == 109935) {
                    }
                }
                throw new IllegalStateException(a.am(a2, "System property 'kotlinx.coroutines.debug' has unrecognized value '", "'"));
            }
            a = z;
            if (z || !okl.A("kotlinx.coroutines.stacktrace.recovery", true)) {
                z2 = false;
            }
            b = z2;
            c = new AtomicLong(0L);
        }
        z = false;
        a = z;
        if (z) {
        }
        z2 = false;
        b = z2;
        c = new AtomicLong(0L);
    }
}
