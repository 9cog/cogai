package androidx.camera.camera2.internal;
/* loaded from: classes.dex */
class e2 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f1785a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.f0 f1786b;

    /* renamed from: c  reason: collision with root package name */
    private int f1787c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e2(androidx.camera.camera2.internal.compat.f0 f0Var, int i10) {
        this.f1786b = f0Var;
        this.f1787c = i10;
    }

    public int a() {
        int i10;
        synchronized (this.f1785a) {
            i10 = this.f1787c;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i10) {
        synchronized (this.f1785a) {
            this.f1787c = i10;
        }
    }
}
