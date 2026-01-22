package defpackage;
/* compiled from: PG */
/* renamed from: nwy  reason: default package */
/* loaded from: classes.dex */
final class nwy implements Runnable {
    final /* synthetic */ nwz a;

    public nwy(nwz nwzVar) {
        this.a = nwzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.p(nkf.c.f("Handshake timeout exceeded"));
    }
}
