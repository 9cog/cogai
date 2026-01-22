package defpackage;
/* compiled from: PG */
/* renamed from: epz  reason: default package */
/* loaded from: classes.dex */
final class epz implements maa {
    final /* synthetic */ kay a;

    public epz(kay kayVar) {
        this.a = kayVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) eqb.a.h()).i(th)).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl$2", "onFailure", (char) 177, "SurveyManagerClientImpl.java")).s("startup config error");
        this.a.a(new kpr(0, lmh.a, new byte[0]));
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.a(eqb.d((hhv) obj));
    }
}
