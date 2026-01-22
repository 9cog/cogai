package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mnl  reason: default package */
/* loaded from: classes.dex */
public class mnl {
    public static final mnl a = new mnl(null);
    private static volatile boolean b = false;
    private static volatile mnl c;
    private final Map d;

    mnl() {
        this.d = new HashMap();
    }

    public static mnl a() {
        mnl mnlVar = c;
        if (mnlVar != null) {
            return mnlVar;
        }
        synchronized (mnl.class) {
            mnl mnlVar2 = c;
            if (mnlVar2 != null) {
                return mnlVar2;
            }
            mpt mptVar = mpt.a;
            mnl b2 = mnq.b(mnl.class);
            c = b2;
            return b2;
        }
    }

    public mnx b(mpk mpkVar, int i) {
        return (mnx) this.d.get(new mnk(mpkVar, i));
    }

    public mnl(byte[] bArr) {
        this.d = Collections.emptyMap();
    }
}
