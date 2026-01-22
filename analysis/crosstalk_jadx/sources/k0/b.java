package k0;

import android.content.res.ColorStateList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b implements d {
    private e n(c cVar) {
        return (e) cVar.d();
    }

    @Override // k0.d
    public float a(c cVar) {
        return cVar.e().getElevation();
    }

    @Override // k0.d
    public void b(c cVar) {
        i(cVar, e(cVar));
    }

    @Override // k0.d
    public float c(c cVar) {
        return g(cVar) * 2.0f;
    }

    @Override // k0.d
    public void d(c cVar, float f10) {
        n(cVar).h(f10);
    }

    @Override // k0.d
    public float e(c cVar) {
        return n(cVar).c();
    }

    @Override // k0.d
    public float f(c cVar) {
        return g(cVar) * 2.0f;
    }

    @Override // k0.d
    public float g(c cVar) {
        return n(cVar).d();
    }

    @Override // k0.d
    public void h(c cVar, ColorStateList colorStateList) {
        n(cVar).f(colorStateList);
    }

    @Override // k0.d
    public void i(c cVar, float f10) {
        n(cVar).g(f10, cVar.c(), cVar.b());
        o(cVar);
    }

    @Override // k0.d
    public ColorStateList j(c cVar) {
        return n(cVar).b();
    }

    @Override // k0.d
    public void k() {
    }

    @Override // k0.d
    public void l(c cVar, float f10) {
        cVar.e().setElevation(f10);
    }

    @Override // k0.d
    public void m(c cVar) {
        i(cVar, e(cVar));
    }

    public void o(c cVar) {
        if (!cVar.c()) {
            cVar.a(0, 0, 0, 0);
            return;
        }
        float e10 = e(cVar);
        float g10 = g(cVar);
        int ceil = (int) Math.ceil(f.a(e10, g10, cVar.b()));
        int ceil2 = (int) Math.ceil(f.b(e10, g10, cVar.b()));
        cVar.a(ceil, ceil2, ceil, ceil2);
    }
}
