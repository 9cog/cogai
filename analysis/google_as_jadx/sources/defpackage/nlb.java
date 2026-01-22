package defpackage;
/* compiled from: PG */
/* renamed from: nlb  reason: default package */
/* loaded from: classes.dex */
final class nlb implements nxe {
    public final nxe a;
    public boolean b = false;
    public int c = 0;
    private final Runnable d;

    public nlb(nxe nxeVar, Runnable runnable) {
        this.a = nxeVar;
        this.d = runnable;
    }

    @Override // defpackage.nxe
    public final nxi a(nxh nxhVar) {
        throw null;
    }

    public final Runnable b() {
        if (this.b && this.c == 0) {
            return this.d;
        }
        return null;
    }

    @Override // defpackage.nxe
    public final void c() {
        throw null;
    }
}
