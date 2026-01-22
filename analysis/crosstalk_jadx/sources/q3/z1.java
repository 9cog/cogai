package q3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z1 extends k1 {

    /* renamed from: j  reason: collision with root package name */
    static final k1 f13993j = new z1(new Object[0], 0);

    /* renamed from: h  reason: collision with root package name */
    final transient Object[] f13994h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f13995i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z1(Object[] objArr, int i10) {
        this.f13994h = objArr;
        this.f13995i = i10;
    }

    @Override // q3.k1, q3.f1
    final int g(Object[] objArr, int i10) {
        System.arraycopy(this.f13994h, 0, objArr, i10, this.f13995i);
        return i10 + this.f13995i;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        w.a(i10, this.f13995i, "index");
        Object obj = this.f13994h[i10];
        obj.getClass();
        return obj;
    }

    @Override // q3.f1
    final int m() {
        return this.f13995i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q3.f1
    public final int o() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13995i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q3.f1
    public final Object[] u() {
        return this.f13994h;
    }
}
