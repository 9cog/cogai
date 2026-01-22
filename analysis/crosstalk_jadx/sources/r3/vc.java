package r3;
/* loaded from: classes.dex */
final class vc extends mc {

    /* renamed from: g  reason: collision with root package name */
    private final transient Object[] f14873g;

    /* renamed from: h  reason: collision with root package name */
    private final transient int f14874h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f14875i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public vc(Object[] objArr, int i10, int i11) {
        this.f14873g = objArr;
        this.f14874h = i10;
        this.f14875i = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f4.a(i10, this.f14875i, "index");
        Object obj = this.f14873g[i10 + i10 + this.f14874h];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f14875i;
    }
}
