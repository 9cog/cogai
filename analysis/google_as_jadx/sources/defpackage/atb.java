package defpackage;
/* compiled from: PG */
/* renamed from: atb  reason: default package */
/* loaded from: classes.dex */
final class atb implements Runnable {
    final /* synthetic */ awp a;
    final /* synthetic */ atc b;

    public atb(atc atcVar, awp awpVar) {
        this.b = atcVar;
        this.a = awpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        apt.b();
        int i = atc.d;
        awp awpVar = this.a;
        String str = awpVar.a;
        this.b.a.c(awpVar);
    }
}
