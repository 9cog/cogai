package defpackage;
/* compiled from: PG */
/* renamed from: ehx  reason: default package */
/* loaded from: classes.dex */
final class ehx implements edl {
    @Override // defpackage.edl
    public final /* synthetic */ Object a(Object obj) {
        nes nesVar = (nes) obj;
        ehu ehuVar = new ehu();
        ehuVar.e(1);
        ehuVar.b(true);
        ehuVar.c(true);
        ehuVar.d(true);
        ehuVar.a(false);
        ehuVar.e((int) nesVar.c);
        ehuVar.d(nesVar.b);
        ehuVar.a(nesVar.a);
        ehuVar.b(false);
        ehuVar.c(false);
        if (ehuVar.f != 31) {
            StringBuilder sb = new StringBuilder();
            if ((1 & ehuVar.f) == 0) {
                sb.append(" silentFeedbackCrashRate");
            }
            if ((ehuVar.f & 2) == 0) {
                sb.append(" enableUncaughtExceptionCounter");
            }
            if ((ehuVar.f & 4) == 0) {
                sb.append(" enableGmsSilentFeedback");
            }
            if ((ehuVar.f & 8) == 0) {
                sb.append(" enableGmsSilentFeedbackAsDefaultExceptionHandler");
            }
            if ((ehuVar.f & 16) == 0) {
                sb.append(" enableDebugHprofDumps");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new ehv(ehuVar.a, ehuVar.b, ehuVar.c, ehuVar.d, ehuVar.e);
    }
}
