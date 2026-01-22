package q0;

import java.util.ArrayList;
import java.util.Iterator;
import p0.e;
/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: k  reason: collision with root package name */
    ArrayList<m> f12720k;

    /* renamed from: l  reason: collision with root package name */
    private int f12721l;

    public c(p0.e eVar, int i10) {
        super(eVar);
        this.f12720k = new ArrayList<>();
        this.f12762f = i10;
        q();
    }

    private void q() {
        p0.e eVar;
        p0.e eVar2 = this.f12758b;
        do {
            eVar = eVar2;
            eVar2 = eVar2.H(this.f12762f);
        } while (eVar2 != null);
        this.f12758b = eVar;
        this.f12720k.add(eVar.J(this.f12762f));
        p0.e F = eVar.F(this.f12762f);
        while (F != null) {
            this.f12720k.add(F.J(this.f12762f));
            F = F.F(this.f12762f);
        }
        Iterator<m> it = this.f12720k.iterator();
        while (it.hasNext()) {
            m next = it.next();
            int i10 = this.f12762f;
            if (i10 == 0) {
                next.f12758b.f12427c = this;
            } else if (i10 == 1) {
                next.f12758b.f12429d = this;
            }
        }
        if ((this.f12762f == 0 && ((p0.f) this.f12758b.G()).a1()) && this.f12720k.size() > 1) {
            ArrayList<m> arrayList = this.f12720k;
            this.f12758b = arrayList.get(arrayList.size() - 1).f12758b;
        }
        this.f12721l = this.f12762f == 0 ? this.f12758b.x() : this.f12758b.L();
    }

    private p0.e r() {
        for (int i10 = 0; i10 < this.f12720k.size(); i10++) {
            m mVar = this.f12720k.get(i10);
            if (mVar.f12758b.O() != 8) {
                return mVar.f12758b;
            }
        }
        return null;
    }

    private p0.e s() {
        for (int size = this.f12720k.size() - 1; size >= 0; size--) {
            m mVar = this.f12720k.get(size);
            if (mVar.f12758b.O() != 8) {
                return mVar.f12758b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a0, code lost:
        if (r1 != r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01c6, code lost:
        if (r1 != r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01c8, code lost:
        r13 = r13 + 1;
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01cb, code lost:
        r9.f12761e.d(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x03eb, code lost:
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    @Override // q0.m, q0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        boolean z9;
        int i15;
        int i16;
        int i17;
        boolean z10;
        int i18;
        int i19;
        float f11;
        int i20;
        int max;
        int i21;
        int i22;
        if (this.f12764h.f12740j && this.f12765i.f12740j) {
            p0.e G = this.f12758b.G();
            boolean a12 = (G == null || !(G instanceof p0.f)) ? false : ((p0.f) G).a1();
            int i23 = this.f12765i.f12737g - this.f12764h.f12737g;
            int size = this.f12720k.size();
            int i24 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i24 >= size) {
                    i24 = -1;
                    break;
                } else if (this.f12720k.get(i24).f12758b.O() != 8) {
                    break;
                } else {
                    i24++;
                }
            }
            int i25 = size - 1;
            int i26 = i25;
            while (true) {
                if (i26 < 0) {
                    break;
                }
                if (this.f12720k.get(i26).f12758b.O() != 8) {
                    i10 = i26;
                    break;
                }
                i26--;
            }
            int i27 = 0;
            while (i27 < 2) {
                int i28 = 0;
                i13 = 0;
                i14 = 0;
                int i29 = 0;
                f10 = 0.0f;
                while (i28 < size) {
                    m mVar = this.f12720k.get(i28);
                    if (mVar.f12758b.O() != i11) {
                        i29++;
                        if (i28 > 0 && i28 >= i24) {
                            i13 += mVar.f12764h.f12736f;
                        }
                        g gVar = mVar.f12761e;
                        int i30 = gVar.f12737g;
                        boolean z11 = mVar.f12760d != e.b.MATCH_CONSTRAINT;
                        if (z11) {
                            int i31 = this.f12762f;
                            if (i31 == 0 && !mVar.f12758b.f12431e.f12761e.f12740j) {
                                return;
                            }
                            if (i31 == 1 && !mVar.f12758b.f12433f.f12761e.f12740j) {
                                return;
                            }
                            i21 = i30;
                        } else {
                            i21 = i30;
                            if (mVar.f12757a == 1 && i27 == 0) {
                                i22 = gVar.f12743m;
                                i14++;
                            } else if (gVar.f12740j) {
                                i22 = i21;
                            }
                            z11 = true;
                            if (z11) {
                                i14++;
                                float f12 = mVar.f12758b.f12456q0[this.f12762f];
                                if (f12 >= 0.0f) {
                                    f10 += f12;
                                }
                            } else {
                                i13 += i22;
                            }
                            if (i28 < i25 && i28 < i10) {
                                i13 += -mVar.f12765i.f12736f;
                            }
                        }
                        i22 = i21;
                        if (z11) {
                        }
                        if (i28 < i25) {
                            i13 += -mVar.f12765i.f12736f;
                        }
                    }
                    i28++;
                    i11 = 8;
                }
                if (i13 < i23 || i14 == 0) {
                    i12 = i29;
                    break;
                } else {
                    i27++;
                    i11 = 8;
                }
            }
            i12 = 0;
            i13 = 0;
            i14 = 0;
            f10 = 0.0f;
            int i32 = this.f12764h.f12737g;
            if (a12) {
                i32 = this.f12765i.f12737g;
            }
            if (i13 > i23) {
                int i33 = (int) (((i13 - i23) / 2.0f) + 0.5f);
                i32 = a12 ? i32 + i33 : i32 - i33;
            }
            if (i14 > 0) {
                float f13 = i23 - i13;
                int i34 = (int) ((f13 / i14) + 0.5f);
                int i35 = 0;
                int i36 = 0;
                while (i35 < size) {
                    m mVar2 = this.f12720k.get(i35);
                    int i37 = i34;
                    int i38 = i13;
                    if (mVar2.f12758b.O() != 8 && mVar2.f12760d == e.b.MATCH_CONSTRAINT) {
                        g gVar2 = mVar2.f12761e;
                        if (!gVar2.f12740j) {
                            if (f10 > 0.0f) {
                                i19 = i32;
                                i20 = (int) (((mVar2.f12758b.f12456q0[this.f12762f] * f13) / f10) + 0.5f);
                            } else {
                                i19 = i32;
                                i20 = i37;
                            }
                            if (this.f12762f == 0) {
                                p0.e eVar = mVar2.f12758b;
                                f11 = f13;
                                int i39 = eVar.f12453p;
                                z10 = a12;
                                i18 = i12;
                                max = Math.max(eVar.f12451o, mVar2.f12757a == 1 ? Math.min(i20, gVar2.f12743m) : i20);
                                if (i39 > 0) {
                                    max = Math.min(i39, max);
                                }
                            } else {
                                z10 = a12;
                                i18 = i12;
                                f11 = f13;
                                p0.e eVar2 = mVar2.f12758b;
                                int i40 = eVar2.f12459s;
                                max = Math.max(eVar2.f12457r, mVar2.f12757a == 1 ? Math.min(i20, gVar2.f12743m) : i20);
                                if (i40 > 0) {
                                    max = Math.min(i40, max);
                                }
                            }
                        }
                    }
                    z10 = a12;
                    i18 = i12;
                    i19 = i32;
                    f11 = f13;
                    i35++;
                    i34 = i37;
                    i13 = i38;
                    i32 = i19;
                    f13 = f11;
                    a12 = z10;
                    i12 = i18;
                }
                z9 = a12;
                i15 = i12;
                i16 = i32;
                int i41 = i13;
                if (i36 > 0) {
                    i14 -= i36;
                    int i42 = 0;
                    for (int i43 = 0; i43 < size; i43++) {
                        m mVar3 = this.f12720k.get(i43);
                        if (mVar3.f12758b.O() != 8) {
                            if (i43 > 0 && i43 >= i24) {
                                i42 += mVar3.f12764h.f12736f;
                            }
                            i42 += mVar3.f12761e.f12737g;
                            if (i43 < i25 && i43 < i10) {
                                i42 += -mVar3.f12765i.f12736f;
                            }
                        }
                    }
                    i13 = i42;
                } else {
                    i13 = i41;
                }
                i17 = 2;
                if (this.f12721l == 2 && i36 == 0) {
                    this.f12721l = 0;
                }
            } else {
                z9 = a12;
                i15 = i12;
                i16 = i32;
                i17 = 2;
            }
            if (i13 > i23) {
                this.f12721l = i17;
            }
            if (i15 > 0 && i14 == 0 && i24 == i10) {
                this.f12721l = i17;
            }
            int i44 = this.f12721l;
            int i45 = i15;
            if (i44 == 1) {
                int i46 = i45 > 1 ? (i23 - i13) / (i45 - 1) : i45 == 1 ? (i23 - i13) / 2 : 0;
                if (i14 > 0) {
                    i46 = 0;
                }
                int i47 = i16;
                for (int i48 = 0; i48 < size; i48++) {
                    m mVar4 = this.f12720k.get(z9 ? size - (i48 + 1) : i48);
                    if (mVar4.f12758b.O() == 8) {
                        mVar4.f12764h.d(i47);
                        mVar4.f12765i.d(i47);
                    } else {
                        if (i48 > 0) {
                            i47 = z9 ? i47 - i46 : i47 + i46;
                        }
                        if (i48 > 0 && i48 >= i24) {
                            int i49 = mVar4.f12764h.f12736f;
                            i47 = z9 ? i47 - i49 : i47 + i49;
                        }
                        (z9 ? mVar4.f12765i : mVar4.f12764h).d(i47);
                        g gVar3 = mVar4.f12761e;
                        int i50 = gVar3.f12737g;
                        if (mVar4.f12760d == e.b.MATCH_CONSTRAINT && mVar4.f12757a == 1) {
                            i50 = gVar3.f12743m;
                        }
                        i47 = z9 ? i47 - i50 : i47 + i50;
                        (z9 ? mVar4.f12764h : mVar4.f12765i).d(i47);
                        mVar4.f12763g = true;
                        if (i48 < i25 && i48 < i10) {
                            int i51 = -mVar4.f12765i.f12736f;
                            i47 = z9 ? i47 - i51 : i47 + i51;
                        }
                    }
                }
            } else if (i44 == 0) {
                int i52 = (i23 - i13) / (i45 + 1);
                if (i14 > 0) {
                    i52 = 0;
                }
                int i53 = i16;
                for (int i54 = 0; i54 < size; i54++) {
                    m mVar5 = this.f12720k.get(z9 ? size - (i54 + 1) : i54);
                    if (mVar5.f12758b.O() == 8) {
                        mVar5.f12764h.d(i53);
                        mVar5.f12765i.d(i53);
                    } else {
                        int i55 = z9 ? i53 - i52 : i53 + i52;
                        if (i54 > 0 && i54 >= i24) {
                            int i56 = mVar5.f12764h.f12736f;
                            i55 = z9 ? i55 - i56 : i55 + i56;
                        }
                        (z9 ? mVar5.f12765i : mVar5.f12764h).d(i55);
                        g gVar4 = mVar5.f12761e;
                        int i57 = gVar4.f12737g;
                        if (mVar5.f12760d == e.b.MATCH_CONSTRAINT && mVar5.f12757a == 1) {
                            i57 = Math.min(i57, gVar4.f12743m);
                        }
                        i53 = z9 ? i55 - i57 : i55 + i57;
                        (z9 ? mVar5.f12764h : mVar5.f12765i).d(i53);
                        if (i54 < i25 && i54 < i10) {
                            int i58 = -mVar5.f12765i.f12736f;
                            i53 = z9 ? i53 - i58 : i53 + i58;
                        }
                    }
                }
            } else if (i44 == 2) {
                float w9 = this.f12762f == 0 ? this.f12758b.w() : this.f12758b.K();
                if (z9) {
                    w9 = 1.0f - w9;
                }
                int i59 = (((int) ((((float) (i23 - i13)) * w9) + 0.5f)) < 0 || i14 > 0) ? 0 : 0;
                int i60 = z9 ? i16 - i59 : i16 + i59;
                for (int i61 = 0; i61 < size; i61++) {
                    m mVar6 = this.f12720k.get(z9 ? size - (i61 + 1) : i61);
                    if (mVar6.f12758b.O() == 8) {
                        mVar6.f12764h.d(i60);
                        mVar6.f12765i.d(i60);
                    } else {
                        if (i61 > 0 && i61 >= i24) {
                            int i62 = mVar6.f12764h.f12736f;
                            i60 = z9 ? i60 - i62 : i60 + i62;
                        }
                        (z9 ? mVar6.f12765i : mVar6.f12764h).d(i60);
                        g gVar5 = mVar6.f12761e;
                        int i63 = gVar5.f12737g;
                        if (mVar6.f12760d == e.b.MATCH_CONSTRAINT && mVar6.f12757a == 1) {
                            i63 = gVar5.f12743m;
                        }
                        i60 += i63;
                        (z9 ? mVar6.f12764h : mVar6.f12765i).d(i60);
                        if (i61 < i25 && i61 < i10) {
                            int i64 = -mVar6.f12765i.f12736f;
                            i60 = z9 ? i60 - i64 : i60 + i64;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
        b(r5.f12765i, r1, -r0);
     */
    @Override // q0.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        f i10;
        int c10;
        Iterator<m> it = this.f12720k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f12720k.size();
        if (size < 1) {
            return;
        }
        p0.e eVar = this.f12720k.get(0).f12758b;
        p0.e eVar2 = this.f12720k.get(size - 1).f12758b;
        if (this.f12762f == 0) {
            p0.d dVar = eVar.B;
            p0.d dVar2 = eVar2.D;
            f i11 = i(dVar, 0);
            int c11 = dVar.c();
            p0.e r9 = r();
            if (r9 != null) {
                c11 = r9.B.c();
            }
            if (i11 != null) {
                b(this.f12764h, i11, c11);
            }
            i10 = i(dVar2, 0);
            c10 = dVar2.c();
            p0.e s9 = s();
            if (s9 != null) {
                c10 = s9.D.c();
            }
        } else {
            p0.d dVar3 = eVar.C;
            p0.d dVar4 = eVar2.E;
            f i12 = i(dVar3, 1);
            int c12 = dVar3.c();
            p0.e r10 = r();
            if (r10 != null) {
                c12 = r10.C.c();
            }
            if (i12 != null) {
                b(this.f12764h, i12, c12);
            }
            i10 = i(dVar4, 1);
            c10 = dVar4.c();
            p0.e s10 = s();
            if (s10 != null) {
                c10 = s10.E.c();
            }
        }
        this.f12764h.f12731a = this;
        this.f12765i.f12731a = this;
    }

    @Override // q0.m
    public void e() {
        for (int i10 = 0; i10 < this.f12720k.size(); i10++) {
            this.f12720k.get(i10).e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void f() {
        this.f12759c = null;
        Iterator<m> it = this.f12720k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // q0.m
    public long j() {
        int size = this.f12720k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = this.f12720k.get(i10);
            j10 = j10 + mVar.f12764h.f12736f + mVar.j() + mVar.f12765i.f12736f;
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public boolean m() {
        int size = this.f12720k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f12720k.get(i10).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        Iterator<m> it;
        StringBuilder sb = new StringBuilder();
        sb.append("ChainRun ");
        sb.append(this.f12762f == 0 ? "horizontal : " : "vertical : ");
        String sb2 = sb.toString();
        while (this.f12720k.iterator().hasNext()) {
            sb2 = ((sb2 + "<") + it.next()) + "> ";
        }
        return sb2;
    }
}
