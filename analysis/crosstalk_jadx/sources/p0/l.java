package p0;

import p0.e;
import q0.b;
/* loaded from: classes.dex */
public class l extends j {

    /* renamed from: y0  reason: collision with root package name */
    private int f12511y0 = 0;

    /* renamed from: z0  reason: collision with root package name */
    private int f12512z0 = 0;
    private int A0 = 0;
    private int B0 = 0;
    private int C0 = 0;
    private int D0 = 0;
    private int E0 = 0;
    private int F0 = 0;
    private boolean G0 = false;
    private int H0 = 0;
    private int I0 = 0;
    protected b.a J0 = new b.a();
    b.InterfaceC0196b K0 = null;

    public void K0(boolean z9) {
        int i10 = this.C0;
        if (i10 > 0 || this.D0 > 0) {
            if (z9) {
                this.E0 = this.D0;
                this.F0 = i10;
                return;
            }
            this.E0 = i10;
            this.F0 = this.D0;
        }
    }

    public void L0() {
        for (int i10 = 0; i10 < this.f12509x0; i10++) {
            e eVar = this.f12508w0[i10];
            if (eVar != null) {
                eVar.q0(true);
            }
        }
    }

    public int M0() {
        return this.I0;
    }

    public int N0() {
        return this.H0;
    }

    public int O0() {
        return this.f12512z0;
    }

    public int P0() {
        return this.E0;
    }

    public int Q0() {
        return this.F0;
    }

    public int R0() {
        return this.f12511y0;
    }

    public void S0(int i10, int i11, int i12, int i13) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void T0(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        while (this.K0 == null && G() != null) {
            this.K0 = ((f) G()).U0();
        }
        b.a aVar = this.J0;
        aVar.f12710a = bVar;
        aVar.f12711b = bVar2;
        aVar.f12712c = i10;
        aVar.f12713d = i11;
        this.K0.b(eVar, aVar);
        eVar.E0(this.J0.f12714e);
        eVar.h0(this.J0.f12715f);
        eVar.g0(this.J0.f12717h);
        eVar.b0(this.J0.f12716g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean U0() {
        e eVar = this.N;
        b.InterfaceC0196b U0 = eVar != null ? ((f) eVar).U0() : null;
        if (U0 == null) {
            return false;
        }
        int i10 = 0;
        while (true) {
            boolean z9 = true;
            if (i10 >= this.f12509x0) {
                return true;
            }
            e eVar2 = this.f12508w0[i10];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b s9 = eVar2.s(0);
                e.b s10 = eVar2.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (!((s9 != bVar || eVar2.f12445l == 1 || s10 != bVar || eVar2.f12447m == 1) ? false : false)) {
                    if (s9 == bVar) {
                        s9 = e.b.WRAP_CONTENT;
                    }
                    if (s10 == bVar) {
                        s10 = e.b.WRAP_CONTENT;
                    }
                    b.a aVar = this.J0;
                    aVar.f12710a = s9;
                    aVar.f12711b = s10;
                    aVar.f12712c = eVar2.P();
                    this.J0.f12713d = eVar2.v();
                    U0.b(eVar2, this.J0);
                    eVar2.E0(this.J0.f12714e);
                    eVar2.h0(this.J0.f12715f);
                    eVar2.b0(this.J0.f12716g);
                }
            }
            i10++;
        }
    }

    public boolean V0() {
        return this.G0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void W0(boolean z9) {
        this.G0 = z9;
    }

    public void X0(int i10, int i11) {
        this.H0 = i10;
        this.I0 = i11;
    }

    public void Y0(int i10) {
        this.A0 = i10;
        this.f12511y0 = i10;
        this.B0 = i10;
        this.f12512z0 = i10;
        this.C0 = i10;
        this.D0 = i10;
    }

    public void Z0(int i10) {
        this.f12512z0 = i10;
    }

    public void a1(int i10) {
        this.D0 = i10;
    }

    public void b1(int i10) {
        this.A0 = i10;
        this.E0 = i10;
    }

    @Override // p0.j, p0.i
    public void c(f fVar) {
        L0();
    }

    public void c1(int i10) {
        this.B0 = i10;
        this.F0 = i10;
    }

    public void d1(int i10) {
        this.C0 = i10;
        this.E0 = i10;
        this.F0 = i10;
    }

    public void e1(int i10) {
        this.f12511y0 = i10;
    }
}
