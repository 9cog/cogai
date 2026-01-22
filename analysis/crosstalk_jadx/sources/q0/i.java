package q0;

import q0.f;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends m {
    public i(p0.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f12764h.f12741k.add(fVar);
        fVar.f12742l.add(this.f12764h);
    }

    @Override // q0.m, q0.d
    public void a(d dVar) {
        p0.a aVar = (p0.a) this.f12758b;
        int L0 = aVar.L0();
        int i10 = 0;
        int i11 = -1;
        for (f fVar : this.f12764h.f12742l) {
            int i12 = fVar.f12737g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (L0 == 0 || L0 == 2) {
            this.f12764h.d(i11 + aVar.M0());
        } else {
            this.f12764h.d(i10 + aVar.M0());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void d() {
        m mVar;
        p0.e eVar = this.f12758b;
        if (eVar instanceof p0.a) {
            this.f12764h.f12732b = true;
            p0.a aVar = (p0.a) eVar;
            int L0 = aVar.L0();
            boolean K0 = aVar.K0();
            int i10 = 0;
            if (L0 == 0) {
                this.f12764h.f12735e = f.a.LEFT;
                while (i10 < aVar.f12509x0) {
                    p0.e eVar2 = aVar.f12508w0[i10];
                    if (K0 || eVar2.O() != 8) {
                        f fVar = eVar2.f12431e.f12764h;
                        fVar.f12741k.add(this.f12764h);
                        this.f12764h.f12742l.add(fVar);
                    }
                    i10++;
                }
            } else if (L0 != 1) {
                if (L0 == 2) {
                    this.f12764h.f12735e = f.a.TOP;
                    while (i10 < aVar.f12509x0) {
                        p0.e eVar3 = aVar.f12508w0[i10];
                        if (K0 || eVar3.O() != 8) {
                            f fVar2 = eVar3.f12433f.f12764h;
                            fVar2.f12741k.add(this.f12764h);
                            this.f12764h.f12742l.add(fVar2);
                        }
                        i10++;
                    }
                } else if (L0 != 3) {
                    return;
                } else {
                    this.f12764h.f12735e = f.a.BOTTOM;
                    while (i10 < aVar.f12509x0) {
                        p0.e eVar4 = aVar.f12508w0[i10];
                        if (K0 || eVar4.O() != 8) {
                            f fVar3 = eVar4.f12433f.f12765i;
                            fVar3.f12741k.add(this.f12764h);
                            this.f12764h.f12742l.add(fVar3);
                        }
                        i10++;
                    }
                }
                q(this.f12758b.f12433f.f12764h);
                mVar = this.f12758b.f12433f;
                q(mVar.f12765i);
            } else {
                this.f12764h.f12735e = f.a.RIGHT;
                while (i10 < aVar.f12509x0) {
                    p0.e eVar5 = aVar.f12508w0[i10];
                    if (K0 || eVar5.O() != 8) {
                        f fVar4 = eVar5.f12431e.f12765i;
                        fVar4.f12741k.add(this.f12764h);
                        this.f12764h.f12742l.add(fVar4);
                    }
                    i10++;
                }
            }
            q(this.f12758b.f12431e.f12764h);
            mVar = this.f12758b.f12431e;
            q(mVar.f12765i);
        }
    }

    @Override // q0.m
    public void e() {
        p0.e eVar = this.f12758b;
        if (eVar instanceof p0.a) {
            int L0 = ((p0.a) eVar).L0();
            if (L0 == 0 || L0 == 1) {
                this.f12758b.F0(this.f12764h.f12737g);
            } else {
                this.f12758b.G0(this.f12764h.f12737g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void f() {
        this.f12759c = null;
        this.f12764h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public boolean m() {
        return false;
    }
}
