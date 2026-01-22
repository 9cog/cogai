package b3;

import android.os.Bundle;
/* loaded from: classes.dex */
public final class b1 extends p0 {

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ c f5536g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c cVar, int i10, Bundle bundle) {
        super(cVar, i10, null);
        this.f5536g = cVar;
    }

    @Override // b3.p0
    protected final void f(y2.a aVar) {
        if (this.f5536g.s() && c.f0(this.f5536g)) {
            c.b0(this.f5536g, 16);
            return;
        }
        this.f5536g.f5552p.b(aVar);
        this.f5536g.K(aVar);
    }

    @Override // b3.p0
    protected final boolean g() {
        this.f5536g.f5552p.b(y2.a.f16435i);
        return true;
    }
}
