package defpackage;
/* compiled from: PG */
/* renamed from: oec  reason: default package */
/* loaded from: classes.dex */
public class oec implements oel {
    private final oem key;

    public oec(oem oemVar) {
        ogo.e(oemVar, "key");
        this.key = oemVar;
    }

    @Override // defpackage.oeo
    public Object fold(Object obj, ofx ofxVar) {
        return ogl.J(this, obj, ofxVar);
    }

    @Override // defpackage.oel, defpackage.oeo
    public oel get(oem oemVar) {
        return ogl.K(this, oemVar);
    }

    @Override // defpackage.oel
    public oem getKey() {
        return this.key;
    }

    @Override // defpackage.oeo
    public oeo minusKey(oem oemVar) {
        return ogl.L(this, oemVar);
    }

    @Override // defpackage.oeo
    public oeo plus(oeo oeoVar) {
        return ogl.M(this, oeoVar);
    }
}
