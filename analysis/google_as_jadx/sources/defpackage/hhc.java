package defpackage;
/* compiled from: PG */
/* renamed from: hhc  reason: default package */
/* loaded from: classes.dex */
final class hhc implements maa {
    final /* synthetic */ hgw a;

    public hhc(hgw hgwVar) {
        this.a = hgwVar;
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        oar oarVar = (oar) obj;
        if (oarVar != null) {
            ((lnz) ((lnz) hhe.a.c()).j("com/google/android/apps/miphone/astrea/pir/client/AstreaRemotePirDownloadClient$1", "onSuccess", 64, "AstreaRemotePirDownloadClient.java")).v("Cancelling download for url [%s]", this.a.c);
            oarVar.a();
        }
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
    }
}
