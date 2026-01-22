package q3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e2 extends m1 {

    /* renamed from: j  reason: collision with root package name */
    static final m1 f12967j = new e2(null, new Object[0], 0);

    /* renamed from: h  reason: collision with root package name */
    final transient Object[] f12968h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f12969i;

    private e2(Object obj, Object[] objArr, int i10) {
        this.f12968h = objArr;
        this.f12969i = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e2 g(int i10, Object[] objArr, l1 l1Var) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        q0.b(obj, obj2);
        return new e2(null, objArr, 1);
    }

    @Override // q3.m1
    final f1 a() {
        return new d2(this.f12968h, 1, this.f12969i);
    }

    @Override // q3.m1
    final n1 d() {
        return new b2(this, this.f12968h, 0, this.f12969i);
    }

    @Override // q3.m1
    final n1 e() {
        return new c2(this, new d2(this.f12968h, 0, this.f12969i));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[RETURN] */
    @Override // q3.m1, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.f12968h;
        int i10 = this.f12969i;
        if (obj != null && i10 == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
                if (obj2 != null) {
                    return null;
                }
                return obj2;
            }
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.f12969i;
    }
}
