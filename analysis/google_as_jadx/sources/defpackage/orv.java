package defpackage;
/* compiled from: PG */
/* renamed from: orv  reason: default package */
/* loaded from: classes.dex */
public final class orv implements omg {
    private final Object a;
    private final ThreadLocal b;
    private final oem c;

    public orv(Object obj, ThreadLocal threadLocal) {
        this.a = obj;
        this.b = threadLocal;
        this.c = new orw(threadLocal);
    }

    @Override // defpackage.omg
    public final Object bG(oeo oeoVar) {
        ThreadLocal threadLocal = this.b;
        Object obj = this.a;
        Object obj2 = threadLocal.get();
        threadLocal.set(obj);
        return obj2;
    }

    @Override // defpackage.omg
    public final void bH(Object obj) {
        this.b.set(obj);
    }

    @Override // defpackage.oeo
    public final Object fold(Object obj, ofx ofxVar) {
        return ogl.J(this, obj, ofxVar);
    }

    @Override // defpackage.oel, defpackage.oeo
    public final oel get(oem oemVar) {
        if (ogo.i(this.c, oemVar)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.oel
    public final oem getKey() {
        return this.c;
    }

    @Override // defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        if (ogo.i(this.c, oemVar)) {
            return oep.a;
        }
        return this;
    }

    @Override // defpackage.oeo
    public final oeo plus(oeo oeoVar) {
        return ogl.M(this, oeoVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.a + ", threadLocal = " + this.b + ")";
    }
}
