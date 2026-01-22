package android.support.v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
/* compiled from: PG */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends kw implements lf {
    private int[] J;
    lw[] a;
    public kl b;
    kl c;
    private int i;
    private int j;
    private int k;
    private final jr l;
    private BitSet m;
    private boolean o;
    private boolean p;
    private lv q;
    public boolean d = false;
    boolean e = false;
    int f = -1;
    int g = Integer.MIN_VALUE;
    bpd h = new bpd();
    private int n = 2;
    private final Rect G = new Rect();
    private final lr H = new lr(this);
    private boolean I = true;
    private final Runnable K = new lq(this);

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.i = -1;
        kv av = av(context, attributeSet, i, i2);
        int i3 = av.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        N(null);
        if (i3 != this.j) {
            this.j = i3;
            kl klVar = this.b;
            this.b = this.c;
            this.c = klVar;
            aP();
        }
        int i4 = av.b;
        N(null);
        if (i4 != this.i) {
            this.h.e();
            aP();
            this.i = i4;
            this.m = new BitSet(i4);
            this.a = new lw[this.i];
            for (int i5 = 0; i5 < this.i; i5++) {
                this.a[i5] = new lw(this, i5);
            }
            aP();
        }
        H(av.c);
        this.l = new jr();
        this.b = kl.p(this, this.j);
        this.c = kl.p(this, 1 - this.j);
    }

    private final int P(int i) {
        boolean z;
        if (al() == 0) {
            if (!this.e) {
                return -1;
            }
            return 1;
        }
        if (i >= c()) {
            z = false;
        } else {
            z = true;
        }
        if (z != this.e) {
            return -1;
        }
        return 1;
    }

    private final int T(lh lhVar) {
        if (al() == 0) {
            return 0;
        }
        return kr.p(lhVar, this.b, r(!this.I), l(!this.I), this, this.I);
    }

    private final int U(lh lhVar) {
        if (al() == 0) {
            return 0;
        }
        return kr.q(lhVar, this.b, r(!this.I), l(!this.I), this, this.I, this.e);
    }

    private final int Y(lh lhVar) {
        if (al() == 0) {
            return 0;
        }
        return kr.r(lhVar, this.b, r(!this.I), l(!this.I), this, this.I);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d4  */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int aa(la laVar, jr jrVar, lh lhVar) {
        int i;
        int j;
        int ae;
        int i2;
        int i3;
        lw lwVar;
        ?? r5;
        int f;
        int b;
        int j2;
        int b2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        this.m.set(0, this.i, true);
        if (this.l.i) {
            if (jrVar.e == 1) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
        } else if (jrVar.e == 1) {
            i = jrVar.g + jrVar.b;
        } else {
            i = jrVar.f - jrVar.b;
        }
        int i10 = jrVar.e;
        for (int i11 = 0; i11 < this.i; i11++) {
            if (!this.a[i11].a.isEmpty()) {
                bw(this.a[i11], i10, i);
            }
        }
        if (this.e) {
            j = this.b.f();
        } else {
            j = this.b.j();
        }
        boolean z = false;
        while (jrVar.a(lhVar) && (this.l.i || !this.m.isEmpty())) {
            View b3 = laVar.b(jrVar.c);
            jrVar.c += jrVar.d;
            ls lsVar = (ls) b3.getLayoutParams();
            int a = lsVar.a();
            Object obj = this.h.a;
            if (obj != null) {
                int[] iArr = (int[]) obj;
                if (a < iArr.length) {
                    i2 = iArr[a];
                    if (i2 != -1) {
                        i3 = 1;
                    } else {
                        i3 = i9;
                    }
                    if (i3 == 0) {
                        boolean z2 = lsVar.b;
                        if (bx(jrVar.e)) {
                            i6 = this.i - 1;
                            i5 = -1;
                            i4 = -1;
                        } else {
                            i4 = 1;
                            i5 = this.i;
                            i6 = i9;
                        }
                        lw lwVar2 = null;
                        if (jrVar.e == 1) {
                            int j3 = this.b.j();
                            int i12 = Integer.MAX_VALUE;
                            while (i6 != i5) {
                                lw lwVar3 = this.a[i6];
                                int d = lwVar3.d(j3);
                                if (d < i12) {
                                    i8 = d;
                                } else {
                                    i8 = i12;
                                }
                                if (d < i12) {
                                    lwVar2 = lwVar3;
                                }
                                i6 += i4;
                                i12 = i8;
                            }
                        } else {
                            int f2 = this.b.f();
                            int i13 = Integer.MIN_VALUE;
                            while (i6 != i5) {
                                lw lwVar4 = this.a[i6];
                                int f3 = lwVar4.f(f2);
                                if (f3 > i13) {
                                    i7 = f3;
                                } else {
                                    i7 = i13;
                                }
                                if (f3 > i13) {
                                    lwVar2 = lwVar4;
                                }
                                i6 += i4;
                                i13 = i7;
                            }
                        }
                        lwVar = lwVar2;
                        bpd bpdVar = this.h;
                        bpdVar.f(a);
                        ((int[]) bpdVar.a)[a] = lwVar.e;
                    } else {
                        lwVar = this.a[i2];
                    }
                    lsVar.a = lwVar;
                    if (jrVar.e != 1) {
                        aB(b3);
                        r5 = 0;
                    } else {
                        r5 = 0;
                        aC(b3, 0);
                    }
                    boolean z3 = lsVar.b;
                    if (this.j != 1) {
                        by(b3, am(this.k, this.A, r5, lsVar.width, r5), am(this.D, this.B, au() + ar(), lsVar.height, true));
                    } else {
                        by(b3, am(this.C, this.A, as() + at(), lsVar.width, true), am(this.k, this.B, 0, lsVar.height, false));
                    }
                    if (jrVar.e != 1) {
                        boolean z4 = lsVar.b;
                        b = lwVar.d(j);
                        f = this.b.b(b3) + b;
                        if (i3 != 0) {
                            boolean z5 = lsVar.b;
                        }
                    } else {
                        boolean z6 = lsVar.b;
                        f = lwVar.f(j);
                        b = f - this.b.b(b3);
                        if (i3 != 0) {
                            boolean z7 = lsVar.b;
                        }
                    }
                    boolean z8 = lsVar.b;
                    if (jrVar.e != 1) {
                        lw lwVar5 = lsVar.a;
                        ls n = lw.n(b3);
                        n.a = lwVar5;
                        lwVar5.a.add(b3);
                        lwVar5.c = Integer.MIN_VALUE;
                        if (lwVar5.a.size() == 1) {
                            lwVar5.b = Integer.MIN_VALUE;
                        }
                        if (n.c() || n.b()) {
                            lwVar5.d += lwVar5.f.b.b(b3);
                        }
                    } else {
                        lw lwVar6 = lsVar.a;
                        ls n2 = lw.n(b3);
                        n2.a = lwVar6;
                        lwVar6.a.add(0, b3);
                        lwVar6.b = Integer.MIN_VALUE;
                        if (lwVar6.a.size() == 1) {
                            lwVar6.c = Integer.MIN_VALUE;
                        }
                        if (n2.c() || n2.b()) {
                            lwVar6.d += lwVar6.f.b.b(b3);
                        }
                    }
                    if (!O() && this.j == 1) {
                        boolean z9 = lsVar.b;
                        b2 = this.c.f() - (((this.i - 1) - lwVar.e) * this.k);
                        j2 = b2 - this.c.b(b3);
                    } else {
                        boolean z10 = lsVar.b;
                        j2 = this.c.j() + (lwVar.e * this.k);
                        b2 = this.c.b(b3) + j2;
                    }
                    if (this.j != 1) {
                        bj(b3, j2, b, b2, f);
                    } else {
                        bj(b3, b, j2, f, b2);
                    }
                    boolean z11 = lsVar.b;
                    bw(lwVar, this.l.e, i);
                    bq(laVar, this.l);
                    if (!this.l.h && b3.hasFocusable()) {
                        boolean z12 = lsVar.b;
                        this.m.set(lwVar.e, false);
                        z = true;
                        i9 = 0;
                    } else {
                        z = true;
                        i9 = 0;
                    }
                }
            }
            i2 = -1;
            if (i2 != -1) {
            }
            if (i3 == 0) {
            }
            lsVar.a = lwVar;
            if (jrVar.e != 1) {
            }
            boolean z32 = lsVar.b;
            if (this.j != 1) {
            }
            if (jrVar.e != 1) {
            }
            boolean z82 = lsVar.b;
            if (jrVar.e != 1) {
            }
            if (!O()) {
            }
            boolean z102 = lsVar.b;
            j2 = this.c.j() + (lwVar.e * this.k);
            b2 = this.c.b(b3) + j2;
            if (this.j != 1) {
            }
            boolean z112 = lsVar.b;
            bw(lwVar, this.l.e, i);
            bq(laVar, this.l);
            if (!this.l.h) {
            }
            z = true;
            i9 = 0;
        }
        if (!z) {
            bq(laVar, this.l);
        }
        if (this.l.e == -1) {
            ae = this.b.j() - af(this.b.j());
        } else {
            ae = ae(this.b.f()) - this.b.f();
        }
        if (ae > 0) {
            return Math.min(jrVar.b, ae);
        }
        return 0;
    }

    private final int ae(int i) {
        int d = this.a[0].d(i);
        for (int i2 = 1; i2 < this.i; i2++) {
            int d2 = this.a[i2].d(i);
            if (d2 > d) {
                d = d2;
            }
        }
        return d;
    }

    private final int af(int i) {
        int f = this.a[0].f(i);
        for (int i2 = 1; i2 < this.i; i2++) {
            int f2 = this.a[i2].f(i);
            if (f2 < f) {
                f = f2;
            }
        }
        return f;
    }

    private final void ag(la laVar, lh lhVar, boolean z) {
        int f;
        int i;
        int ae = ae(Integer.MIN_VALUE);
        if (ae != Integer.MIN_VALUE && (f = this.b.f() - ae) > 0) {
            int i2 = -k(-f, laVar, lhVar);
            if (z && (i = f - i2) > 0) {
                this.b.n(i);
            }
        }
    }

    private final void ai(la laVar, lh lhVar, boolean z) {
        int j;
        int af = af(Integer.MAX_VALUE);
        if (af != Integer.MAX_VALUE && (j = af - this.b.j()) > 0) {
            int k = j - k(j, laVar, lhVar);
            if (z && k > 0) {
                this.b.n(-k);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void bo(int i, int i2, int i3) {
        int c;
        int i4;
        bpd bpdVar;
        Object obj;
        lt ltVar;
        int i5;
        if (this.e) {
            c = i();
        } else {
            c = c();
        }
        int i6 = i + i2;
        bpd bpdVar2 = this.h;
        Object obj2 = bpdVar2.a;
        if (obj2 != null && i < ((int[]) obj2).length) {
            ?? r3 = bpdVar2.b;
            if (r3 != 0) {
                int size = r3.size() - 1;
                while (true) {
                    if (size >= 0) {
                        ltVar = (lt) bpdVar2.b.get(size);
                        if (ltVar.a == i) {
                            break;
                        }
                        size--;
                    } else {
                        ltVar = null;
                        break;
                    }
                }
                if (ltVar != null) {
                    bpdVar2.b.remove(ltVar);
                }
                int size2 = bpdVar2.b.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        if (((lt) bpdVar2.b.get(i7)).a >= i) {
                            break;
                        }
                        i7++;
                    } else {
                        i7 = -1;
                        break;
                    }
                }
                if (i7 != -1) {
                    bpdVar2.b.remove(i7);
                    i5 = ((lt) bpdVar2.b.get(i7)).a;
                    if (i5 != -1) {
                        int[] iArr = (int[]) bpdVar2.a;
                        Arrays.fill(iArr, i, iArr.length, -1);
                        int length = ((int[]) bpdVar2.a).length;
                    } else {
                        Arrays.fill((int[]) bpdVar2.a, i, Math.min(i5 + 1, ((int[]) bpdVar2.a).length), -1);
                    }
                }
            }
            i5 = -1;
            if (i5 != -1) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2 && (obj = (bpdVar = this.h).a) != null && i < ((int[]) obj).length) {
                bpdVar.f(i6);
                Object obj3 = bpdVar.a;
                System.arraycopy(obj3, i6, obj3, i, (((int[]) obj3).length - i) - i2);
                int[] iArr2 = (int[]) bpdVar.a;
                int length2 = iArr2.length;
                Arrays.fill(iArr2, length2 - i2, length2, -1);
                ?? r2 = bpdVar.b;
                if (r2 != 0) {
                    for (int size3 = r2.size() - 1; size3 >= 0; size3--) {
                        lt ltVar2 = (lt) bpdVar.b.get(size3);
                        int i8 = ltVar2.a;
                        if (i8 >= i) {
                            if (i8 < i6) {
                                bpdVar.b.remove(size3);
                            } else {
                                ltVar2.a = i8 - i2;
                            }
                        }
                    }
                }
            }
        } else {
            bpd bpdVar3 = this.h;
            Object obj4 = bpdVar3.a;
            if (obj4 != null && i < ((int[]) obj4).length) {
                bpdVar3.f(i6);
                Object obj5 = bpdVar3.a;
                System.arraycopy(obj5, i, obj5, i6, (((int[]) obj5).length - i) - i2);
                Arrays.fill((int[]) bpdVar3.a, i, i6, -1);
                ?? r22 = bpdVar3.b;
                if (r22 != 0) {
                    for (int size4 = r22.size() - 1; size4 >= 0; size4--) {
                        lt ltVar3 = (lt) bpdVar3.b.get(size4);
                        int i9 = ltVar3.a;
                        if (i9 >= i) {
                            ltVar3.a = i9 + i2;
                        }
                    }
                }
            }
        }
        if (i6 > c) {
            if (this.e) {
                i4 = c();
            } else {
                i4 = i();
            }
            if (i <= i4) {
                aP();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x03d1, code lost:
        if (L() != false) goto L246;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void bp(la laVar, lh lhVar, boolean z) {
        boolean z2;
        lv lvVar;
        int f;
        int i;
        int i2;
        boolean z3;
        int j;
        int c;
        int j2;
        int j3;
        lr lrVar = this.H;
        if ((this.q == null && this.f == -1) || lhVar.a() != 0) {
            boolean z4 = true;
            if (lrVar.e && this.f == -1 && this.q == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                lrVar.a();
                lv lvVar2 = this.q;
                if (lvVar2 != null) {
                    int i3 = lvVar2.c;
                    if (i3 > 0) {
                        if (i3 == this.i) {
                            for (int i4 = 0; i4 < this.i; i4++) {
                                this.a[i4].j();
                                lv lvVar3 = this.q;
                                int i5 = lvVar3.d[i4];
                                if (i5 != Integer.MIN_VALUE) {
                                    if (lvVar3.i) {
                                        j3 = this.b.f();
                                    } else {
                                        j3 = this.b.j();
                                    }
                                    i5 += j3;
                                }
                                this.a[i4].l(i5);
                            }
                        } else {
                            lvVar2.b();
                            lv lvVar4 = this.q;
                            lvVar4.a = lvVar4.b;
                        }
                    }
                    lv lvVar5 = this.q;
                    this.p = lvVar5.j;
                    H(lvVar5.h);
                    bt();
                    lv lvVar6 = this.q;
                    int i6 = lvVar6.a;
                    if (i6 != -1) {
                        this.f = i6;
                        lrVar.c = lvVar6.i;
                    } else {
                        lrVar.c = this.e;
                    }
                    if (lvVar6.e > 1) {
                        bpd bpdVar = this.h;
                        bpdVar.a = lvVar6.f;
                        bpdVar.b = lvVar6.g;
                    }
                } else {
                    bt();
                    lrVar.c = this.e;
                }
                if (!lhVar.g && (i2 = this.f) != -1) {
                    if (i2 >= 0 && i2 < lhVar.a()) {
                        lv lvVar7 = this.q;
                        if (lvVar7 != null && lvVar7.a != -1 && lvVar7.c > 0) {
                            lrVar.b = Integer.MIN_VALUE;
                            lrVar.a = this.f;
                        } else {
                            View M = M(this.f);
                            if (M != null) {
                                if (this.e) {
                                    c = i();
                                } else {
                                    c = c();
                                }
                                lrVar.a = c;
                                if (this.g != Integer.MIN_VALUE) {
                                    if (lrVar.c) {
                                        lrVar.b = (this.b.f() - this.g) - this.b.a(M);
                                    } else {
                                        lrVar.b = (this.b.j() + this.g) - this.b.d(M);
                                    }
                                } else if (this.b.b(M) > this.b.k()) {
                                    if (lrVar.c) {
                                        j2 = this.b.f();
                                    } else {
                                        j2 = this.b.j();
                                    }
                                    lrVar.b = j2;
                                } else {
                                    int d = this.b.d(M) - this.b.j();
                                    if (d < 0) {
                                        lrVar.b = -d;
                                    } else {
                                        int f2 = this.b.f() - this.b.a(M);
                                        if (f2 < 0) {
                                            lrVar.b = f2;
                                        } else {
                                            lrVar.b = Integer.MIN_VALUE;
                                        }
                                    }
                                }
                            } else {
                                int i7 = this.f;
                                lrVar.a = i7;
                                int i8 = this.g;
                                if (i8 == Integer.MIN_VALUE) {
                                    if (P(i7) == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    lrVar.c = z3;
                                    if (z3) {
                                        j = lrVar.g.b.f();
                                    } else {
                                        j = lrVar.g.b.j();
                                    }
                                    lrVar.b = j;
                                } else if (lrVar.c) {
                                    lrVar.b = lrVar.g.b.f() - i8;
                                } else {
                                    lrVar.b = lrVar.g.b.j() + i8;
                                }
                                lrVar.d = true;
                            }
                        }
                        lrVar.e = true;
                    } else {
                        this.f = -1;
                        this.g = Integer.MIN_VALUE;
                    }
                }
                if (this.o) {
                    int a = lhVar.a();
                    for (int al = al() - 1; al >= 0; al--) {
                        i = bh(ax(al));
                        if (i >= 0 && i < a) {
                            break;
                        }
                    }
                    i = 0;
                    lrVar.a = i;
                    lrVar.b = Integer.MIN_VALUE;
                    lrVar.e = true;
                } else {
                    int a2 = lhVar.a();
                    int al2 = al();
                    for (int i9 = 0; i9 < al2; i9++) {
                        int bh = bh(ax(i9));
                        if (bh >= 0 && bh < a2) {
                            i = bh;
                            break;
                        }
                    }
                    i = 0;
                    lrVar.a = i;
                    lrVar.b = Integer.MIN_VALUE;
                    lrVar.e = true;
                }
            }
            if (this.q == null && this.f == -1 && (lrVar.c != this.o || O() != this.p)) {
                this.h.e();
                lrVar.d = true;
            }
            if (al() > 0 && ((lvVar = this.q) == null || lvVar.c <= 0)) {
                if (lrVar.d) {
                    for (int i10 = 0; i10 < this.i; i10++) {
                        this.a[i10].j();
                        int i11 = lrVar.b;
                        if (i11 != Integer.MIN_VALUE) {
                            this.a[i10].l(i11);
                        }
                    }
                } else if (!z2 && this.H.f != null) {
                    for (int i12 = 0; i12 < this.i; i12++) {
                        lw lwVar = this.a[i12];
                        lwVar.j();
                        lwVar.l(this.H.f[i12]);
                    }
                } else {
                    for (int i13 = 0; i13 < this.i; i13++) {
                        lw lwVar2 = this.a[i13];
                        boolean z5 = this.e;
                        int i14 = lrVar.b;
                        if (z5) {
                            f = lwVar2.d(Integer.MIN_VALUE);
                        } else {
                            f = lwVar2.f(Integer.MIN_VALUE);
                        }
                        lwVar2.j();
                        if (f != Integer.MIN_VALUE && ((!z5 || f >= lwVar2.f.b.f()) && (z5 || f <= lwVar2.f.b.j()))) {
                            if (i14 != Integer.MIN_VALUE) {
                                f += i14;
                            }
                            lwVar2.c = f;
                            lwVar2.b = f;
                        }
                    }
                    lr lrVar2 = this.H;
                    lw[] lwVarArr = this.a;
                    int length = lwVarArr.length;
                    int[] iArr = lrVar2.f;
                    if (iArr == null || iArr.length < length) {
                        lrVar2.f = new int[lrVar2.g.a.length];
                    }
                    for (int i15 = 0; i15 < length; i15++) {
                        lrVar2.f[i15] = lwVarArr[i15].f(Integer.MIN_VALUE);
                    }
                }
            }
            aE(laVar);
            this.l.a = false;
            I(this.c.k());
            bv(lrVar.a, lhVar);
            if (lrVar.c) {
                bu(-1);
                aa(laVar, this.l, lhVar);
                bu(1);
                jr jrVar = this.l;
                jrVar.c = lrVar.a + jrVar.d;
                aa(laVar, jrVar, lhVar);
            } else {
                bu(1);
                aa(laVar, this.l, lhVar);
                bu(-1);
                jr jrVar2 = this.l;
                jrVar2.c = lrVar.a + jrVar2.d;
                aa(laVar, jrVar2, lhVar);
            }
            if (this.c.h() != 1073741824) {
                int al3 = al();
                float f3 = 0.0f;
                for (int i16 = 0; i16 < al3; i16++) {
                    View ax = ax(i16);
                    float b = this.c.b(ax);
                    if (b >= f3) {
                        ls lsVar = (ls) ax.getLayoutParams();
                        f3 = Math.max(f3, b);
                    }
                }
                int i17 = this.k;
                int round = Math.round(f3 * this.i);
                if (this.c.h() == Integer.MIN_VALUE) {
                    round = Math.min(round, this.c.k());
                }
                I(round);
                if (this.k != i17) {
                    for (int i18 = 0; i18 < al3; i18++) {
                        View ax2 = ax(i18);
                        ls lsVar2 = (ls) ax2.getLayoutParams();
                        boolean z6 = lsVar2.b;
                        if (O() && this.j == 1) {
                            int i19 = -((this.i - 1) - lsVar2.a.e);
                            ax2.offsetLeftAndRight((this.k * i19) - (i19 * i17));
                        } else {
                            int i20 = lsVar2.a.e;
                            int i21 = this.j;
                            int i22 = (this.k * i20) - (i20 * i17);
                            if (i21 == 1) {
                                ax2.offsetLeftAndRight(i22);
                            } else {
                                ax2.offsetTopAndBottom(i22);
                            }
                        }
                    }
                }
            }
            if (al() > 0) {
                if (this.e) {
                    ag(laVar, lhVar, true);
                    ai(laVar, lhVar, false);
                } else {
                    ai(laVar, lhVar, true);
                    ag(laVar, lhVar, false);
                }
            }
            if (z && !lhVar.g && this.n != 0 && al() > 0 && v() != null) {
                bm(this.K);
            }
            z4 = false;
            if (lhVar.g) {
                this.H.a();
            }
            this.o = lrVar.c;
            this.p = O();
            if (z4) {
                this.H.a();
                bp(laVar, lhVar, false);
                return;
            }
            return;
        }
        aK(laVar);
        lrVar.a();
    }

    private final void bq(la laVar, jr jrVar) {
        int min;
        int min2;
        if (jrVar.a && !jrVar.i) {
            if (jrVar.b == 0) {
                if (jrVar.e == -1) {
                    br(laVar, jrVar.g);
                    return;
                } else {
                    bs(laVar, jrVar.f);
                    return;
                }
            }
            int i = 1;
            if (jrVar.e == -1) {
                int i2 = jrVar.f;
                int f = this.a[0].f(i2);
                while (i < this.i) {
                    int f2 = this.a[i].f(i2);
                    if (f2 > f) {
                        f = f2;
                    }
                    i++;
                }
                int i3 = i2 - f;
                if (i3 < 0) {
                    min2 = jrVar.g;
                } else {
                    min2 = jrVar.g - Math.min(i3, jrVar.b);
                }
                br(laVar, min2);
                return;
            }
            int i4 = jrVar.g;
            int d = this.a[0].d(i4);
            while (i < this.i) {
                int d2 = this.a[i].d(i4);
                if (d2 < d) {
                    d = d2;
                }
                i++;
            }
            int i5 = d - jrVar.g;
            if (i5 < 0) {
                min = jrVar.f;
            } else {
                min = Math.min(i5, jrVar.b) + jrVar.f;
            }
            bs(laVar, min);
        }
    }

    private final void br(la laVar, int i) {
        int al = al();
        while (true) {
            al--;
            if (al >= 0) {
                View ax = ax(al);
                if (this.b.d(ax) >= i && this.b.m(ax) >= i) {
                    ls lsVar = (ls) ax.getLayoutParams();
                    boolean z = lsVar.b;
                    if (lsVar.a.a.size() != 1) {
                        lw lwVar = lsVar.a;
                        int size = lwVar.a.size();
                        View view = (View) lwVar.a.remove(size - 1);
                        ls n = lw.n(view);
                        n.a = null;
                        if (n.c() || n.b()) {
                            lwVar.d -= lwVar.f.b.b(view);
                        }
                        if (size == 1) {
                            lwVar.b = Integer.MIN_VALUE;
                        }
                        lwVar.c = Integer.MIN_VALUE;
                        aM(ax, laVar);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void bs(la laVar, int i) {
        while (al() > 0) {
            View ax = ax(0);
            if (this.b.a(ax) <= i && this.b.l(ax) <= i) {
                ls lsVar = (ls) ax.getLayoutParams();
                boolean z = lsVar.b;
                if (lsVar.a.a.size() != 1) {
                    lw lwVar = lsVar.a;
                    View view = (View) lwVar.a.remove(0);
                    ls n = lw.n(view);
                    n.a = null;
                    if (lwVar.a.size() == 0) {
                        lwVar.c = Integer.MIN_VALUE;
                    }
                    if (n.c() || n.b()) {
                        lwVar.d -= lwVar.f.b.b(view);
                    }
                    lwVar.b = Integer.MIN_VALUE;
                    aM(ax, laVar);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void bt() {
        boolean z;
        if (this.j != 1 && O()) {
            z = !this.d;
        } else {
            z = this.d;
        }
        this.e = z;
    }

    private final void bu(int i) {
        boolean z;
        jr jrVar = this.l;
        jrVar.e = i;
        boolean z2 = this.e;
        int i2 = 1;
        if (i != -1) {
            z = false;
        } else {
            z = true;
        }
        if (z2 != z) {
            i2 = -1;
        }
        jrVar.d = i2;
    }

    private final void bv(int i, lh lhVar) {
        int i2;
        int i3;
        int i4;
        boolean z;
        jr jrVar = this.l;
        boolean z2 = false;
        jrVar.b = 0;
        jrVar.c = i;
        if (aX() && (i4 = lhVar.a) != -1) {
            boolean z3 = this.e;
            if (i4 >= i) {
                z = false;
            } else {
                z = true;
            }
            if (z3 == z) {
                i2 = this.b.k();
                i3 = 0;
            } else {
                i3 = this.b.k();
                i2 = 0;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        RecyclerView recyclerView = this.s;
        if (recyclerView != null && recyclerView.i) {
            this.l.f = this.b.j() - i3;
            this.l.g = this.b.f() + i2;
        } else {
            this.l.g = this.b.e() + i2;
            this.l.f = -i3;
        }
        jr jrVar2 = this.l;
        jrVar2.h = false;
        jrVar2.a = true;
        if (this.b.h() == 0 && this.b.e() == 0) {
            z2 = true;
        }
        jrVar2.i = z2;
    }

    private final void bw(lw lwVar, int i, int i2) {
        int i3 = lwVar.d;
        if (i == -1) {
            if (lwVar.e() + i3 <= i2) {
                this.m.set(lwVar.e, false);
            }
        } else if (lwVar.c() - i3 >= i2) {
            this.m.set(lwVar.e, false);
        }
    }

    private final boolean bx(int i) {
        boolean z;
        boolean z2;
        int i2 = this.j;
        if (i != -1) {
            z = false;
        } else {
            z = true;
        }
        if (i2 == 0) {
            if (z == this.e) {
                return false;
            }
            return true;
        }
        if (z != this.e) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 != O()) {
            return false;
        }
        return true;
    }

    private final void by(View view, int i, int i2) {
        aD(view, this.G);
        ls lsVar = (ls) view.getLayoutParams();
        int bz = bz(i, lsVar.leftMargin + this.G.left, lsVar.rightMargin + this.G.right);
        int bz2 = bz(i2, lsVar.topMargin + this.G.top, lsVar.bottomMargin + this.G.bottom);
        if (aZ(view, bz, bz2, lsVar)) {
            view.measure(bz, bz2);
        }
    }

    private static final int bz(int i, int i2, int i3) {
        if (i2 == 0) {
            if (i3 != 0) {
                i2 = 0;
            }
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                mode = 1073741824;
            }
            return i;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode);
    }

    @Override // defpackage.kw
    public final int A(lh lhVar) {
        return T(lhVar);
    }

    @Override // defpackage.kw
    public final int B(lh lhVar) {
        return U(lhVar);
    }

    @Override // defpackage.kw
    public final int C(lh lhVar) {
        return Y(lhVar);
    }

    @Override // defpackage.kw
    public final int D(lh lhVar) {
        return T(lhVar);
    }

    @Override // defpackage.kw
    public final int E(lh lhVar) {
        return U(lhVar);
    }

    @Override // defpackage.kw
    public final int F(lh lhVar) {
        return Y(lhVar);
    }

    final void G(int i, lh lhVar) {
        int c;
        int i2;
        if (i > 0) {
            c = i();
            i2 = 1;
        } else {
            c = c();
            i2 = -1;
        }
        this.l.a = true;
        bv(c, lhVar);
        bu(i2);
        jr jrVar = this.l;
        jrVar.c = c + jrVar.d;
        jrVar.b = Math.abs(i);
    }

    public final void H(boolean z) {
        N(null);
        lv lvVar = this.q;
        if (lvVar != null && lvVar.h != z) {
            lvVar.h = z;
        }
        this.d = z;
        aP();
    }

    final void I(int i) {
        this.k = i / this.i;
        View.MeasureSpec.makeMeasureSpec(i, this.c.h());
    }

    @Override // defpackage.lf
    public final PointF J(int i) {
        int P = P(i);
        PointF pointF = new PointF();
        if (P == 0) {
            return null;
        }
        float f = P;
        if (this.j == 0) {
            pointF.x = f;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = f;
        }
        return pointF;
    }

    /* JADX WARN: Type inference failed for: r1v26, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.kw
    public final Parcelable K() {
        int c;
        View r;
        int f;
        int j;
        Object obj;
        lv lvVar = this.q;
        if (lvVar != null) {
            return new lv(lvVar);
        }
        lv lvVar2 = new lv();
        lvVar2.h = this.d;
        lvVar2.i = this.o;
        lvVar2.j = this.p;
        bpd bpdVar = this.h;
        if (bpdVar != null && (obj = bpdVar.a) != null) {
            lvVar2.f = (int[]) obj;
            lvVar2.e = lvVar2.f.length;
            lvVar2.g = bpdVar.b;
        } else {
            lvVar2.e = 0;
        }
        int i = -1;
        if (al() > 0) {
            if (this.o) {
                c = i();
            } else {
                c = c();
            }
            lvVar2.a = c;
            if (this.e) {
                r = l(true);
            } else {
                r = r(true);
            }
            if (r != null) {
                i = bh(r);
            }
            lvVar2.b = i;
            int i2 = this.i;
            lvVar2.c = i2;
            lvVar2.d = new int[i2];
            for (int i3 = 0; i3 < this.i; i3++) {
                if (this.o) {
                    f = this.a[i3].d(Integer.MIN_VALUE);
                    if (f != Integer.MIN_VALUE) {
                        j = this.b.f();
                        f -= j;
                        lvVar2.d[i3] = f;
                    } else {
                        lvVar2.d[i3] = f;
                    }
                } else {
                    f = this.a[i3].f(Integer.MIN_VALUE);
                    if (f != Integer.MIN_VALUE) {
                        j = this.b.j();
                        f -= j;
                        lvVar2.d[i3] = f;
                    } else {
                        lvVar2.d[i3] = f;
                    }
                }
            }
        } else {
            lvVar2.a = -1;
            lvVar2.b = -1;
            lvVar2.c = 0;
        }
        return lvVar2;
    }

    public final boolean L() {
        int c;
        if (al() != 0 && this.n != 0 && this.v) {
            if (this.e) {
                c = i();
                c();
            } else {
                c = c();
                i();
            }
            if (c == 0 && v() != null) {
                this.h.e();
                this.u = true;
                aP();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.kw
    public final void N(String str) {
        if (this.q == null) {
            super.N(str);
        }
    }

    final boolean O() {
        if (ao() == 1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final void Q(AccessibilityEvent accessibilityEvent) {
        super.Q(accessibilityEvent);
        if (al() > 0) {
            View r = r(false);
            View l = l(false);
            if (r != null && l != null) {
                int bh = bh(r);
                int bh2 = bh(l);
                if (bh < bh2) {
                    accessibilityEvent.setFromIndex(bh);
                    accessibilityEvent.setToIndex(bh2);
                    return;
                }
                accessibilityEvent.setFromIndex(bh2);
                accessibilityEvent.setToIndex(bh);
            }
        }
    }

    @Override // defpackage.kw
    public final void R(Parcelable parcelable) {
        if (parcelable instanceof lv) {
            lv lvVar = (lv) parcelable;
            this.q = lvVar;
            if (this.f != -1) {
                lvVar.a();
                this.q.b();
            }
            aP();
        }
    }

    @Override // defpackage.kw
    public final void S(int i) {
        lv lvVar = this.q;
        if (lvVar != null && lvVar.a != i) {
            lvVar.a();
        }
        this.f = i;
        this.g = Integer.MIN_VALUE;
        aP();
    }

    @Override // defpackage.kw
    public final boolean V() {
        if (this.j == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean W() {
        if (this.j == 1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean X() {
        if (this.n != 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean Z() {
        return this.d;
    }

    @Override // defpackage.kw
    public final int a(la laVar, lh lhVar) {
        if (this.j == 1) {
            return Math.min(this.i, lhVar.a());
        }
        return -1;
    }

    @Override // defpackage.kw
    public final void aG(int i) {
        super.aG(i);
        for (int i2 = 0; i2 < this.i; i2++) {
            this.a[i2].k(i);
        }
    }

    @Override // defpackage.kw
    public final void aH(int i) {
        super.aH(i);
        for (int i2 = 0; i2 < this.i; i2++) {
            this.a[i2].k(i);
        }
    }

    @Override // defpackage.kw
    public final void aJ(int i) {
        if (i == 0) {
            L();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
        if (r5.length < r4.i) goto L35;
     */
    @Override // defpackage.kw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ac(int i, int i2, lh lhVar, jn jnVar) {
        int d;
        int i3;
        if (1 == this.j) {
            i = i2;
        }
        if (al() != 0 && i != 0) {
            G(i, lhVar);
            int[] iArr = this.J;
            if (iArr != null) {
            }
            this.J = new int[this.i];
            int i4 = 0;
            for (int i5 = 0; i5 < this.i; i5++) {
                jr jrVar = this.l;
                if (jrVar.d == -1) {
                    d = jrVar.f;
                    i3 = this.a[i5].f(d);
                } else {
                    d = this.a[i5].d(jrVar.g);
                    i3 = this.l.g;
                }
                int i6 = d - i3;
                if (i6 >= 0) {
                    this.J[i4] = i6;
                    i4++;
                }
            }
            Arrays.sort(this.J, 0, i4);
            for (int i7 = 0; i7 < i4 && this.l.a(lhVar); i7++) {
                jnVar.a(this.l.c, this.J[i7]);
                jr jrVar2 = this.l;
                jrVar2.c += jrVar2.d;
            }
        }
    }

    @Override // defpackage.kw
    public final void ah(RecyclerView recyclerView) {
        bm(this.K);
        for (int i = 0; i < this.i; i++) {
            this.a[i].j();
        }
        recyclerView.requestLayout();
    }

    @Override // defpackage.kw
    public final void aj(RecyclerView recyclerView, int i) {
        lg lgVar = new lg(recyclerView.getContext());
        lgVar.a = i;
        aV(lgVar);
    }

    @Override // defpackage.kw
    public final int b(la laVar, lh lhVar) {
        if (this.j == 0) {
            return Math.min(this.i, lhVar.a());
        }
        return -1;
    }

    @Override // defpackage.kw
    public final void bk() {
        this.h.e();
        for (int i = 0; i < this.i; i++) {
            this.a[i].j();
        }
    }

    final int c() {
        if (al() == 0) {
            return 0;
        }
        return bh(ax(0));
    }

    @Override // defpackage.kw
    public final int d(int i, la laVar, lh lhVar) {
        return k(i, laVar, lhVar);
    }

    @Override // defpackage.kw
    public final int e(int i, la laVar, lh lhVar) {
        return k(i, laVar, lhVar);
    }

    @Override // defpackage.kw
    public final kx f() {
        if (this.j == 0) {
            return new ls(-2, -1);
        }
        return new ls(-1, -2);
    }

    @Override // defpackage.kw
    public final kx g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new ls((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ls(layoutParams);
    }

    @Override // defpackage.kw
    public final kx h(Context context, AttributeSet attributeSet) {
        return new ls(context, attributeSet);
    }

    final int i() {
        int al = al();
        if (al == 0) {
            return 0;
        }
        return bh(ax(al - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0039, code lost:
        if (r8.j == 1) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003e, code lost:
        if (r8.j == 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004b, code lost:
        if (O() == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0058, code lost:
        if (O() == false) goto L110;
     */
    @Override // defpackage.kw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View j(View view, int i, la laVar, lh lhVar) {
        View aw;
        int i2;
        int c;
        boolean z;
        int b;
        int b2;
        int b3;
        if (al() == 0 || (aw = aw(view)) == null) {
            return null;
        }
        bt();
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66) {
                        }
                    }
                    i2 = Integer.MIN_VALUE;
                }
            } else {
                if (this.j != 1) {
                }
                i2 = 1;
            }
        } else {
            if (this.j != 1) {
            }
            i2 = -1;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        ls lsVar = (ls) aw.getLayoutParams();
        boolean z3 = lsVar.b;
        lw lwVar = lsVar.a;
        if (i2 == 1) {
            c = i();
        } else {
            c = c();
        }
        bv(c, lhVar);
        bu(i2);
        jr jrVar = this.l;
        jrVar.c = jrVar.d + c;
        jrVar.b = (int) (this.b.k() * 0.33333334f);
        jr jrVar2 = this.l;
        jrVar2.h = true;
        jrVar2.a = false;
        aa(laVar, jrVar2, lhVar);
        this.o = this.e;
        View g = lwVar.g(c, i2);
        if (g != null && g != aw) {
            return g;
        }
        if (bx(i2)) {
            for (int i3 = this.i - 1; i3 >= 0; i3--) {
                View g2 = this.a[i3].g(c, i2);
                if (g2 != null && g2 != aw) {
                    return g2;
                }
            }
        } else {
            for (int i4 = 0; i4 < this.i; i4++) {
                View g3 = this.a[i4].g(c, i2);
                if (g3 != null && g3 != aw) {
                    return g3;
                }
            }
        }
        boolean z4 = !this.d;
        if (i2 != -1) {
            z = false;
        } else {
            z = true;
        }
        if (z4 != z) {
            z2 = false;
        }
        if (z2) {
            b = lwVar.a();
        } else {
            b = lwVar.b();
        }
        View M = M(b);
        if (M != null && M != aw) {
            return M;
        }
        if (bx(i2)) {
            for (int i5 = this.i - 1; i5 >= 0; i5--) {
                if (i5 != lwVar.e) {
                    if (z2) {
                        b3 = this.a[i5].a();
                    } else {
                        b3 = this.a[i5].b();
                    }
                    View M2 = M(b3);
                    if (M2 != null && M2 != aw) {
                        return M2;
                    }
                }
            }
        } else {
            for (int i6 = 0; i6 < this.i; i6++) {
                if (z2) {
                    b2 = this.a[i6].a();
                } else {
                    b2 = this.a[i6].b();
                }
                View M3 = M(b2);
                if (M3 != null && M3 != aw) {
                    return M3;
                }
            }
        }
        return null;
    }

    final int k(int i, la laVar, lh lhVar) {
        if (al() == 0 || i == 0) {
            return 0;
        }
        G(i, lhVar);
        int aa = aa(laVar, this.l, lhVar);
        if (this.l.b >= aa) {
            if (i < 0) {
                i = -aa;
            } else {
                i = aa;
            }
        }
        this.b.n(-i);
        this.o = this.e;
        jr jrVar = this.l;
        jrVar.b = 0;
        bq(laVar, jrVar);
        return i;
    }

    final View l(boolean z) {
        int j = this.b.j();
        int f = this.b.f();
        View view = null;
        for (int al = al() - 1; al >= 0; al--) {
            View ax = ax(al);
            int d = this.b.d(ax);
            int a = this.b.a(ax);
            if (a > j && d < f) {
                if (a > f && z) {
                    if (view == null) {
                        view = ax;
                    }
                } else {
                    return ax;
                }
            }
        }
        return view;
    }

    @Override // defpackage.kw
    public final void m(la laVar, lh lhVar, xq xqVar) {
        super.m(laVar, lhVar, xqVar);
        xqVar.o("android.support.v7.widget.StaggeredGridLayoutManager");
    }

    @Override // defpackage.kw
    public final void n(la laVar, lh lhVar, View view, xq xqVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ls)) {
            super.aI(view, xqVar);
            return;
        }
        ls lsVar = (ls) layoutParams;
        if (this.j == 0) {
            int d = lsVar.d();
            boolean z = lsVar.b;
            xqVar.q(bdx.I(d, 1, -1, -1));
            return;
        }
        int d2 = lsVar.d();
        boolean z2 = lsVar.b;
        xqVar.q(bdx.I(-1, -1, d2, 1));
    }

    @Override // defpackage.kw
    public final void o(la laVar, lh lhVar) {
        bp(laVar, lhVar, true);
    }

    @Override // defpackage.kw
    public final void p(lh lhVar) {
        this.f = -1;
        this.g = Integer.MIN_VALUE;
        this.q = null;
        this.H.a();
    }

    @Override // defpackage.kw
    public final void q(Rect rect, int i, int i2) {
        int ak;
        int ak2;
        int as = as() + at();
        int au = au() + ar();
        if (this.j == 1) {
            ak2 = ak(i2, rect.height() + au, ap());
            ak = ak(i, (this.k * this.i) + as, aq());
        } else {
            ak = ak(i, rect.width() + as, aq());
            ak2 = ak(i2, (this.k * this.i) + au, ap());
        }
        aS(ak, ak2);
    }

    final View r(boolean z) {
        int j = this.b.j();
        int f = this.b.f();
        int al = al();
        View view = null;
        for (int i = 0; i < al; i++) {
            View ax = ax(i);
            int d = this.b.d(ax);
            if (this.b.a(ax) > j && d < f) {
                if (d < j && z) {
                    if (view == null) {
                        view = ax;
                    }
                } else {
                    return ax;
                }
            }
        }
        return view;
    }

    @Override // defpackage.kw
    public final boolean s(kx kxVar) {
        return kxVar instanceof ls;
    }

    @Override // defpackage.kw
    public final boolean u() {
        if (this.q == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final View v() {
        char c;
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        int al = al();
        int i2 = al - 1;
        BitSet bitSet = new BitSet(this.i);
        bitSet.set(0, this.i, true);
        if (this.j == 1 && O()) {
            c = 1;
        } else {
            c = 65535;
        }
        if (this.e) {
            al = -1;
        } else {
            i2 = 0;
        }
        if (i2 < al) {
            i = 1;
        } else {
            i = -1;
        }
        while (i2 != al) {
            View ax = ax(i2);
            ls lsVar = (ls) ax.getLayoutParams();
            if (bitSet.get(lsVar.a.e)) {
                lw lwVar = lsVar.a;
                if (this.e) {
                    if (lwVar.c() < this.b.f()) {
                        boolean z3 = lw.n((View) lwVar.a.get(arrayList.size() - 1)).b;
                        return ax;
                    }
                    bitSet.clear(lsVar.a.e);
                } else {
                    if (lwVar.e() > this.b.j()) {
                        boolean z4 = lw.n((View) lwVar.a.get(0)).b;
                        return ax;
                    }
                    bitSet.clear(lsVar.a.e);
                }
            }
            boolean z5 = lsVar.b;
            i2 += i;
            if (i2 != al) {
                View ax2 = ax(i2);
                if (this.e) {
                    int a = this.b.a(ax);
                    int a2 = this.b.a(ax2);
                    if (a < a2) {
                        return ax;
                    }
                    if (a == a2) {
                        if (lsVar.a.e - ((ls) ax2.getLayoutParams()).a.e < 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (c < 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z == z2) {
                            return ax;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int d = this.b.d(ax);
                    int d2 = this.b.d(ax2);
                    if (d > d2) {
                        return ax;
                    }
                    if (d != d2) {
                        continue;
                    } else {
                        if (lsVar.a.e - ((ls) ax2.getLayoutParams()).a.e < 0) {
                        }
                        if (c < 0) {
                        }
                        if (z == z2) {
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.kw
    public final void w(int i, int i2) {
        bo(i, i2, 1);
    }

    @Override // defpackage.kw
    public final void x() {
        this.h.e();
        aP();
    }

    @Override // defpackage.kw
    public final void y(int i, int i2) {
        bo(i, i2, 2);
    }

    @Override // defpackage.kw
    public final void z(int i, int i2) {
        bo(i, i2, 4);
    }
}
