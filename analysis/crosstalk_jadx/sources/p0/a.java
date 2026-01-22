package p0;

import p0.e;
/* loaded from: classes.dex */
public class a extends j {

    /* renamed from: y0  reason: collision with root package name */
    private int f12390y0 = 0;

    /* renamed from: z0  reason: collision with root package name */
    private boolean f12391z0 = true;
    private int A0 = 0;

    public boolean K0() {
        return this.f12391z0;
    }

    public int L0() {
        return this.f12390y0;
    }

    public int M0() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N0() {
        for (int i10 = 0; i10 < this.f12509x0; i10++) {
            e eVar = this.f12508w0[i10];
            int i11 = this.f12390y0;
            if (i11 == 0 || i11 == 1) {
                eVar.o0(0, true);
            } else if (i11 == 2 || i11 == 3) {
                eVar.o0(1, true);
            }
        }
    }

    public void O0(boolean z9) {
        this.f12391z0 = z9;
    }

    public void P0(int i10) {
        this.f12390y0 = i10;
    }

    public void Q0(int i10) {
        this.A0 = i10;
    }

    @Override // p0.e
    public void f(o0.d dVar) {
        d[] dVarArr;
        boolean z9;
        o0.i iVar;
        d dVar2;
        int i10;
        int i11;
        int i12;
        d[] dVarArr2 = this.J;
        dVarArr2[0] = this.B;
        dVarArr2[2] = this.C;
        dVarArr2[1] = this.D;
        dVarArr2[3] = this.E;
        int i13 = 0;
        while (true) {
            dVarArr = this.J;
            if (i13 >= dVarArr.length) {
                break;
            }
            d dVar3 = dVarArr[i13];
            dVar3.f12420g = dVar.q(dVar3);
            i13++;
        }
        int i14 = this.f12390y0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        d dVar4 = dVarArr[i14];
        for (int i15 = 0; i15 < this.f12509x0; i15++) {
            e eVar = this.f12508w0[i15];
            if ((this.f12391z0 || eVar.g()) && ((((i11 = this.f12390y0) == 0 || i11 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.B.f12417d != null && eVar.D.f12417d != null) || (((i12 = this.f12390y0) == 2 || i12 == 3) && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.C.f12417d != null && eVar.E.f12417d != null))) {
                z9 = true;
                break;
            }
        }
        z9 = false;
        boolean z10 = this.B.i() || this.D.i();
        boolean z11 = this.C.i() || this.E.i();
        int i16 = !z9 && (((i10 = this.f12390y0) == 0 && z10) || ((i10 == 2 && z11) || ((i10 == 1 && z10) || (i10 == 3 && z11)))) ? 5 : 4;
        for (int i17 = 0; i17 < this.f12509x0; i17++) {
            e eVar2 = this.f12508w0[i17];
            if (this.f12391z0 || eVar2.g()) {
                o0.i q10 = dVar.q(eVar2.J[this.f12390y0]);
                d[] dVarArr3 = eVar2.J;
                int i18 = this.f12390y0;
                d dVar5 = dVarArr3[i18];
                dVar5.f12420g = q10;
                d dVar6 = dVar5.f12417d;
                int i19 = (dVar6 == null || dVar6.f12415b != this) ? 0 : dVar5.f12418e + 0;
                if (i18 == 0 || i18 == 2) {
                    dVar.i(dVar4.f12420g, q10, this.A0 - i19, z9);
                } else {
                    dVar.g(dVar4.f12420g, q10, this.A0 + i19, z9);
                }
                dVar.e(dVar4.f12420g, q10, this.A0 + i19, i16);
            }
        }
        int i20 = this.f12390y0;
        if (i20 == 0) {
            dVar.e(this.D.f12420g, this.B.f12420g, 0, 8);
            dVar.e(this.B.f12420g, this.N.D.f12420g, 0, 4);
            iVar = this.B.f12420g;
            dVar2 = this.N.B;
        } else if (i20 == 1) {
            dVar.e(this.B.f12420g, this.D.f12420g, 0, 8);
            dVar.e(this.B.f12420g, this.N.B.f12420g, 0, 4);
            iVar = this.B.f12420g;
            dVar2 = this.N.D;
        } else if (i20 == 2) {
            dVar.e(this.E.f12420g, this.C.f12420g, 0, 8);
            dVar.e(this.C.f12420g, this.N.E.f12420g, 0, 4);
            iVar = this.C.f12420g;
            dVar2 = this.N.C;
        } else if (i20 != 3) {
            return;
        } else {
            dVar.e(this.C.f12420g, this.E.f12420g, 0, 8);
            dVar.e(this.C.f12420g, this.N.C.f12420g, 0, 4);
            iVar = this.C.f12420g;
            dVar2 = this.N.E;
        }
        dVar.e(iVar, dVar2.f12420g, 0, 0);
    }

    @Override // p0.e
    public boolean g() {
        return true;
    }

    @Override // p0.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i10 = 0; i10 < this.f12509x0; i10++) {
            e eVar = this.f12508w0[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }
}
