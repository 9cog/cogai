package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: oeh  reason: default package */
/* loaded from: classes.dex */
public final class oeh implements Serializable, oeo {
    private final oeo a;
    private final oel b;

    public oeh(oeo oeoVar, oel oelVar) {
        ogo.e(oeoVar, "left");
        ogo.e(oelVar, "element");
        this.a = oeoVar;
        this.b = oelVar;
    }

    private final int a() {
        int i = 2;
        while (true) {
            oeo oeoVar = this.a;
            if (oeoVar instanceof oeh) {
                this = (oeh) oeoVar;
            } else {
                this = null;
            }
            if (this == null) {
                return i;
            }
            i++;
        }
    }

    private final boolean b(oel oelVar) {
        return ogo.i(get(oelVar.getKey()), oelVar);
    }

    private final Object writeReplace() {
        int a = a();
        oeo[] oeoVarArr = new oeo[a];
        ogu oguVar = new ogu();
        fold(ocn.a, new oeg(oeoVarArr, oguVar));
        if (oguVar.a == a) {
            return new oee(oeoVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oeh) {
            oeh oehVar = (oeh) obj;
            if (oehVar.a() == a()) {
                while (true) {
                    if (!oehVar.b(this.b)) {
                        break;
                    }
                    oeo oeoVar = this.a;
                    if (oeoVar instanceof oeh) {
                        this = (oeh) oeoVar;
                    } else {
                        ogo.c(oeoVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        if (oehVar.b((oel) oeoVar)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return false;
    }

    @Override // defpackage.oeo
    public final Object fold(Object obj, ofx ofxVar) {
        return ofxVar.a(this.a.fold(obj, ofxVar), this.b);
    }

    @Override // defpackage.oeo
    public final oel get(oem oemVar) {
        ogo.e(oemVar, "key");
        while (true) {
            oel oelVar = this.b.get(oemVar);
            if (oelVar != null) {
                return oelVar;
            }
            oeo oeoVar = this.a;
            if (oeoVar instanceof oeh) {
                this = (oeh) oeoVar;
            } else {
                return oeoVar.get(oemVar);
            }
        }
    }

    public final int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    @Override // defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        ogo.e(oemVar, "key");
        if (this.b.get(oemVar) != null) {
            return this.a;
        }
        oeo minusKey = this.a.minusKey(oemVar);
        if (minusKey != this.a) {
            oep oepVar = oep.a;
            oel oelVar = this.b;
            if (minusKey != oepVar) {
                return new oeh(minusKey, oelVar);
            }
            return oelVar;
        }
        return this;
    }

    @Override // defpackage.oeo
    public final oeo plus(oeo oeoVar) {
        return ogl.N(this, oeoVar);
    }

    public final String toString() {
        Object fold = fold("", oef.a);
        return "[" + fold + "]";
    }
}
