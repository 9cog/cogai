package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fbm  reason: default package */
/* loaded from: classes.dex */
public final class fbm implements hel {
    final /* synthetic */ fbo a;

    public fbm(fbo fboVar) {
        this.a = fboVar;
    }

    @Override // defpackage.hel
    public final /* bridge */ /* synthetic */ void m(Object obj, Object obj2) {
        gaa gaaVar = (gaa) obj;
        if (gaaVar.b != ((gaa) obj2).b) {
            fbo fboVar = this.a;
            fboVar.b.execute(new fbl(this, gaaVar, 0));
        }
    }
}
