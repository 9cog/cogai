package p3;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m extends n {

    /* renamed from: h  reason: collision with root package name */
    final transient int f12541h;

    /* renamed from: i  reason: collision with root package name */
    final transient int f12542i;

    /* renamed from: j  reason: collision with root package name */
    final /* synthetic */ n f12543j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(n nVar, int i10, int i11) {
        this.f12543j = nVar;
        this.f12541h = i10;
        this.f12542i = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        d.a(i10, this.f12542i, "index");
        return this.f12543j.get(i10 + this.f12541h);
    }

    @Override // p3.k
    final int m() {
        return this.f12543j.o() + this.f12541h + this.f12542i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.k
    public final int o() {
        return this.f12543j.o() + this.f12541h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.k
    public final Object[] s() {
        return this.f12543j.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12542i;
    }

    @Override // p3.n, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // p3.n
    public final n u(int i10, int i11) {
        d.c(i10, i11, this.f12542i);
        n nVar = this.f12543j;
        int i12 = this.f12541h;
        return nVar.subList(i10 + i12, i11 + i12);
    }
}
