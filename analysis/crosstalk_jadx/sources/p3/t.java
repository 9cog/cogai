package p3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class t extends n {

    /* renamed from: j  reason: collision with root package name */
    static final n f12573j = new t(new Object[0], 0);

    /* renamed from: h  reason: collision with root package name */
    final transient Object[] f12574h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f12575i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(Object[] objArr, int i10) {
        this.f12574h = objArr;
        this.f12575i = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.n, p3.k
    public final int g(Object[] objArr, int i10) {
        System.arraycopy(this.f12574h, 0, objArr, 0, this.f12575i);
        return this.f12575i;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        d.a(i10, this.f12575i, "index");
        Object obj = this.f12574h[i10];
        obj.getClass();
        return obj;
    }

    @Override // p3.k
    final int m() {
        return this.f12575i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.k
    public final int o() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p3.k
    public final Object[] s() {
        return this.f12574h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12575i;
    }
}
