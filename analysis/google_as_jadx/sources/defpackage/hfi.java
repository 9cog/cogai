package defpackage;
/* compiled from: PG */
/* renamed from: hfi  reason: default package */
/* loaded from: classes.dex */
public final class hfi {
    public static final lob a = lob.m("com/google/android/apps/miphone/astrea/http/client/HttpDownloaderClient");
    public final nfx b;
    private final String c = "com.google.android.as.oss";
    private final hfu d;

    public hfi(nfx nfxVar, hfu hfuVar) {
        this.b = nfxVar;
        this.d = hfuVar;
    }

    public final void a(hft hftVar) {
        mns createBuilder = hfr.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        hfu hfuVar = this.d;
        hfr hfrVar = (hfr) createBuilder.b;
        hfrVar.c = hftVar.H;
        hfrVar.b |= 1;
        hfuVar.a((hfr) createBuilder.m());
    }

    public final boolean b() {
        return this.c.equals("com.google.android.as.oss");
    }
}
