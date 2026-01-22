package r3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class wc extends oc {

    /* renamed from: j  reason: collision with root package name */
    static final oc f14930j = new wc(null, new Object[0], 0);

    /* renamed from: h  reason: collision with root package name */
    final transient Object[] f14931h;

    /* renamed from: i  reason: collision with root package name */
    private final transient int f14932i;

    private wc(Object obj, Object[] objArr, int i10) {
        this.f14931h = objArr;
        this.f14932i = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static wc g(int i10, Object[] objArr, nc ncVar) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        i7.a(obj, obj2);
        return new wc(null, objArr, 1);
    }

    @Override // r3.oc
    final la a() {
        return new vc(this.f14931h, 1, this.f14932i);
    }

    @Override // r3.oc
    final pc d() {
        return new tc(this, this.f14931h, 0, this.f14932i);
    }

    @Override // r3.oc
    final pc e() {
        return new uc(this, new vc(this.f14931h, 0, this.f14932i));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[RETURN] */
    @Override // r3.oc, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        Object[] objArr = this.f14931h;
        int i10 = this.f14932i;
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
        return this.f14932i;
    }
}
