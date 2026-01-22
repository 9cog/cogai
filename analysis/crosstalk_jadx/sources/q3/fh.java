package q3;
/* loaded from: classes.dex */
final class fh extends jh {

    /* renamed from: a  reason: collision with root package name */
    private final String f13055a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f13056b;

    /* renamed from: c  reason: collision with root package name */
    private final int f13057c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ fh(String str, boolean z9, int i10, eh ehVar) {
        this.f13055a = str;
        this.f13056b = z9;
        this.f13057c = i10;
    }

    @Override // q3.jh
    public final int a() {
        return this.f13057c;
    }

    @Override // q3.jh
    public final String b() {
        return this.f13055a;
    }

    @Override // q3.jh
    public final boolean c() {
        return this.f13056b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jh) {
            jh jhVar = (jh) obj;
            if (this.f13055a.equals(jhVar.b()) && this.f13056b == jhVar.c() && this.f13057c == jhVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f13055a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f13056b ? 1237 : 1231)) * 1000003) ^ this.f13057c;
    }

    public final String toString() {
        String str = this.f13055a;
        boolean z9 = this.f13056b;
        int i10 = this.f13057c;
        return "MLKitLoggingOptions{libraryName=" + str + ", enableFirelog=" + z9 + ", firelogEventType=" + i10 + "}";
    }
}
