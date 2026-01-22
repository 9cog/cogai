package defpackage;

import android.util.LruCache;
/* compiled from: PG */
/* renamed from: fwp  reason: default package */
/* loaded from: classes.dex */
public final class fwp {
    public static final lph a;
    public static final String b;
    public final fwr c;
    public final LruCache d;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        b = "fwp";
    }

    public fwp(fwr fwrVar) {
        ogo.e(fwrVar, "signatureCalculator");
        this.c = fwrVar;
        this.d = new LruCache(2000);
    }
}
