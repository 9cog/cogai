package defpackage;
/* compiled from: PG */
/* renamed from: kxv  reason: default package */
/* loaded from: classes.dex */
public final class kxv implements aaq {
    final /* synthetic */ nzn a;
    private boolean b = false;

    public kxv(nzn nznVar) {
        this.a = nznVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, lab] */
    @Override // defpackage.aaq
    public final void a(abc abcVar) {
        ((kyb) this.a.c.a()).e((bd) this.a.a.a());
        if (!this.b) {
            abcVar.J().a(new kxw(this.a));
            this.b = true;
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, lab] */
    @Override // defpackage.aaq
    public final void c() {
        boolean z;
        kyb kybVar = (kyb) this.a.c.a();
        if (kybVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.am(z);
        int b = kybVar.a.b();
        while (true) {
            b--;
            if (b >= 0) {
                qb qbVar = kybVar.a;
                if (qbVar.a) {
                    qc.b(qbVar);
                }
                qbVar.c[b] = null;
            } else {
                kybVar.f = false;
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, lab] */
    @Override // defpackage.aaq
    public final void e() {
        ((kyb) this.a.c.a()).e((bd) this.a.a.a());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, lab] */
    @Override // defpackage.aaq
    public final void f() {
        kyb kybVar = (kyb) this.a.c.a();
        Object a = this.a.a.a();
        boolean z = true;
        hgz.aa(true);
        bd bdVar = kybVar.c;
        if (bdVar != null) {
            if (a != bdVar) {
                z = false;
            }
            hgz.am(z);
            kybVar.c = null;
            pu puVar = new pu((pv) kybVar.b);
            while (puVar.hasNext()) {
                ((kye) puVar.next()).c(null);
            }
        }
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.aaq
    public final /* synthetic */ void d() {
    }
}
