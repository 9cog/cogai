package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: isd  reason: default package */
/* loaded from: classes.dex */
public final class isd extends otd {
    public static final isd a = new isd();

    private isd() {
    }

    @Override // defpackage.otd
    public final void a(oum oumVar, otp otpVar) {
        ((lpe) ilj.b.m().j("com/google/android/libraries/micore/superpacks/packs/OkHttpUtil$LoggingEventListener", "requestHeadersEnd", 66, "OkHttpUtil.java")).G("HTTP request headers for %s: %s", oumVar.b.a, otpVar.c);
    }

    @Override // defpackage.otd
    public final void b(oum oumVar, ots otsVar) {
        ((lpe) ilj.b.l().j("com/google/android/libraries/micore/superpacks/packs/OkHttpUtil$LoggingEventListener", "responseHeadersEnd", 73, "OkHttpUtil.java")).K("HTTP response for %s: code: %d, protocol: %s", oumVar.b.a, Integer.valueOf(otsVar.d), otsVar.b);
        ((lpe) ilj.b.m().j("com/google/android/libraries/micore/superpacks/packs/OkHttpUtil$LoggingEventListener", "responseHeadersEnd", 78, "OkHttpUtil.java")).G("HTTP response headers for %s: %s", oumVar.b.a, otsVar.f);
    }
}
