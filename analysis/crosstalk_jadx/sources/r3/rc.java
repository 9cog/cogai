package r3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class rc extends mc {

    /* renamed from: i  reason: collision with root package name */
    static final mc f14698i = new rc(new Object[0], 0);

    /* renamed from: g  reason: collision with root package name */
    final transient Object[] f14699g;

    /* renamed from: h  reason: collision with root package name */
    private final transient int f14700h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public rc(Object[] objArr, int i10) {
        this.f14699g = objArr;
        this.f14700h = i10;
    }

    @Override // r3.mc, r3.la
    final int g(Object[] objArr, int i10) {
        System.arraycopy(this.f14699g, 0, objArr, 0, this.f14700h);
        return this.f14700h;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f4.a(i10, this.f14700h, "index");
        Object obj = this.f14699g[i10];
        obj.getClass();
        return obj;
    }

    @Override // r3.la
    final int m() {
        return this.f14700h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // r3.la
    public final int o() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // r3.la
    public final Object[] s() {
        return this.f14699g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14700h;
    }
}
