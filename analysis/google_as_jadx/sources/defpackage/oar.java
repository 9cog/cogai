package defpackage;
/* compiled from: PG */
/* renamed from: oar  reason: default package */
/* loaded from: classes.dex */
public final class oar extends oaq {
    public int a;
    public boolean b;
    private final nfz c;
    private boolean d;
    private boolean e;

    public oar() {
        throw null;
    }

    public final void a() {
        this.c.a("Client cancelled.", null);
    }

    @Override // defpackage.obe
    public final void b() {
        this.c.b();
        this.e = true;
    }

    @Override // defpackage.obe
    public final void c(Throwable th) {
        this.c.a("Cancelled by client with StreamObserver.onError()", th);
        this.d = true;
    }

    @Override // defpackage.obe
    public final void d(Object obj) {
        hgz.an(!this.d, "Stream was terminated by error, no further calls are allowed");
        hgz.an(!this.e, "Stream is already completed, no further calls are allowed");
        this.c.d(obj);
    }

    public final void e() {
        this.c.c(1);
    }

    public oar(nfz nfzVar) {
        this.a = 1;
        this.b = true;
        this.d = false;
        this.e = false;
        this.c = nfzVar;
    }
}
