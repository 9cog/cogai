package o0;
/* loaded from: classes.dex */
class g<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f12228a;

    /* renamed from: b  reason: collision with root package name */
    private int f12229b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f12228a = new Object[i10];
    }

    @Override // o0.f
    public boolean a(T t9) {
        int i10 = this.f12229b;
        Object[] objArr = this.f12228a;
        if (i10 < objArr.length) {
            objArr[i10] = t9;
            this.f12229b = i10 + 1;
            return true;
        }
        return false;
    }

    @Override // o0.f
    public T b() {
        int i10 = this.f12229b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = this.f12228a;
            T t9 = (T) objArr[i11];
            objArr[i11] = null;
            this.f12229b = i10 - 1;
            return t9;
        }
        return null;
    }

    @Override // o0.f
    public void c(T[] tArr, int i10) {
        if (i10 > tArr.length) {
            i10 = tArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            T t9 = tArr[i11];
            int i12 = this.f12229b;
            Object[] objArr = this.f12228a;
            if (i12 < objArr.length) {
                objArr[i12] = t9;
                this.f12229b = i12 + 1;
            }
        }
    }
}
