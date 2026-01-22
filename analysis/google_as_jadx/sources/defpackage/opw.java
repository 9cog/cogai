package defpackage;
/* compiled from: PG */
/* renamed from: opw  reason: default package */
/* loaded from: classes.dex */
public final class opw implements oeo {
    public final Throwable a;
    private final /* synthetic */ oeo b;

    public opw(Throwable th, oeo oeoVar) {
        this.b = oeoVar;
        this.a = th;
    }

    @Override // defpackage.oeo
    public final Object fold(Object obj, ofx ofxVar) {
        return this.b.fold(obj, ofxVar);
    }

    @Override // defpackage.oeo
    public final oel get(oem oemVar) {
        return this.b.get(oemVar);
    }

    @Override // defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        return this.b.minusKey(oemVar);
    }

    @Override // defpackage.oeo
    public final oeo plus(oeo oeoVar) {
        return this.b.plus(oeoVar);
    }
}
