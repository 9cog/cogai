package r3;
/* loaded from: classes.dex */
final class nb extends rb {

    /* renamed from: a  reason: collision with root package name */
    private final String f14602a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f14603b;

    /* renamed from: c  reason: collision with root package name */
    private final int f14604c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ nb(String str, boolean z9, int i10, lb lbVar) {
        this.f14602a = str;
        this.f14603b = z9;
        this.f14604c = i10;
    }

    @Override // r3.rb
    public final int a() {
        return this.f14604c;
    }

    @Override // r3.rb
    public final String b() {
        return this.f14602a;
    }

    @Override // r3.rb
    public final boolean c() {
        return this.f14603b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rb) {
            rb rbVar = (rb) obj;
            if (this.f14602a.equals(rbVar.b()) && this.f14603b == rbVar.c() && this.f14604c == rbVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f14602a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f14603b ? 1237 : 1231)) * 1000003) ^ this.f14604c;
    }

    public final String toString() {
        String str = this.f14602a;
        boolean z9 = this.f14603b;
        int i10 = this.f14604c;
        return "MLKitLoggingOptions{libraryName=" + str + ", enableFirelog=" + z9 + ", firelogEventType=" + i10 + "}";
    }
}
