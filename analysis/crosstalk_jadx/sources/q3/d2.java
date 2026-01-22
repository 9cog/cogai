package q3;
/* loaded from: classes.dex */
final class d2 extends k1 {

    /* renamed from: h  reason: collision with root package name */
    private final transient Object[] f12922h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f12923i;

    /* renamed from: j  reason: collision with root package name */
    private final transient int f12924j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d2(Object[] objArr, int i10, int i11) {
        this.f12922h = objArr;
        this.f12923i = i10;
        this.f12924j = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        w.a(i10, this.f12924j, "index");
        Object obj = this.f12922h[i10 + i10 + this.f12923i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12924j;
    }
}
