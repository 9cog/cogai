package androidx.camera.core.impl;

import java.util.List;
/* loaded from: classes.dex */
public final class l extends k {

    /* renamed from: a  reason: collision with root package name */
    private final List<k> f2345a;

    @Override // androidx.camera.core.impl.k
    public void a() {
        for (k kVar : this.f2345a) {
            kVar.a();
        }
    }

    @Override // androidx.camera.core.impl.k
    public void b(t tVar) {
        for (k kVar : this.f2345a) {
            kVar.b(tVar);
        }
    }

    @Override // androidx.camera.core.impl.k
    public void c(m mVar) {
        for (k kVar : this.f2345a) {
            kVar.c(mVar);
        }
    }

    public List<k> d() {
        return this.f2345a;
    }
}
