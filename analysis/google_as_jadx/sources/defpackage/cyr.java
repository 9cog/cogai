package defpackage;
/* compiled from: PG */
/* renamed from: cyr  reason: default package */
/* loaded from: classes.dex */
public final class cyr implements maa {
    final /* synthetic */ cys a;

    public cyr(cys cysVar) {
        this.a = cysVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cys.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsComponentsUpdatedViewModel$1", "onFailure", '2', "SettingsComponentsUpdatedViewModel.java")).s("Error updating components");
        this.a.b.i((Object) false);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
        this.a.b.i((Object) true);
    }
}
