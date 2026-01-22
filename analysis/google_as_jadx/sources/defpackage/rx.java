package defpackage;
/* compiled from: PG */
/* renamed from: rx  reason: default package */
/* loaded from: classes.dex */
public final class rx extends sc {
    public rx(ri riVar) {
        super(riVar);
        riVar.h.d();
        riVar.i.d();
        this.f = ((rl) riVar).ar;
    }

    private final void g(ru ruVar) {
        this.h.j.add(ruVar);
        ruVar.k.add(this.h);
    }

    @Override // defpackage.sc
    public final void b() {
        ri riVar = this.d;
        rl rlVar = (rl) riVar;
        int i = rlVar.b;
        int i2 = rlVar.c;
        float f = rlVar.a;
        if (rlVar.ar == 1) {
            if (i != -1) {
                this.h.k.add(riVar.U.h.h);
                this.d.U.h.h.j.add(this.h);
                this.h.e = i;
            } else if (i2 != -1) {
                this.h.k.add(riVar.U.h.i);
                this.d.U.h.i.j.add(this.h);
                this.h.e = -i2;
            } else {
                ru ruVar = this.h;
                ruVar.b = true;
                ruVar.k.add(riVar.U.h.i);
                this.d.U.h.i.j.add(this.h);
            }
            g(this.d.h.h);
            g(this.d.h.i);
            return;
        }
        if (i != -1) {
            this.h.k.add(riVar.U.i.h);
            this.d.U.i.h.j.add(this.h);
            this.h.e = i;
        } else if (i2 != -1) {
            this.h.k.add(riVar.U.i.i);
            this.d.U.i.i.j.add(this.h);
            this.h.e = -i2;
        } else {
            ru ruVar2 = this.h;
            ruVar2.b = true;
            ruVar2.k.add(riVar.U.i.i);
            this.d.U.i.i.j.add(this.h);
        }
        g(this.d.i.h);
        g(this.d.i.i);
    }

    @Override // defpackage.sc
    public final void c() {
        ri riVar = this.d;
        if (((rl) riVar).ar == 1) {
            riVar.Z = this.h.f;
        } else {
            riVar.aa = this.h.f;
        }
    }

    @Override // defpackage.sc
    public final void d() {
        this.h.b();
    }

    @Override // defpackage.sc
    public final boolean e() {
        return false;
    }

    @Override // defpackage.sc, defpackage.rs
    public final void f() {
        ru ruVar = this.h;
        if (ruVar.c && !ruVar.i) {
            this.h.c((int) ((((ru) ruVar.k.get(0)).f * ((rl) this.d).a) + 0.5f));
        }
    }
}
