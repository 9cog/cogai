package defpackage;
/* compiled from: PG */
/* renamed from: eqa  reason: default package */
/* loaded from: classes.dex */
final class eqa implements of {
    final /* synthetic */ mbc a;

    public eqa(mbc mbcVar) {
        this.a = mbcVar;
    }

    @Override // defpackage.of
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        if (((oe) obj).a == -1) {
            ((lpe) ((lpe) eqb.a.e()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl$3", "onActivityResult", 223, "SurveyManagerClientImpl.java")).s("Survey uploadded");
            this.a.d(null);
            return;
        }
        this.a.n(new Exception("Survey cancelled"));
    }
}
