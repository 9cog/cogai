package o3;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u0 extends v0 {

    /* renamed from: g  reason: collision with root package name */
    final transient int f12322g;

    /* renamed from: h  reason: collision with root package name */
    final transient int f12323h;

    /* renamed from: i  reason: collision with root package name */
    final /* synthetic */ v0 f12324i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(v0 v0Var, int i10, int i11) {
        this.f12324i = v0Var;
        this.f12322g = i10;
        this.f12323h = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        p0.a(i10, this.f12323h, "index");
        return this.f12324i.get(i10 + this.f12322g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // o3.s0
    public final Object[] m() {
        return this.f12324i.m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // o3.s0
    public final int o() {
        return this.f12324i.o() + this.f12322g;
    }

    @Override // o3.s0
    final int s() {
        return this.f12324i.o() + this.f12322g + this.f12323h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12323h;
    }

    @Override // o3.v0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // o3.s0
    public final boolean v() {
        return true;
    }

    @Override // o3.v0
    public final v0 x(int i10, int i11) {
        p0.c(i10, i11, this.f12323h);
        int i12 = this.f12322g;
        return this.f12324i.subList(i10 + i12, i11 + i12);
    }
}
