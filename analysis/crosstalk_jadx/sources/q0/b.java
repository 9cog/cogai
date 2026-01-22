package q0;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;
import p0.d;
import p0.e;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<p0.e> f12707a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private a f12708b = new a();

    /* renamed from: c  reason: collision with root package name */
    private p0.f f12709c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public e.b f12710a;

        /* renamed from: b  reason: collision with root package name */
        public e.b f12711b;

        /* renamed from: c  reason: collision with root package name */
        public int f12712c;

        /* renamed from: d  reason: collision with root package name */
        public int f12713d;

        /* renamed from: e  reason: collision with root package name */
        public int f12714e;

        /* renamed from: f  reason: collision with root package name */
        public int f12715f;

        /* renamed from: g  reason: collision with root package name */
        public int f12716g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f12717h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f12718i;

        /* renamed from: j  reason: collision with root package name */
        public boolean f12719j;
    }

    /* renamed from: q0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0196b {
        void a();

        void b(p0.e eVar, a aVar);
    }

    public b(p0.f fVar) {
        this.f12709c = fVar;
    }

    private boolean a(InterfaceC0196b interfaceC0196b, p0.e eVar, boolean z9) {
        this.f12708b.f12710a = eVar.y();
        this.f12708b.f12711b = eVar.M();
        this.f12708b.f12712c = eVar.P();
        this.f12708b.f12713d = eVar.v();
        a aVar = this.f12708b;
        aVar.f12718i = false;
        aVar.f12719j = z9;
        e.b bVar = aVar.f12710a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f12711b == bVar2;
        boolean z12 = z10 && eVar.Q > 0.0f;
        boolean z13 = z11 && eVar.Q > 0.0f;
        if (z12 && eVar.f12449n[0] == 4) {
            aVar.f12710a = e.b.FIXED;
        }
        if (z13 && eVar.f12449n[1] == 4) {
            aVar.f12711b = e.b.FIXED;
        }
        interfaceC0196b.b(eVar, aVar);
        eVar.E0(this.f12708b.f12714e);
        eVar.h0(this.f12708b.f12715f);
        eVar.g0(this.f12708b.f12717h);
        eVar.b0(this.f12708b.f12716g);
        a aVar2 = this.f12708b;
        aVar2.f12719j = false;
        return aVar2.f12718i;
    }

    private void b(p0.f fVar) {
        int size = fVar.f12513w0.size();
        InterfaceC0196b U0 = fVar.U0();
        for (int i10 = 0; i10 < size; i10++) {
            p0.e eVar = fVar.f12513w0.get(i10);
            if (!(eVar instanceof p0.h) && (!eVar.f12431e.f12761e.f12740j || !eVar.f12433f.f12761e.f12740j)) {
                e.b s9 = eVar.s(0);
                boolean z9 = true;
                e.b s10 = eVar.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (!((s9 != bVar || eVar.f12445l == 1 || s10 != bVar || eVar.f12447m == 1) ? false : false)) {
                    a(U0, eVar, false);
                }
            }
        }
        U0.a();
    }

    private void c(p0.f fVar, String str, int i10, int i11) {
        int E = fVar.E();
        int D = fVar.D();
        fVar.u0(0);
        fVar.t0(0);
        fVar.E0(i10);
        fVar.h0(i11);
        fVar.u0(E);
        fVar.t0(D);
        this.f12709c.K0();
    }

    public long d(p0.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean z9;
        int i19;
        boolean z10;
        boolean z11;
        int i20;
        int i21;
        InterfaceC0196b interfaceC0196b;
        int i22;
        boolean z12;
        boolean z13;
        int i23;
        InterfaceC0196b U0 = fVar.U0();
        int size = fVar.f12513w0.size();
        int P = fVar.P();
        int v9 = fVar.v();
        boolean b10 = p0.k.b(i10, RecognitionOptions.ITF);
        boolean z14 = b10 || p0.k.b(i10, 64);
        if (z14) {
            for (int i24 = 0; i24 < size; i24++) {
                p0.e eVar = fVar.f12513w0.get(i24);
                e.b y9 = eVar.y();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z15 = (y9 == bVar) && (eVar.M() == bVar) && eVar.t() > 0.0f;
                if ((eVar.V() && z15) || ((eVar.X() && z15) || (eVar instanceof p0.l) || eVar.V() || eVar.X())) {
                    z14 = false;
                    break;
                }
            }
        }
        if (z14) {
            boolean z16 = o0.d.f12208r;
        }
        if (z14 && ((i13 == 1073741824 && i15 == 1073741824) || b10)) {
            int min = Math.min(fVar.C(), i14);
            int min2 = Math.min(fVar.B(), i16);
            if (i13 == 1073741824 && fVar.P() != min) {
                fVar.E0(min);
                fVar.X0();
            }
            if (i15 == 1073741824 && fVar.v() != min2) {
                fVar.h0(min2);
                fVar.X0();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                z9 = fVar.R0(b10);
                i19 = 2;
            } else {
                boolean S0 = fVar.S0(b10);
                if (i13 == 1073741824) {
                    z13 = S0 & fVar.T0(b10, 0);
                    i23 = 1;
                } else {
                    z13 = S0;
                    i23 = 0;
                }
                if (i15 == 1073741824) {
                    boolean T0 = fVar.T0(b10, 1) & z13;
                    i19 = i23 + 1;
                    z9 = T0;
                } else {
                    i19 = i23;
                    z9 = z13;
                }
            }
            if (z9) {
                fVar.I0(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            z9 = false;
            i19 = 0;
        }
        if (z9 && i19 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int V0 = fVar.V0();
        int size2 = this.f12707a.size();
        if (size > 0) {
            c(fVar, "First pass", P, v9);
        }
        if (size2 > 0) {
            e.b y10 = fVar.y();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z17 = y10 == bVar2;
            boolean z18 = fVar.M() == bVar2;
            int max = Math.max(fVar.P(), this.f12709c.E());
            int max2 = Math.max(fVar.v(), this.f12709c.D());
            int i25 = 0;
            boolean z19 = false;
            while (i25 < size2) {
                p0.e eVar2 = this.f12707a.get(i25);
                if (eVar2 instanceof p0.l) {
                    int P2 = eVar2.P();
                    int v10 = eVar2.v();
                    i22 = V0;
                    boolean a10 = z19 | a(U0, eVar2, true);
                    int P3 = eVar2.P();
                    int v11 = eVar2.v();
                    if (P3 != P2) {
                        eVar2.E0(P3);
                        if (z17 && eVar2.I() > max) {
                            max = Math.max(max, eVar2.I() + eVar2.m(d.b.RIGHT).c());
                        }
                        z12 = true;
                    } else {
                        z12 = a10;
                    }
                    if (v11 != v10) {
                        eVar2.h0(v11);
                        if (z18 && eVar2.p() > max2) {
                            max2 = Math.max(max2, eVar2.p() + eVar2.m(d.b.BOTTOM).c());
                        }
                        z12 = true;
                    }
                    z19 = z12 | ((p0.l) eVar2).V0();
                } else {
                    i22 = V0;
                }
                i25++;
                V0 = i22;
            }
            int i26 = V0;
            int i27 = 0;
            while (i27 < 2) {
                int i28 = 0;
                while (i28 < size2) {
                    p0.e eVar3 = this.f12707a.get(i28);
                    if (((eVar3 instanceof p0.i) && !(eVar3 instanceof p0.l)) || (eVar3 instanceof p0.h) || eVar3.O() == 8 || ((eVar3.f12431e.f12761e.f12740j && eVar3.f12433f.f12761e.f12740j) || (eVar3 instanceof p0.l))) {
                        i21 = i27;
                        i20 = size2;
                        interfaceC0196b = U0;
                    } else {
                        int P4 = eVar3.P();
                        int v12 = eVar3.v();
                        i20 = size2;
                        int n10 = eVar3.n();
                        i21 = i27;
                        z19 |= a(U0, eVar3, true);
                        int P5 = eVar3.P();
                        interfaceC0196b = U0;
                        int v13 = eVar3.v();
                        if (P5 != P4) {
                            eVar3.E0(P5);
                            if (z17 && eVar3.I() > max) {
                                max = Math.max(max, eVar3.I() + eVar3.m(d.b.RIGHT).c());
                            }
                            z19 = true;
                        }
                        if (v13 != v12) {
                            eVar3.h0(v13);
                            if (z18 && eVar3.p() > max2) {
                                max2 = Math.max(max2, eVar3.p() + eVar3.m(d.b.BOTTOM).c());
                            }
                            z19 = true;
                        }
                        if (eVar3.S() && n10 != eVar3.n()) {
                            z19 = true;
                        }
                    }
                    i28++;
                    size2 = i20;
                    U0 = interfaceC0196b;
                    i27 = i21;
                }
                int i29 = i27;
                int i30 = size2;
                InterfaceC0196b interfaceC0196b2 = U0;
                if (z19) {
                    c(fVar, "intermediate pass", P, v9);
                    z19 = false;
                }
                i27 = i29 + 1;
                size2 = i30;
                U0 = interfaceC0196b2;
            }
            if (z19) {
                c(fVar, "2nd pass", P, v9);
                if (fVar.P() < max) {
                    fVar.E0(max);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (fVar.v() < max2) {
                    fVar.h0(max2);
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (z11) {
                    c(fVar, "3rd pass", P, v9);
                }
            }
            V0 = i26;
        }
        fVar.g1(V0);
        return 0L;
    }

    public void e(p0.f fVar) {
        int i10;
        this.f12707a.clear();
        int size = fVar.f12513w0.size();
        while (i10 < size) {
            p0.e eVar = fVar.f12513w0.get(i10);
            e.b y9 = eVar.y();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (y9 != bVar) {
                e.b y10 = eVar.y();
                e.b bVar2 = e.b.MATCH_PARENT;
                i10 = (y10 == bVar2 || eVar.M() == bVar || eVar.M() == bVar2) ? 0 : i10 + 1;
            }
            this.f12707a.add(eVar);
        }
        fVar.X0();
    }
}
