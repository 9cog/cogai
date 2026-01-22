package android.support.v7.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
/* compiled from: PG */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final Set G = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));
    private int H;
    boolean a;
    int b;
    int[] c;
    View[] d;
    final SparseIntArray e;
    final SparseIntArray f;
    final Rect g;
    int h;
    int i;
    final csx j;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        csx csxVar = new csx((byte[]) null);
        this.j = csxVar;
        this.g = new Rect();
        this.H = -1;
        this.h = -1;
        this.i = -1;
        int i3 = av(context, attributeSet, i, i2).b;
        if (i3 == this.b) {
            return;
        }
        this.a = true;
        if (i3 > 0) {
            this.b = i3;
            csxVar.i();
            aP();
            return;
        }
        throw new IllegalArgumentException(a.ak(i3, "Span count should be at least 1. Provided "));
    }

    private final void bA() {
        int ar;
        int au;
        if (this.k == 1) {
            ar = this.C - at();
            au = as();
        } else {
            ar = this.D - ar();
            au = au();
        }
        bw(ar - au);
    }

    private final int bo(int i) {
        if (this.k == 0) {
            RecyclerView recyclerView = this.s;
            return bq(recyclerView.e, recyclerView.K, i);
        }
        RecyclerView recyclerView2 = this.s;
        return br(recyclerView2.e, recyclerView2.K, i);
    }

    private final int bp(int i) {
        if (this.k == 1) {
            RecyclerView recyclerView = this.s;
            return bq(recyclerView.e, recyclerView.K, i);
        }
        RecyclerView recyclerView2 = this.s;
        return br(recyclerView2.e, recyclerView2.K, i);
    }

    private final int bq(la laVar, lh lhVar, int i) {
        if (lhVar.g) {
            int a = laVar.a(i);
            if (a != -1) {
                i = a;
            } else {
                Log.w("GridLayoutManager", a.ak(i, "Cannot find span size for pre layout position. "));
                return 0;
            }
        }
        int i2 = this.b;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i3++;
            if (i4 >= i) {
                break;
            }
            if (i3 == i2) {
                i5++;
                i3 = 0;
            } else if (i3 > i2) {
                i5++;
                i3 = 1;
            }
            i4++;
        }
        if (i3 > i2) {
            return i5 + 1;
        }
        return i5;
    }

    private final int br(la laVar, lh lhVar, int i) {
        if (!lhVar.g) {
            return i % this.b;
        }
        int i2 = this.f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int a = laVar.a(i);
        if (a == -1) {
            Log.w("GridLayoutManager", a.ak(i, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:"));
            return 0;
        }
        return a % this.b;
    }

    private final int bs(la laVar, lh lhVar, int i) {
        if (!lhVar.g) {
            return 1;
        }
        int i2 = this.e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (laVar.a(i) == -1) {
            Log.w("GridLayoutManager", a.ak(i, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:"));
        }
        return 1;
    }

    private final Set bt(int i) {
        return bv(bo(i), i);
    }

    private final Set bu(int i) {
        return bv(bp(i), i);
    }

    private final Set bv(int i, int i2) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.s;
        int bs = bs(recyclerView.e, recyclerView.K, i2);
        for (int i3 = i; i3 < i + bs; i3++) {
            hashSet.add(Integer.valueOf(i3));
        }
        return hashSet;
    }

    private final void bw(int i) {
        int i2;
        int length;
        int[] iArr = this.c;
        int i3 = this.b;
        int i4 = i3 + 1;
        if (iArr == null || (length = iArr.length) != i4 || iArr[length - 1] != i) {
            iArr = new int[i4];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i / i3;
        int i7 = i % i3;
        int i8 = 0;
        for (int i9 = 1; i9 <= i3; i9++) {
            i5 += i7;
            if (i5 > 0 && i3 - i5 < i7) {
                i2 = i6 + 1;
                i5 -= i3;
            } else {
                i2 = i6;
            }
            i8 += i2;
            iArr[i9] = i8;
        }
        this.c = iArr;
    }

    private final void bx() {
        View[] viewArr = this.d;
        if (viewArr != null) {
            if (viewArr.length == this.b) {
                return;
            }
        }
        this.d = new View[this.b];
    }

    private final void by(View view, int i, boolean z) {
        int i2;
        int i3;
        jq jqVar = (jq) view.getLayoutParams();
        Rect rect = jqVar.d;
        int i4 = rect.top + rect.bottom + jqVar.topMargin + jqVar.bottomMargin;
        int i5 = rect.left + rect.right + jqVar.leftMargin + jqVar.rightMargin;
        int c = c(jqVar.a, jqVar.b);
        if (this.k == 1) {
            i3 = am(c, i, i5, jqVar.width, false);
            i2 = am(this.l.k(), this.B, i4, jqVar.height, true);
        } else {
            int am = am(c, i, i4, jqVar.height, false);
            int am2 = am(this.l.k(), this.A, i5, jqVar.width, true);
            i2 = am;
            i3 = am2;
        }
        bz(view, i3, i2, z);
    }

    private final void bz(View view, int i, int i2, boolean z) {
        boolean aZ;
        kx kxVar = (kx) view.getLayoutParams();
        if (z) {
            aZ = true;
            if (this.w && kw.aW(view.getMeasuredWidth(), i, kxVar.width) && kw.aW(view.getMeasuredHeight(), i2, kxVar.height)) {
                aZ = false;
            }
        } else {
            aZ = aZ(view, i, i2, kxVar);
        }
        if (aZ) {
            view.measure(i, i2);
        }
    }

    @Override // defpackage.kw
    public final int a(la laVar, lh lhVar) {
        if (this.k == 1) {
            return Math.min(this.b, an());
        }
        if (lhVar.a() <= 0) {
            return 0;
        }
        return bq(laVar, lhVar, lhVar.a() - 1) + 1;
    }

    @Override // defpackage.kw
    public final int b(la laVar, lh lhVar) {
        if (this.k == 0) {
            return Math.min(this.b, an());
        }
        if (lhVar.a() <= 0) {
            return 0;
        }
        return bq(laVar, lhVar, lhVar.a() - 1) + 1;
    }

    final int c(int i, int i2) {
        if (this.k == 1 && Y()) {
            int[] iArr = this.c;
            int i3 = this.b - i;
            return iArr[i3] - iArr[i3 - i2];
        }
        int[] iArr2 = this.c;
        return iArr2[i2 + i] - iArr2[i];
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final int d(int i, la laVar, lh lhVar) {
        bA();
        bx();
        return super.d(i, laVar, lhVar);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final int e(int i, la laVar, lh lhVar) {
        bA();
        bx();
        return super.e(i, laVar, lhVar);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final kx f() {
        if (this.k == 0) {
            return new jq(-2, -1);
        }
        return new jq(-1, -2);
    }

    @Override // defpackage.kw
    public final kx g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new jq((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new jq(layoutParams);
    }

    @Override // defpackage.kw
    public final kx h(Context context, AttributeSet attributeSet) {
        return new jq(context, attributeSet);
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    public final View i(la laVar, lh lhVar, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int al = al();
        if (z2) {
            i = -1;
            i2 = al() - 1;
            i3 = -1;
        } else {
            i = al;
            i2 = 0;
            i3 = 1;
        }
        int a = lhVar.a();
        P();
        int j = this.l.j();
        int f = this.l.f();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View ax = ax(i2);
            int bh = bh(ax);
            if (bh >= 0 && bh < a && br(laVar, lhVar, bh) == 0) {
                if (((kx) ax.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = ax;
                    }
                } else if (this.l.d(ax) < f && this.l.a(ax) >= j) {
                    return ax;
                } else {
                    if (view == null) {
                        view = ax;
                    }
                }
            }
            i2 += i3;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cd, code lost:
        if (r13 == r10) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ed, code lost:
        if (r13 == r4) goto L44;
     */
    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View j(View view, int i, la laVar, lh lhVar) {
        boolean z;
        int al;
        int i2;
        int i3;
        boolean z2;
        View view2;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        la laVar2 = laVar;
        lh lhVar2 = lhVar;
        View aw = aw(view);
        if (aw == null) {
            return null;
        }
        jq jqVar = (jq) aw.getLayoutParams();
        int i6 = jqVar.a;
        int i7 = jqVar.b + i6;
        if (super.j(view, i, laVar, lhVar) == null) {
            return null;
        }
        if (G(i) != 1) {
            z = false;
        } else {
            z = true;
        }
        int i8 = -1;
        if (z != this.m) {
            i3 = al() - 1;
            al = -1;
            i2 = -1;
        } else {
            al = al();
            i2 = 1;
            i3 = 0;
        }
        if (this.k == 1 && Y()) {
            z2 = true;
        } else {
            z2 = false;
        }
        int bq = bq(laVar2, lhVar2, i3);
        View view3 = null;
        View view4 = null;
        int i9 = -1;
        int i10 = 0;
        int i11 = 0;
        while (i3 != al) {
            int bq2 = bq(laVar2, lhVar2, i3);
            View ax = ax(i3);
            if (ax == aw) {
                break;
            }
            if (ax.hasFocusable() && bq2 != bq) {
                if (view3 != null) {
                    break;
                }
                view2 = aw;
                i4 = al;
                view3 = null;
            } else {
                jq jqVar2 = (jq) ax.getLayoutParams();
                int i12 = jqVar2.a;
                view2 = aw;
                int i13 = jqVar2.b + i12;
                if (ax.hasFocusable() && i12 == i6 && i13 == i7) {
                    return ax;
                }
                if (ax.hasFocusable() && view3 == null) {
                    i5 = i10;
                    i4 = al;
                    view3 = null;
                } else if (!ax.hasFocusable() && view4 == null) {
                    i5 = i10;
                    i4 = al;
                } else {
                    i4 = al;
                    int min = Math.min(i13, i7) - Math.max(i12, i6);
                    if (ax.hasFocusable()) {
                        if (min <= i10) {
                            if (min == i10) {
                                if (i12 <= i8) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                            }
                            i5 = i10;
                            i10 = i5;
                        }
                        i5 = i10;
                    } else {
                        if (view3 == null) {
                            i5 = i10;
                            if (!this.E.n(ax) || !this.F.n(ax)) {
                                if (min <= i11) {
                                    if (min == i11) {
                                        if (i12 <= i9) {
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                    }
                                }
                            }
                            i10 = i5;
                        }
                        i5 = i10;
                        i10 = i5;
                    }
                }
                if (ax.hasFocusable()) {
                    view3 = ax;
                    i8 = jqVar2.a;
                    i10 = Math.min(i13, i7) - Math.max(i12, i6);
                } else {
                    int i14 = jqVar2.a;
                    i11 = Math.min(i13, i7) - Math.max(i12, i6);
                    view4 = ax;
                    i9 = i14;
                    i10 = i5;
                }
            }
            i3 += i2;
            laVar2 = laVar;
            lhVar2 = lhVar;
            aw = view2;
            al = i4;
        }
        if (view3 != null) {
            return view3;
        }
        return view4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x023f, code lost:
        r22.d = r5.hasFocusable() | r22.d;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x024b, code lost:
        java.util.Arrays.fill(r18.d, (java.lang.Object) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0251, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
        if (r11 != 1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
        r15 = 1;
        r14 = r13;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009b, code lost:
        r12 = r13 - 1;
        r14 = -1;
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
        if (r12 == r14) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
        r7 = r18.d[r12];
        r9 = (defpackage.jq) r7.getLayoutParams();
        r7 = bs(r19, r20, bh(r7));
        r9.b = r7;
        r9.a = r8;
        r8 = r8 + r7;
        r12 = r12 + r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00be, code lost:
        r1 = 0.0f;
        r2 = 0;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c1, code lost:
        if (r2 >= r13) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c3, code lost:
        r8 = r18.d[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
        if (r21.l != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
        if (r11 != 1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ce, code lost:
        aB(r8);
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d3, code lost:
        r12 = false;
        aC(r8, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
        if (r11 != 1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dc, code lost:
        az(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
        aA(r8, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
        aD(r8, r18.g);
        by(r8, r5, r12);
        r9 = r18.l.b(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
        if (r9 <= r7) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f3, code lost:
        r7 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f4, code lost:
        r8 = r18.l.c(r8) / ((defpackage.jq) r8.getLayoutParams()).b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0107, code lost:
        if (r8 <= r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010a, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010d, code lost:
        if (r10 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010f, code lost:
        bw(java.lang.Math.max(java.lang.Math.round(r1 * r18.b), r6));
        r7 = 0;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0120, code lost:
        if (r12 >= r13) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0122, code lost:
        r1 = r18.d[r12];
        by(r1, 1073741824, true);
        r1 = r18.l.b(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0132, code lost:
        if (r1 <= r7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0134, code lost:
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0135, code lost:
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0138, code lost:
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0139, code lost:
        if (r12 >= r13) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013b, code lost:
        r1 = r18.d[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0145, code lost:
        if (r18.l.b(r1) == r7) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
        r2 = (defpackage.jq) r1.getLayoutParams();
        r5 = r2.d;
        r6 = ((r5.top + r5.bottom) + r2.topMargin) + r2.bottomMargin;
        r8 = ((r5.left + r5.right) + r2.leftMargin) + r2.rightMargin;
        r5 = c(r2.a, r2.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0170, code lost:
        if (r18.k != 1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0172, code lost:
        r2 = am(r5, 1073741824, r8, r2.width, false);
        r5 = android.view.View.MeasureSpec.makeMeasureSpec(r7 - r6, 1073741824);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0182, code lost:
        r8 = android.view.View.MeasureSpec.makeMeasureSpec(r7 - r8, 1073741824);
        r5 = am(r5, 1073741824, r6, r2.height, false);
        r2 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0192, code lost:
        bz(r1, r2, r5, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x019a, code lost:
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019d, code lost:
        r22.a = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a3, code lost:
        if (r18.k != 1) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a8, code lost:
        if (r21.f != (-1)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01aa, code lost:
        r12 = r21.b;
        r2 = 0;
        r3 = 0;
        r12 = r12 - r7;
        r1 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b6, code lost:
        r12 = r21.b;
        r1 = r12 + r7;
        r2 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01c0, code lost:
        if (r21.f != (-1)) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c2, code lost:
        r12 = r21.b;
        r2 = r12 - r7;
        r1 = 0;
        r3 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ca, code lost:
        r12 = r21.b;
        r3 = r12 + r7;
        r1 = 0;
        r2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d1, code lost:
        r12 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d2, code lost:
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d3, code lost:
        if (r7 >= r13) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d5, code lost:
        r5 = r18.d[r7];
        r6 = (defpackage.jq) r5.getLayoutParams();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e2, code lost:
        if (r18.k != 1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e8, code lost:
        if (Y() == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ea, code lost:
        r2 = as() + r18.c[r18.b - r6.a];
        r3 = r2;
        r2 = r2 - r18.l.c(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0206, code lost:
        r2 = as() + r18.c[r6.a];
        r3 = r18.l.c(r5) + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0219, code lost:
        r1 = au() + r18.c[r6.a];
        r12 = r1;
        r1 = r18.l.c(r5) + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x022d, code lost:
        bj(r5, r2, r12, r3, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0234, code lost:
        if (r6.c() != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x023a, code lost:
        if (r6.b() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x023c, code lost:
        r22.c = true;
     */
    @Override // android.support.v7.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(la laVar, lh lhVar, jw jwVar, jv jvVar) {
        int i;
        boolean z;
        View a;
        int i2 = this.l.i();
        if (al() > 0) {
            i = this.c[this.b];
        } else {
            i = 0;
        }
        if (i2 != 1073741824) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bA();
        }
        int i3 = jwVar.e;
        int i4 = this.b;
        if (i3 != 1) {
            i4 = br(laVar, lhVar, jwVar.d) + bs(laVar, lhVar, jwVar.d);
        }
        int i5 = 0;
        while (i5 < this.b && jwVar.d(lhVar) && i4 > 0) {
            int i6 = jwVar.d;
            int bs = bs(laVar, lhVar, i6);
            if (bs <= this.b) {
                i4 -= bs;
                if (i4 < 0 || (a = jwVar.a(laVar)) == null) {
                    break;
                }
                this.d[i5] = a;
                i5++;
            } else {
                throw new IllegalArgumentException("Item at position " + i6 + " requires " + bs + " spans but GridLayoutManager has only " + this.b + " spans.");
            }
        }
        jvVar.b = true;
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    public final void l(la laVar, lh lhVar, ju juVar, int i) {
        bA();
        if (lhVar.a() > 0 && !lhVar.g) {
            int br = br(laVar, lhVar, juVar.b);
            if (i == 1) {
                while (br > 0) {
                    int i2 = juVar.b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    juVar.b = i3;
                    br = br(laVar, lhVar, i3);
                }
            } else {
                int a = lhVar.a() - 1;
                int i4 = juVar.b;
                while (i4 < a) {
                    int i5 = i4 + 1;
                    int br2 = br(laVar, lhVar, i5);
                    if (br2 <= br) {
                        break;
                    }
                    i4 = i5;
                    br = br2;
                }
                juVar.b = i4;
            }
        }
        bx();
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final void m(la laVar, lh lhVar, xq xqVar) {
        super.m(laVar, lhVar, xqVar);
        xqVar.o(GridView.class.getName());
        kp kpVar = this.s.m;
        if (kpVar != null && kpVar.b() > 1) {
            xqVar.h(xp.j);
        }
    }

    @Override // defpackage.kw
    public final void n(la laVar, lh lhVar, View view, xq xqVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof jq)) {
            super.aI(view, xqVar);
            return;
        }
        jq jqVar = (jq) layoutParams;
        int bq = bq(laVar, lhVar, jqVar.a());
        if (this.k == 0) {
            xqVar.q(bdx.I(jqVar.a, jqVar.b, bq, 1));
        } else {
            xqVar.q(bdx.I(bq, 1, jqVar.a, jqVar.b));
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final void o(la laVar, lh lhVar) {
        if (lhVar.g) {
            int al = al();
            for (int i = 0; i < al; i++) {
                jq jqVar = (jq) ax(i).getLayoutParams();
                int a = jqVar.a();
                this.e.put(a, jqVar.b);
                this.f.put(a, jqVar.a);
            }
        }
        super.o(laVar, lhVar);
        this.e.clear();
        this.f.clear();
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final void p(lh lhVar) {
        View M;
        super.p(lhVar);
        this.a = false;
        int i = this.H;
        if (i != -1 && (M = M(i)) != null) {
            M.sendAccessibilityEvent(67108864);
            this.H = -1;
        }
    }

    @Override // defpackage.kw
    public final void q(Rect rect, int i, int i2) {
        int ak;
        int ak2;
        if (this.c == null) {
            super.q(rect, i, i2);
        }
        int as = as() + at();
        int au = au() + ar();
        if (this.k == 1) {
            ak2 = ak(i2, rect.height() + au, ap());
            int[] iArr = this.c;
            ak = ak(i, iArr[iArr.length - 1] + as, aq());
        } else {
            ak = ak(i, rect.width() + as, aq());
            int[] iArr2 = this.c;
            ak2 = ak(i2, iArr2[iArr2.length - 1] + au, ap());
        }
        aS(ak, ak2);
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    public final void r(boolean z) {
        if (!z) {
            super.r(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // defpackage.kw
    public final boolean s(kx kxVar) {
        return kxVar instanceof jq;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x025f  */
    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(int i, Bundle bundle) {
        View view;
        lk f;
        int i2;
        int i3 = -1;
        if (i == xp.j.a()) {
            if (i != -1) {
                int i4 = 0;
                while (true) {
                    if (i4 < al()) {
                        if (((View) Objects.requireNonNull(ax(i4))).isAccessibilityFocused()) {
                            view = ax(i4);
                            break;
                        }
                        i4++;
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view != null && bundle != null) {
                    int i5 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
                    if (G.contains(Integer.valueOf(i5)) && (f = this.s.f(view)) != null) {
                        int a = f.a();
                        int bp = bp(a);
                        int bo = bo(a);
                        if (bp >= 0 && bo >= 0) {
                            if (!bu(a).contains(Integer.valueOf(this.h)) || !bt(a).contains(Integer.valueOf(this.i))) {
                                this.h = bp;
                                this.i = bo;
                            }
                            int i6 = this.h;
                            if (i6 == -1) {
                                i6 = bp;
                            }
                            int i7 = this.i;
                            if (i7 != -1) {
                                bo = i7;
                            }
                            if (i5 != 17) {
                                if (i5 != 33) {
                                    if (i5 != 66) {
                                        if (i5 == 130) {
                                            i2 = a + 1;
                                            while (i2 < an()) {
                                                int bp2 = bp(i2);
                                                int bo2 = bo(i2);
                                                if (bp2 < 0 || bo2 < 0) {
                                                    break;
                                                } else if (this.k == 1) {
                                                    if (bp2 > i6 && (bo2 == bo || bt(i2).contains(Integer.valueOf(bo)))) {
                                                        this.h = bp2;
                                                        break;
                                                    }
                                                    i2++;
                                                } else {
                                                    if (bp2 > i6 && bo2 == bo) {
                                                        this.h = bp(i2);
                                                        break;
                                                    }
                                                    i2++;
                                                }
                                            }
                                            i2 = -1;
                                            if (i2 == -1) {
                                                if (this.k == 0) {
                                                    if (i5 == 17) {
                                                        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
                                                        int i8 = 0;
                                                        loop2: while (true) {
                                                            if (i8 < an()) {
                                                                for (Integer num : bu(i8)) {
                                                                    if (num.intValue() < 0) {
                                                                        break loop2;
                                                                    }
                                                                    treeMap.put(num, Integer.valueOf(i8));
                                                                }
                                                                i8++;
                                                            } else {
                                                                for (Integer num2 : treeMap.keySet()) {
                                                                    int intValue = num2.intValue();
                                                                    if (intValue < bp) {
                                                                        i2 = ((Integer) treeMap.get(num2)).intValue();
                                                                        this.h = intValue;
                                                                        this.i = bo(i2);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (i5 == 66) {
                                                        TreeMap treeMap2 = new TreeMap();
                                                        int i9 = 0;
                                                        loop5: while (true) {
                                                            if (i9 < an()) {
                                                                for (Integer num3 : bu(i9)) {
                                                                    if (num3.intValue() < 0) {
                                                                        break loop5;
                                                                    } else if (!treeMap2.containsKey(num3)) {
                                                                        treeMap2.put(num3, Integer.valueOf(i9));
                                                                    }
                                                                }
                                                                i9++;
                                                            } else {
                                                                for (Integer num4 : treeMap2.keySet()) {
                                                                    int intValue2 = num4.intValue();
                                                                    if (intValue2 > bp) {
                                                                        i2 = ((Integer) treeMap2.get(num4)).intValue();
                                                                        this.h = intValue2;
                                                                        this.i = 0;
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i2 = -1;
                                            }
                                            if (i2 != -1) {
                                                S(i2);
                                                this.H = i2;
                                                return true;
                                            }
                                        }
                                    } else {
                                        i2 = a + 1;
                                        while (i2 < an()) {
                                            int bp3 = bp(i2);
                                            int bo3 = bo(i2);
                                            if (bp3 < 0 || bo3 < 0) {
                                                break;
                                            } else if (this.k == 1) {
                                                if ((bp3 == i6 && bo3 > bo) || bp3 > i6) {
                                                    this.h = bp3;
                                                    this.i = bo3;
                                                    break;
                                                }
                                                i2++;
                                            } else {
                                                if (bo3 > bo && bu(i2).contains(Integer.valueOf(i6))) {
                                                    this.i = bo3;
                                                    break;
                                                }
                                                i2++;
                                            }
                                        }
                                        i2 = -1;
                                        if (i2 == -1) {
                                        }
                                        if (i2 != -1) {
                                        }
                                    }
                                } else {
                                    i2 = a - 1;
                                    while (i2 >= 0) {
                                        int bp4 = bp(i2);
                                        int bo4 = bo(i2);
                                        if (bp4 < 0 || bo4 < 0) {
                                            break;
                                        } else if (this.k == 1) {
                                            if (bp4 < i6 && bt(i2).contains(Integer.valueOf(bo))) {
                                                this.h = bp4;
                                                break;
                                            }
                                            i2--;
                                        } else {
                                            if (bp4 < i6 && bo4 == bo) {
                                                this.h = ((Integer) Collections.max(bu(i2))).intValue();
                                                break;
                                            }
                                            i2--;
                                        }
                                    }
                                    i2 = -1;
                                    if (i2 == -1) {
                                    }
                                    if (i2 != -1) {
                                    }
                                }
                            } else {
                                i2 = a - 1;
                                while (i2 >= 0) {
                                    int bp5 = bp(i2);
                                    int bo5 = bo(i2);
                                    if (bp5 < 0 || bo5 < 0) {
                                        break;
                                    } else if (this.k == 1) {
                                        if ((bp5 == i6 && bo5 < bo) || bp5 < i6) {
                                            this.h = bp5;
                                            this.i = bo5;
                                            break;
                                        }
                                        i2--;
                                    } else {
                                        if (bu(i2).contains(Integer.valueOf(i6)) && bo5 < bo) {
                                            this.i = bo5;
                                            break;
                                        }
                                        i2--;
                                    }
                                }
                                i2 = -1;
                                if (i2 == -1) {
                                }
                                if (i2 != -1) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
            i = -1;
        }
        if (i == 16908343) {
            if (bundle != null) {
                int i10 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                int i11 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i10 != -1 && i11 != -1) {
                    int b = this.s.m.b();
                    for (int i12 = 0; i12 < b; i12++) {
                        RecyclerView recyclerView = this.s;
                        int br = br(recyclerView.e, recyclerView.K, i12);
                        RecyclerView recyclerView2 = this.s;
                        int bq = bq(recyclerView2.e, recyclerView2.K, i12);
                        if (this.k == 1) {
                            if (br == i11 && bq == i10) {
                                i3 = i12;
                                break;
                            }
                        } else {
                            if (br == i10 && bq == i11) {
                                i3 = i12;
                                break;
                            }
                        }
                    }
                    if (i3 >= 0) {
                        ai(i3);
                        return true;
                    }
                }
                return false;
            }
            i = 16908343;
        }
        return super.t(i, bundle);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, defpackage.kw
    public final boolean u() {
        if (this.p == null && !this.a) {
            return true;
        }
        return false;
    }

    @Override // android.support.v7.widget.LinearLayoutManager
    public final void v(lh lhVar, jw jwVar, jn jnVar) {
        int i = this.b;
        for (int i2 = 0; i2 < this.b && jwVar.d(lhVar) && i > 0; i2++) {
            jnVar.a(jwVar.d, Math.max(0, jwVar.g));
            i--;
            jwVar.d += jwVar.e;
        }
    }

    @Override // defpackage.kw
    public final void w(int i, int i2) {
        this.j.i();
        this.j.h();
    }

    @Override // defpackage.kw
    public final void x() {
        this.j.i();
        this.j.h();
    }

    @Override // defpackage.kw
    public final void y(int i, int i2) {
        this.j.i();
        this.j.h();
    }

    @Override // defpackage.kw
    public final void z(int i, int i2) {
        this.j.i();
        this.j.h();
    }
}
