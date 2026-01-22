package p3;
/* loaded from: classes.dex */
final class h0 extends k0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f12535a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12536b;

    /* renamed from: c  reason: collision with root package name */
    private final int f12537c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ h0(String str, boolean z9, int i10, g0 g0Var) {
        this.f12535a = str;
        this.f12536b = z9;
        this.f12537c = i10;
    }

    @Override // p3.k0
    public final int a() {
        return this.f12537c;
    }

    @Override // p3.k0
    public final String b() {
        return this.f12535a;
    }

    @Override // p3.k0
    public final boolean c() {
        return this.f12536b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (this.f12535a.equals(k0Var.b()) && this.f12536b == k0Var.c() && this.f12537c == k0Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f12535a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f12536b ? 1237 : 1231)) * 1000003) ^ this.f12537c;
    }

    public final String toString() {
        String str = this.f12535a;
        boolean z9 = this.f12536b;
        int i10 = this.f12537c;
        return "MLKitLoggingOptions{libraryName=" + str + ", enableFirelog=" + z9 + ", firelogEventType=" + i10 + "}";
    }
}
