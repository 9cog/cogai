package q0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends m {
    public h(p0.e eVar) {
        super(eVar);
        eVar.f12431e.f();
        eVar.f12433f.f();
        this.f12762f = ((p0.h) eVar).K0();
    }

    private void q(f fVar) {
        this.f12764h.f12741k.add(fVar);
        fVar.f12742l.add(this.f12764h);
    }

    @Override // q0.m, q0.d
    public void a(d dVar) {
        f fVar = this.f12764h;
        if (fVar.f12733c && !fVar.f12740j) {
            this.f12764h.d((int) ((fVar.f12742l.get(0).f12737g * ((p0.h) this.f12758b).N0()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void d() {
        f fVar;
        m mVar;
        f fVar2;
        p0.h hVar = (p0.h) this.f12758b;
        int L0 = hVar.L0();
        int M0 = hVar.M0();
        hVar.N0();
        if (hVar.K0() == 1) {
            f fVar3 = this.f12764h;
            if (L0 != -1) {
                fVar3.f12742l.add(this.f12758b.N.f12431e.f12764h);
                this.f12758b.N.f12431e.f12764h.f12741k.add(this.f12764h);
                fVar2 = this.f12764h;
            } else if (M0 != -1) {
                fVar3.f12742l.add(this.f12758b.N.f12431e.f12765i);
                this.f12758b.N.f12431e.f12765i.f12741k.add(this.f12764h);
                fVar2 = this.f12764h;
                L0 = -M0;
            } else {
                fVar3.f12732b = true;
                fVar3.f12742l.add(this.f12758b.N.f12431e.f12765i);
                this.f12758b.N.f12431e.f12765i.f12741k.add(this.f12764h);
                q(this.f12758b.f12431e.f12764h);
                mVar = this.f12758b.f12431e;
            }
            fVar2.f12736f = L0;
            q(this.f12758b.f12431e.f12764h);
            mVar = this.f12758b.f12431e;
        } else {
            f fVar4 = this.f12764h;
            if (L0 != -1) {
                fVar4.f12742l.add(this.f12758b.N.f12433f.f12764h);
                this.f12758b.N.f12433f.f12764h.f12741k.add(this.f12764h);
                fVar = this.f12764h;
            } else if (M0 != -1) {
                fVar4.f12742l.add(this.f12758b.N.f12433f.f12765i);
                this.f12758b.N.f12433f.f12765i.f12741k.add(this.f12764h);
                fVar = this.f12764h;
                L0 = -M0;
            } else {
                fVar4.f12732b = true;
                fVar4.f12742l.add(this.f12758b.N.f12433f.f12765i);
                this.f12758b.N.f12433f.f12765i.f12741k.add(this.f12764h);
                q(this.f12758b.f12433f.f12764h);
                mVar = this.f12758b.f12433f;
            }
            fVar.f12736f = L0;
            q(this.f12758b.f12433f.f12764h);
            mVar = this.f12758b.f12433f;
        }
        q(mVar.f12765i);
    }

    @Override // q0.m
    public void e() {
        if (((p0.h) this.f12758b).K0() == 1) {
            this.f12758b.F0(this.f12764h.f12737g);
        } else {
            this.f12758b.G0(this.f12764h.f12737g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void f() {
        this.f12764h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public boolean m() {
        return false;
    }
}
