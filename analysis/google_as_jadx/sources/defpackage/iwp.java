package defpackage;

import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: iwp  reason: default package */
/* loaded from: classes.dex */
public class iwp {
    public static final lph a;
    public final okn b;
    public final okh c;

    static {
        lph lphVar = ilj.e;
        ogo.d(lphVar, "service(...)");
        a = lphVar;
    }

    public iwp(oeo oeoVar, Set set, okn oknVar) {
        ogo.e(oeoVar, "coroutineContext");
        ogo.e(set, "configs");
        okh U = ogy.U(oeoVar);
        this.c = U;
        this.b = ogl.r(U, new iwn(oknVar, set, this, (oei) null, 1));
    }

    public static final Object g(ofx ofxVar, oei oeiVar) {
        return ogo.D(new iwo(ofxVar, null), oeiVar);
    }

    public void a(String str, ijf ijfVar, ofx ofxVar) {
        ogl.s(this.c, null, null, new iwk(this, str, ijfVar, ofxVar, (oei) null, 3, (byte[]) null), 3);
    }

    public final inv b(String str) {
        Object v;
        if (this.b.bS()) {
            v = ogo.v(oep.a, new iwj(this, str, (oei) null, 3, (short[]) null));
            return (inv) v;
        }
        return null;
    }

    public final void c(String str) {
        ogl.s(this.c, null, null, new iwj(this, str, (oei) null, 0), 3);
    }

    public final void d(inc incVar, imd imdVar, ofx ofxVar) {
        ogl.s(this.c, null, null, new iwk(this, incVar, imdVar, ofxVar, (oei) null, 0), 3);
    }

    public final void e(iwa iwaVar, iwi iwiVar) {
        iwaVar.o(iwiVar.a, iwiVar.b);
        iwaVar.n(iwiVar.a, 2);
        iwaVar.m(iwiVar.a, iwiVar.c);
    }

    public final void f(List list, oft oftVar) {
        ogo.e(list, "superpackNames");
        ogl.s(this.c, null, null, new iwn(this, list, oftVar, null, 2, null), 3);
    }
}
