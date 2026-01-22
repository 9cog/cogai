package q3;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j1 extends k1 {

    /* renamed from: h  reason: collision with root package name */
    final transient int f13174h;

    /* renamed from: i  reason: collision with root package name */
    final transient int f13175i;

    /* renamed from: j  reason: collision with root package name */
    final /* synthetic */ k1 f13176j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j1(k1 k1Var, int i10, int i11) {
        this.f13176j = k1Var;
        this.f13174h = i10;
        this.f13175i = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        w.a(i10, this.f13175i, "index");
        return this.f13176j.get(i10 + this.f13174h);
    }

    @Override // q3.f1
    final int m() {
        return this.f13176j.o() + this.f13174h + this.f13175i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q3.f1
    public final int o() {
        return this.f13176j.o() + this.f13174h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13175i;
    }

    @Override // q3.k1, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q3.f1
    public final Object[] u() {
        return this.f13176j.u();
    }

    @Override // q3.k1
    public final k1 v(int i10, int i11) {
        w.d(i10, i11, this.f13175i);
        k1 k1Var = this.f13176j;
        int i12 = this.f13174h;
        return k1Var.subList(i10 + i12, i11 + i12);
    }
}
