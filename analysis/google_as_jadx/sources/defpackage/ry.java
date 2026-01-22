package defpackage;
/* compiled from: PG */
/* renamed from: ry  reason: default package */
/* loaded from: classes.dex */
public final class ry extends sc {
    public ry(ri riVar) {
        super(riVar);
    }

    private final void g(ru ruVar) {
        this.h.j.add(ruVar);
        ruVar.k.add(this.h);
    }

    @Override // defpackage.sc
    public final void b() {
        ri riVar = this.d;
        if (riVar instanceof rf) {
            ru ruVar = this.h;
            ruVar.b = true;
            rf rfVar = (rf) riVar;
            int i = rfVar.a;
            boolean z = rfVar.b;
            int i2 = 0;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ruVar.l = 7;
                            while (i2 < rfVar.as) {
                                ri riVar2 = rfVar.ar[i2];
                                if (z || riVar2.ah != 8) {
                                    ru ruVar2 = riVar2.i.i;
                                    ruVar2.j.add(this.h);
                                    this.h.k.add(ruVar2);
                                }
                                i2++;
                            }
                            g(this.d.i.h);
                            g(this.d.i.i);
                            return;
                        }
                        return;
                    }
                    ruVar.l = 6;
                    while (i2 < rfVar.as) {
                        ri riVar3 = rfVar.ar[i2];
                        if (z || riVar3.ah != 8) {
                            ru ruVar3 = riVar3.i.h;
                            ruVar3.j.add(this.h);
                            this.h.k.add(ruVar3);
                        }
                        i2++;
                    }
                    g(this.d.i.h);
                    g(this.d.i.i);
                    return;
                }
                ruVar.l = 5;
                while (i2 < rfVar.as) {
                    ri riVar4 = rfVar.ar[i2];
                    if (z || riVar4.ah != 8) {
                        ru ruVar4 = riVar4.h.i;
                        ruVar4.j.add(this.h);
                        this.h.k.add(ruVar4);
                    }
                    i2++;
                }
                g(this.d.h.h);
                g(this.d.h.i);
                return;
            }
            ruVar.l = 4;
            while (i2 < rfVar.as) {
                ri riVar5 = rfVar.ar[i2];
                if (z || riVar5.ah != 8) {
                    ru ruVar5 = riVar5.h.h;
                    ruVar5.j.add(this.h);
                    this.h.k.add(ruVar5);
                }
                i2++;
            }
            g(this.d.h.h);
            g(this.d.h.i);
        }
    }

    @Override // defpackage.sc
    public final void c() {
        ri riVar = this.d;
        if (riVar instanceof rf) {
            int i = ((rf) riVar).a;
            if (i != 0 && i != 1) {
                riVar.aa = this.h.f;
            } else {
                riVar.Z = this.h.f;
            }
        }
    }

    @Override // defpackage.sc
    public final void d() {
        this.l = null;
        this.h.b();
    }

    @Override // defpackage.sc
    public final boolean e() {
        return false;
    }

    @Override // defpackage.sc, defpackage.rs
    public final void f() {
        rf rfVar = (rf) this.d;
        int i = rfVar.a;
        int i2 = 0;
        int i3 = -1;
        for (ru ruVar : this.h.k) {
            int i4 = ruVar.f;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i != 0 && i != 2) {
            this.h.c(i2 + rfVar.c);
        } else {
            this.h.c(i3 + rfVar.c);
        }
    }
}
