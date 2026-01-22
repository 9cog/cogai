package q0;

import q0.f;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: m  reason: collision with root package name */
    public int f12743m;

    public g(m mVar) {
        super(mVar);
        this.f12735e = mVar instanceof j ? f.a.HORIZONTAL_DIMENSION : f.a.VERTICAL_DIMENSION;
    }

    @Override // q0.f
    public void d(int i10) {
        if (this.f12740j) {
            return;
        }
        this.f12740j = true;
        this.f12737g = i10;
        for (d dVar : this.f12741k) {
            dVar.a(dVar);
        }
    }
}
