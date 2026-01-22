package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: oep  reason: default package */
/* loaded from: classes.dex */
public final class oep implements Serializable, oeo {
    public static final oep a = new oep();
    private static final long serialVersionUID = 0;

    private oep() {
    }

    private final Object readResolve() {
        return a;
    }

    @Override // defpackage.oeo
    public final oel get(oem oemVar) {
        ogo.e(oemVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        ogo.e(oemVar, "key");
        return this;
    }

    @Override // defpackage.oeo
    public final oeo plus(oeo oeoVar) {
        ogo.e(oeoVar, "context");
        return oeoVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // defpackage.oeo
    public final Object fold(Object obj, ofx ofxVar) {
        return obj;
    }
}
