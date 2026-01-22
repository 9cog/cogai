package r3;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class lc extends mc {

    /* renamed from: g  reason: collision with root package name */
    final transient int f14530g;

    /* renamed from: h  reason: collision with root package name */
    final transient int f14531h;

    /* renamed from: i  reason: collision with root package name */
    final /* synthetic */ mc f14532i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public lc(mc mcVar, int i10, int i11) {
        this.f14532i = mcVar;
        this.f14530g = i10;
        this.f14531h = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f4.a(i10, this.f14531h, "index");
        return this.f14532i.get(i10 + this.f14530g);
    }

    @Override // r3.la
    final int m() {
        return this.f14532i.o() + this.f14530g + this.f14531h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // r3.la
    public final int o() {
        return this.f14532i.o() + this.f14530g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // r3.la
    public final Object[] s() {
        return this.f14532i.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14531h;
    }

    @Override // r3.mc, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    @Override // r3.mc
    public final mc u(int i10, int i11) {
        f4.c(i10, i11, this.f14531h);
        mc mcVar = this.f14532i;
        int i12 = this.f14530g;
        return mcVar.subList(i10 + i12, i11 + i12);
    }
}
