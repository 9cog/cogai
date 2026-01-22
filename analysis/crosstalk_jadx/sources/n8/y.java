package n8;

import i8.a2;
import i8.r0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y extends a2 implements r0 {

    /* renamed from: g  reason: collision with root package name */
    private final Throwable f12176g;

    /* renamed from: h  reason: collision with root package name */
    private final String f12177h;

    public y(Throwable th, String str) {
        this.f12176g = th;
        this.f12177h = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (r1 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Void V() {
        String str;
        if (this.f12176g == null) {
            x.d();
            throw new o7.d();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.f12177h;
        if (str2 != null) {
            str = ". " + str2;
        }
        str = "";
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.f12176g);
    }

    @Override // i8.g0
    public boolean Q(q7.g gVar) {
        V();
        throw new o7.d();
    }

    @Override // i8.a2
    public a2 S() {
        return this;
    }

    @Override // i8.g0
    /* renamed from: U */
    public Void P(q7.g gVar, Runnable runnable) {
        V();
        throw new o7.d();
    }

    @Override // i8.a2, i8.g0
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.f12176g != null) {
            str = ", cause=" + this.f12176g;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }
}
