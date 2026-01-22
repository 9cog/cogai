package p3;
/* loaded from: classes.dex */
final class x extends n {

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f12586h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f12587i;

    /* renamed from: j  reason: collision with root package name */
    private final transient int f12588j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(Object[] objArr, int i10, int i11) {
        this.f12586h = objArr;
        this.f12587i = i10;
        this.f12588j = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        d.a(i10, this.f12588j, "index");
        Object obj = this.f12586h[i10 + i10 + this.f12587i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12588j;
    }
}
