package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EdgeEffect;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: kr  reason: default package */
/* loaded from: classes.dex */
public class kr {
    public kr() {
    }

    public static void A(String str) {
        throw new IllegalStateException(str);
    }

    public static void m(View view, float f) {
        try {
            view.setFrameContentVelocity(f);
        } catch (LinkageError unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void o(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof mw) {
                    editorInfo.hintText = ((mw) parent).a();
                    return;
                }
            }
        }
    }

    public static int p(lh lhVar, kl klVar, View view, View view2, kw kwVar, boolean z) {
        if (kwVar.al() != 0 && lhVar.a() != 0 && view != null && view2 != null) {
            if (!z) {
                return Math.abs(kw.bh(view) - kw.bh(view2)) + 1;
            }
            return Math.min(klVar.k(), klVar.a(view2) - klVar.d(view));
        }
        return 0;
    }

    public static int q(lh lhVar, kl klVar, View view, View view2, kw kwVar, boolean z, boolean z2) {
        int max;
        if (kwVar.al() == 0 || lhVar.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(kw.bh(view), kw.bh(view2));
        int max2 = Math.max(kw.bh(view), kw.bh(view2));
        if (z2) {
            max = Math.max(0, (lhVar.a() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(klVar.a(view2) - klVar.d(view)) / (Math.abs(kw.bh(view) - kw.bh(view2)) + 1))) + (klVar.j() - klVar.d(view)));
    }

    public static int r(lh lhVar, kl klVar, View view, View view2, kw kwVar, boolean z) {
        if (kwVar.al() != 0 && lhVar.a() != 0 && view != null && view2 != null) {
            if (!z) {
                return lhVar.a();
            }
            return (int) (((klVar.a(view2) - klVar.d(view)) / (Math.abs(kw.bh(view) - kw.bh(view2)) + 1)) * lhVar.a());
        }
        return 0;
    }

    public static sb s(ri riVar, int i, ArrayList arrayList, sb sbVar) {
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            i2 = riVar.ao;
        } else {
            i2 = riVar.ap;
        }
        if (i2 != -1 && (sbVar == null || i2 != sbVar.c)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                sb sbVar2 = (sb) arrayList.get(i5);
                if (sbVar2.c == i2) {
                    if (sbVar != null) {
                        sbVar.c(i, sbVar2);
                        arrayList.remove(sbVar);
                    }
                    sbVar = sbVar2;
                } else {
                    i5++;
                }
            }
        } else if (i2 != -1) {
            return sbVar;
        }
        if (sbVar == null) {
            if (riVar instanceof rm) {
                rm rmVar = (rm) riVar;
                int i6 = 0;
                while (true) {
                    if (i6 < rmVar.as) {
                        ri riVar2 = rmVar.ar[i6];
                        if (i == 0) {
                            i4 = riVar2.ao;
                            if (i4 != -1) {
                                break;
                            }
                            i6++;
                        } else {
                            i4 = riVar2.ap;
                            if (i4 != -1) {
                                break;
                            }
                            i6++;
                        }
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                if (i4 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        sb sbVar3 = (sb) arrayList.get(i7);
                        if (sbVar3.c == i4) {
                            sbVar = sbVar3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (sbVar == null) {
                sbVar = new sb(i);
            }
            arrayList.add(sbVar);
        }
        if (sbVar.d(riVar)) {
            if (riVar instanceof rl) {
                rl rlVar = (rl) riVar;
                rh rhVar = rlVar.d;
                if (rlVar.ar == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                rhVar.c(i3, arrayList, sbVar);
            }
            if (i == 0) {
                riVar.ao = sbVar.c;
                riVar.J.c(0, arrayList, sbVar);
                riVar.L.c(0, arrayList, sbVar);
            } else {
                riVar.ap = sbVar.c;
                riVar.K.c(1, arrayList, sbVar);
                riVar.N.c(1, arrayList, sbVar);
                riVar.M.c(1, arrayList, sbVar);
            }
            riVar.Q.c(i, arrayList, sbVar);
        }
        return sbVar;
    }

    public static sb t(ArrayList arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb sbVar = (sb) arrayList.get(i2);
            if (i == sbVar.c) {
                return sbVar;
            }
        }
        return null;
    }

    public static boolean u(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        if (i3 != 1 && i3 != 2 && (i3 != 4 || i == 2)) {
            z = false;
        } else {
            z = true;
        }
        if (i4 != 1 && i4 != 2 && (i4 != 4 || i2 == 2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x029b, code lost:
        if (r4.d == r7) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0115, code lost:
        if (r6.d == r5) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:196:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0453 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0710 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x074c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x076a A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(rj rjVar, qz qzVar, ArrayList arrayList, int i) {
        int i2;
        rg[] rgVarArr;
        int i3;
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        ri riVar;
        int i5;
        rg[] rgVarArr2;
        ArrayList arrayList2;
        ri riVar2;
        ri riVar3;
        int i6;
        ri riVar4;
        ri riVar5;
        ri riVar6;
        boolean z7;
        ri riVar7;
        ri riVar8;
        boolean z8;
        ri riVar9;
        int i7;
        ri riVar10;
        ri riVar11;
        rd rdVar;
        rd rdVar2;
        rh rhVar;
        rd rdVar3;
        int i8;
        rd rdVar4;
        boolean z9;
        rd rdVar5;
        ri riVar12;
        rh rhVar2;
        int i9;
        rd rdVar6;
        ri riVar13;
        boolean z10;
        int i10;
        int i11;
        ri riVar14;
        int i12;
        rh rhVar3;
        ri riVar15;
        rh rhVar4;
        rh rhVar5;
        rd rdVar7;
        rh rhVar6;
        rd rdVar8;
        rd rdVar9;
        rd rdVar10;
        float f2;
        int size;
        float f3;
        int i13;
        ArrayList arrayList3;
        int i14;
        float f4;
        ri riVar16;
        int i15;
        boolean z11;
        ri riVar17;
        ri riVar18;
        ri riVar19;
        int i16;
        int i17;
        boolean z12;
        int i18;
        boolean z13;
        boolean z14;
        ri riVar20;
        int h;
        rj rjVar2 = rjVar;
        ArrayList arrayList4 = arrayList;
        int i19 = 2;
        if (i == 0) {
            i2 = rjVar2.at;
            rgVarArr = rjVar2.aw;
            i3 = 0;
        } else {
            i2 = rjVar2.au;
            rgVarArr = rjVar2.av;
            i3 = 2;
        }
        int i20 = 0;
        while (i20 < i2) {
            rg rgVar = rgVarArr[i20];
            if (!rgVar.t) {
                int i21 = rgVar.o;
                int i22 = i21 + i21;
                ri riVar21 = rgVar.a;
                ri riVar22 = riVar21;
                boolean z15 = false;
                while (!z15) {
                    int i23 = i22 + 1;
                    rgVar.i++;
                    ri[] riVarArr = riVar21.an;
                    int i24 = rgVar.o;
                    riVarArr[i24] = null;
                    riVar21.am[i24] = null;
                    if (riVar21.ah != 8) {
                        rgVar.l++;
                        if (riVar21.L(i24) != 3) {
                            int i25 = rgVar.m;
                            if (rgVar.o == 0) {
                                h = riVar21.j();
                            } else {
                                h = riVar21.h();
                            }
                            rgVar.m = i25 + h;
                        }
                        int b = rgVar.m + riVar21.R[i22].b();
                        rgVar.m = b;
                        rgVar.m = b + riVar21.R[i23].b();
                        int b2 = rgVar.n + riVar21.R[i22].b();
                        rgVar.n = b2;
                        rgVar.n = b2 + riVar21.R[i23].b();
                        if (rgVar.b == null) {
                            rgVar.b = riVar21;
                        }
                        rgVar.d = riVar21;
                        int[] iArr = riVar21.aq;
                        int i26 = rgVar.o;
                        if (iArr[i26] == 3) {
                            int i27 = riVar21.u[i26];
                            if (i27 != 0 && i27 != 3) {
                                if (i27 == i19) {
                                    i27 = i19;
                                }
                                int i28 = rgVar.o;
                            }
                            rgVar.j++;
                            float f5 = riVar21.al[i26];
                            if (f5 > 0.0f) {
                                rgVar.k += f5;
                            }
                            if (riVar21.ah != 8 && (i27 == 0 || i27 == 3)) {
                                if (f5 < 0.0f) {
                                    rgVar.q = true;
                                } else {
                                    rgVar.r = true;
                                }
                                if (rgVar.h == null) {
                                    rgVar.h = new ArrayList();
                                }
                                rgVar.h.add(riVar21);
                            }
                            if (rgVar.f == null) {
                                rgVar.f = riVar21;
                            }
                            ri riVar23 = rgVar.g;
                            if (riVar23 != null) {
                                riVar23.am[rgVar.o] = riVar21;
                            }
                            rgVar.g = riVar21;
                            int i282 = rgVar.o;
                        }
                    }
                    if (riVar22 != riVar21) {
                        riVar22.an[rgVar.o] = riVar21;
                    }
                    rh rhVar7 = riVar21.R[i23].e;
                    if (rhVar7 != null) {
                        riVar20 = rhVar7.d;
                        rh rhVar8 = riVar20.R[i22].e;
                        if (rhVar8 != null) {
                        }
                    }
                    riVar20 = null;
                    if (riVar20 != null) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (riVar20 == null) {
                        riVar20 = riVar21;
                    }
                    riVar22 = riVar21;
                    i19 = 2;
                    riVar21 = riVar20;
                }
                ri riVar24 = rgVar.b;
                if (riVar24 != null) {
                    rgVar.m -= riVar24.R[i22].b();
                }
                ri riVar25 = rgVar.d;
                if (riVar25 != null) {
                    rgVar.m -= riVar25.R[i22 + 1].b();
                }
                rgVar.c = riVar21;
                if (rgVar.o == 0 && rgVar.p) {
                    rgVar.e = rgVar.c;
                } else {
                    rgVar.e = rgVar.a;
                }
                if (rgVar.r && rgVar.q) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                rgVar.s = z14;
            }
            rgVar.t = true;
            if (arrayList4 != null && !arrayList4.contains(rgVar.a)) {
                i4 = i20;
                i5 = i2;
                rgVarArr2 = rgVarArr;
            } else {
                ri riVar26 = rgVar.a;
                ri riVar27 = rgVar.c;
                ri riVar28 = rgVar.b;
                ri riVar29 = rgVar.d;
                ri riVar30 = rgVar.e;
                float f6 = rgVar.k;
                ri riVar31 = rgVar.f;
                ri riVar32 = rgVar.g;
                int i29 = rjVar2.aq[i];
                if (i == 0) {
                    int i30 = riVar30.aj;
                    if (i30 == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (i30 == 1) {
                        z13 = true;
                        i18 = 2;
                    } else {
                        i18 = 2;
                        z13 = false;
                    }
                    if (i30 == i18) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    f = f6;
                    i4 = i20;
                    riVar = riVar26;
                    z4 = z12;
                    z5 = false;
                    z6 = z13;
                } else {
                    int i31 = riVar30.ak;
                    if (i31 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f = f6;
                    if (i31 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i31 == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    i4 = i20;
                    z4 = z;
                    z5 = false;
                    z6 = z2;
                    riVar = riVar26;
                }
                while (!z5) {
                    int i32 = i3 + 1;
                    rh rhVar9 = riVar.R[i3];
                    if (true != z3) {
                        i15 = 4;
                    } else {
                        i15 = 1;
                    }
                    int b3 = rhVar9.b();
                    int i33 = i2;
                    rg[] rgVarArr3 = rgVarArr;
                    if (riVar.aq[i] == 3 && riVar.u[i] == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    rh rhVar10 = rhVar9.e;
                    if (rhVar10 != null && riVar != riVar26) {
                        b3 += rhVar10.b();
                    }
                    if (z3 && riVar != riVar26 && riVar != riVar28) {
                        i15 = 8;
                    }
                    if (rhVar10 != null) {
                        if (riVar == riVar28) {
                            riVar17 = riVar30;
                            riVar18 = riVar26;
                            qzVar.g(rhVar9.h, rhVar10.h, b3, 6);
                        } else {
                            riVar17 = riVar30;
                            riVar18 = riVar26;
                            qzVar.g(rhVar9.h, rhVar10.h, b3, 8);
                        }
                        if (z11 && !z3) {
                            i15 = 5;
                        }
                        if (riVar == riVar28 && z3 && riVar.T[i]) {
                            i17 = 5;
                        } else {
                            i17 = i15;
                        }
                        qzVar.m(rhVar9.h, rhVar9.e.h, b3, i17);
                    } else {
                        riVar17 = riVar30;
                        riVar18 = riVar26;
                    }
                    if (i29 == 2) {
                        if (riVar.ah != 8 && riVar.aq[i] == 3) {
                            rh[] rhVarArr = riVar.R;
                            i16 = 0;
                            qzVar.g(rhVarArr[i32].h, rhVarArr[i3].h, 0, 5);
                        } else {
                            i16 = 0;
                        }
                        qzVar.g(riVar.R[i3].h, rjVar2.R[i3].h, i16, 8);
                    }
                    rh rhVar11 = riVar.R[i32].e;
                    if (rhVar11 != null) {
                        riVar19 = rhVar11.d;
                        rh rhVar12 = riVar19.R[i3].e;
                        if (rhVar12 != null) {
                        }
                    }
                    riVar19 = null;
                    if (riVar19 != null) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (riVar19 != null) {
                        riVar = riVar19;
                    }
                    i2 = i33;
                    rgVarArr = rgVarArr3;
                    riVar30 = riVar17;
                    riVar26 = riVar18;
                }
                ri riVar33 = riVar30;
                ri riVar34 = riVar26;
                i5 = i2;
                rgVarArr2 = rgVarArr;
                if (riVar29 != null) {
                    int i34 = i3 + 1;
                    if (riVar27.R[i34].e != null) {
                        rh rhVar13 = riVar29.R[i34];
                        if (riVar29.aq[i] == 3 && riVar29.u[i] == 0 && !z3) {
                            rh rhVar14 = rhVar13.e;
                            if (rhVar14.d == rjVar2) {
                                qzVar.m(rhVar13.h, rhVar14.h, -rhVar13.b(), 5);
                                qzVar.h(rhVar13.h, riVar27.R[i34].e.h, -rhVar13.b(), 6);
                                if (i29 == 2) {
                                    int i35 = i3 + 1;
                                    rd rdVar11 = rjVar2.R[i35].h;
                                    rh rhVar15 = riVar27.R[i35];
                                    qzVar.g(rdVar11, rhVar15.h, rhVar15.b(), 8);
                                }
                                arrayList2 = rgVar.h;
                                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                                    if (!rgVar.q && !rgVar.s) {
                                        f3 = rgVar.j;
                                    } else {
                                        f3 = f;
                                    }
                                    ri riVar35 = null;
                                    i13 = 0;
                                    float f7 = 0.0f;
                                    while (i13 < size) {
                                        ri riVar36 = (ri) arrayList2.get(i13);
                                        float f8 = riVar36.al[i];
                                        if (f8 < 0.0f) {
                                            if (rgVar.s) {
                                                rh[] rhVarArr2 = riVar36.R;
                                                qzVar.m(rhVarArr2[i3 + 1].h, rhVarArr2[i3].h, 0, 4);
                                                arrayList3 = arrayList2;
                                                i14 = size;
                                                f4 = f3;
                                                i13++;
                                                size = i14;
                                                arrayList2 = arrayList3;
                                                f3 = f4;
                                            } else {
                                                f8 = 1.0f;
                                            }
                                        }
                                        int i36 = (f8 > 0.0f ? 1 : (f8 == 0.0f ? 0 : -1));
                                        if (i36 == 0) {
                                            rh[] rhVarArr3 = riVar36.R;
                                            qzVar.m(rhVarArr3[i3 + 1].h, rhVarArr3[i3].h, 0, 8);
                                            arrayList3 = arrayList2;
                                            i14 = size;
                                            f4 = f3;
                                            i13++;
                                            size = i14;
                                            arrayList2 = arrayList3;
                                            f3 = f4;
                                        } else {
                                            if (riVar35 != null) {
                                                int i37 = i3 + 1;
                                                rh[] rhVarArr4 = riVar35.R;
                                                rd rdVar12 = rhVarArr4[i3].h;
                                                rd rdVar13 = rhVarArr4[i37].h;
                                                rh[] rhVarArr5 = riVar36.R;
                                                arrayList3 = arrayList2;
                                                rd rdVar14 = rhVarArr5[i3].h;
                                                rd rdVar15 = rhVarArr5[i37].h;
                                                i14 = size;
                                                qy a = qzVar.a();
                                                riVar16 = riVar36;
                                                a.b = 0.0f;
                                                if (f3 != 0.0f && f7 != f8) {
                                                    if (f7 == 0.0f) {
                                                        a.e.g(rdVar12, 1.0f);
                                                        a.e.g(rdVar13, -1.0f);
                                                    } else if (i36 == 0) {
                                                        a.e.g(rdVar14, 1.0f);
                                                        a.e.g(rdVar15, -1.0f);
                                                    } else {
                                                        f4 = f3;
                                                        a.e.g(rdVar12, 1.0f);
                                                        a.e.g(rdVar13, -1.0f);
                                                        float f9 = (f7 / f3) / (f8 / f3);
                                                        a.e.g(rdVar15, f9);
                                                        a.e.g(rdVar14, -f9);
                                                    }
                                                    f4 = f3;
                                                } else {
                                                    f4 = f3;
                                                    a.e.g(rdVar12, 1.0f);
                                                    a.e.g(rdVar13, -1.0f);
                                                    a.e.g(rdVar15, 1.0f);
                                                    a.e.g(rdVar14, -1.0f);
                                                }
                                                qzVar.e(a);
                                            } else {
                                                arrayList3 = arrayList2;
                                                i14 = size;
                                                f4 = f3;
                                                riVar16 = riVar36;
                                            }
                                            f7 = f8;
                                            riVar35 = riVar16;
                                            i13++;
                                            size = i14;
                                            arrayList2 = arrayList3;
                                            f3 = f4;
                                        }
                                    }
                                }
                                if (riVar28 == null && (riVar28 == riVar29 || z3)) {
                                    int i38 = i3 + 1;
                                    rh rhVar16 = riVar34.R[i3];
                                    rh rhVar17 = riVar27.R[i38];
                                    rh rhVar18 = rhVar16.e;
                                    if (rhVar18 != null) {
                                        rdVar9 = rhVar18.h;
                                    } else {
                                        rdVar9 = null;
                                    }
                                    rh rhVar19 = rhVar17.e;
                                    if (rhVar19 != null) {
                                        rdVar10 = rhVar19.h;
                                    } else {
                                        rdVar10 = null;
                                    }
                                    rh rhVar20 = riVar28.R[i3];
                                    if (riVar29 != null) {
                                        rhVar17 = riVar29.R[i38];
                                    }
                                    if (rdVar9 != null && rdVar10 != null) {
                                        if (i == 0) {
                                            f2 = riVar33.ae;
                                        } else {
                                            f2 = riVar33.af;
                                        }
                                        riVar2 = riVar29;
                                        float f10 = f2;
                                        riVar3 = riVar28;
                                        qzVar.d(rhVar20.h, rdVar9, rhVar20.b(), f10, rdVar10, rhVar17.h, rhVar17.b(), 7);
                                    } else {
                                        riVar2 = riVar29;
                                        riVar3 = riVar28;
                                    }
                                } else {
                                    riVar2 = riVar29;
                                    riVar3 = riVar28;
                                    int i39 = i4;
                                    if (z4) {
                                        if (riVar3 != null) {
                                            int i40 = rgVar.j;
                                            if (i40 > 0 && rgVar.i == i40) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            ri riVar37 = riVar3;
                                            ri riVar38 = riVar37;
                                            while (riVar38 != null) {
                                                ri riVar39 = riVar38.an[i];
                                                while (riVar39 != null && riVar39.ah == 8) {
                                                    riVar39 = riVar39.an[i];
                                                }
                                                if (riVar39 == null && riVar38 != riVar2) {
                                                    riVar12 = riVar39;
                                                    riVar13 = riVar37;
                                                    z10 = z9;
                                                    i9 = i39;
                                                } else {
                                                    int i41 = i3 + 1;
                                                    rh rhVar21 = riVar38.R[i3];
                                                    rd rdVar16 = rhVar21.h;
                                                    rh rhVar22 = rhVar21.e;
                                                    if (rhVar22 != null) {
                                                        rdVar5 = rhVar22.h;
                                                    } else {
                                                        rdVar5 = null;
                                                    }
                                                    if (riVar37 != riVar38) {
                                                        rdVar5 = riVar37.R[i41].h;
                                                    } else if (riVar38 == riVar3) {
                                                        rh rhVar23 = riVar34.R[i3].e;
                                                        if (rhVar23 != null) {
                                                            rdVar5 = rhVar23.h;
                                                        } else {
                                                            rdVar5 = null;
                                                        }
                                                    }
                                                    int b4 = rhVar21.b();
                                                    int b5 = riVar38.R[i41].b();
                                                    if (riVar39 != null) {
                                                        rhVar2 = riVar39.R[i3];
                                                        riVar12 = riVar39;
                                                        rdVar6 = rhVar2.h;
                                                    } else {
                                                        riVar12 = riVar39;
                                                        rhVar2 = riVar27.R[i41].e;
                                                        if (rhVar2 != null) {
                                                            rdVar6 = rhVar2.h;
                                                        } else {
                                                            i9 = i39;
                                                            rdVar6 = null;
                                                            rd rdVar17 = riVar38.R[i41].h;
                                                            if (rhVar2 != null) {
                                                                b5 += rhVar2.b();
                                                            }
                                                            int b6 = b4 + riVar37.R[i41].b();
                                                            if (rdVar16 == null && rdVar5 != null && rdVar6 != null && rdVar17 != null) {
                                                                if (riVar38 == riVar3) {
                                                                    b6 = riVar3.R[i3].b();
                                                                }
                                                                int i42 = b6;
                                                                if (riVar38 == riVar2) {
                                                                    i10 = riVar2.R[i41].b();
                                                                } else {
                                                                    i10 = b5;
                                                                }
                                                                if (true != z9) {
                                                                    i11 = 5;
                                                                } else {
                                                                    i11 = 8;
                                                                }
                                                                ri riVar40 = riVar37;
                                                                int i43 = i10;
                                                                z10 = z9;
                                                                riVar13 = riVar40;
                                                                riVar14 = riVar38;
                                                                qzVar.d(rdVar16, rdVar5, i42, 0.5f, rdVar6, rdVar17, i43, i11);
                                                                if (riVar14.ah == 8) {
                                                                    riVar37 = riVar14;
                                                                } else {
                                                                    riVar37 = riVar13;
                                                                }
                                                                z9 = z10;
                                                                riVar38 = riVar12;
                                                                i39 = i9;
                                                            } else {
                                                                riVar13 = riVar37;
                                                                z10 = z9;
                                                            }
                                                        }
                                                    }
                                                    i9 = i39;
                                                    rd rdVar172 = riVar38.R[i41].h;
                                                    if (rhVar2 != null) {
                                                    }
                                                    int b62 = b4 + riVar37.R[i41].b();
                                                    if (rdVar16 == null) {
                                                    }
                                                    riVar13 = riVar37;
                                                    z10 = z9;
                                                }
                                                riVar14 = riVar38;
                                                if (riVar14.ah == 8) {
                                                }
                                                z9 = z10;
                                                riVar38 = riVar12;
                                                i39 = i9;
                                            }
                                            i4 = i39;
                                        } else {
                                            i4 = i39;
                                            i6 = 8;
                                            riVar4 = null;
                                        }
                                    } else {
                                        i4 = i39;
                                        i6 = 8;
                                        riVar4 = riVar3;
                                    }
                                    if (!z6 && riVar3 != null) {
                                        int i44 = i3 + 1;
                                        int i45 = rgVar.j;
                                        if (i45 > 0 && rgVar.i == i45) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        ri riVar41 = riVar3;
                                        ri riVar42 = riVar41;
                                        while (riVar42 != null) {
                                            ri riVar43 = riVar42.an[i];
                                            while (riVar43 != null && riVar43.ah == i6) {
                                                riVar43 = riVar43.an[i];
                                            }
                                            if (riVar42 != riVar3 && riVar42 != riVar2 && riVar43 != null) {
                                                if (riVar43 == riVar2) {
                                                    riVar10 = null;
                                                } else {
                                                    riVar10 = riVar43;
                                                }
                                                rh rhVar24 = riVar42.R[i3];
                                                rd rdVar18 = rhVar24.h;
                                                rh rhVar25 = rhVar24.e;
                                                rd rdVar19 = riVar41.R[i44].h;
                                                int b7 = rhVar24.b();
                                                int b8 = riVar42.R[i44].b();
                                                if (riVar10 != null) {
                                                    rh rhVar26 = riVar10.R[i3];
                                                    rdVar2 = rhVar26.h;
                                                    riVar11 = riVar10;
                                                    rh rhVar27 = rhVar26.e;
                                                    if (rhVar27 != null) {
                                                        rdVar4 = rhVar27.h;
                                                    } else {
                                                        rdVar4 = null;
                                                    }
                                                    rdVar3 = rdVar4;
                                                    rhVar = rhVar26;
                                                } else {
                                                    riVar11 = riVar10;
                                                    rh rhVar28 = riVar2.R[i3];
                                                    if (rhVar28 != null) {
                                                        rdVar = rhVar28.h;
                                                    } else {
                                                        rdVar = null;
                                                    }
                                                    rdVar2 = rdVar;
                                                    rhVar = rhVar28;
                                                    rdVar3 = riVar42.R[i44].h;
                                                }
                                                if (rhVar != null) {
                                                    b8 += rhVar.b();
                                                }
                                                int i46 = b8;
                                                int b9 = riVar41.R[i44].b() + b7;
                                                if (true != z7) {
                                                    i8 = 4;
                                                } else {
                                                    i8 = 8;
                                                }
                                                if (rdVar18 != null && rdVar19 != null && rdVar2 != null && rdVar3 != null) {
                                                    riVar7 = riVar41;
                                                    rd rdVar20 = rdVar2;
                                                    riVar8 = riVar42;
                                                    z8 = z7;
                                                    riVar9 = riVar4;
                                                    i7 = 8;
                                                    qzVar.d(rdVar18, rdVar19, b9, 0.5f, rdVar20, rdVar3, i46, i8);
                                                } else {
                                                    riVar7 = riVar41;
                                                    riVar8 = riVar42;
                                                    z8 = z7;
                                                    riVar9 = riVar4;
                                                    i7 = 8;
                                                }
                                                riVar42 = riVar11;
                                            } else {
                                                riVar7 = riVar41;
                                                riVar8 = riVar42;
                                                z8 = z7;
                                                riVar9 = riVar4;
                                                i7 = i6;
                                                riVar42 = riVar43;
                                            }
                                            if (riVar8.ah != i7) {
                                                riVar41 = riVar8;
                                            } else {
                                                riVar41 = riVar7;
                                            }
                                            i6 = i7;
                                            riVar4 = riVar9;
                                            z7 = z8;
                                        }
                                        riVar5 = riVar4;
                                        rh rhVar29 = riVar3.R[i3];
                                        rh rhVar30 = riVar34.R[i3].e;
                                        rh rhVar31 = riVar2.R[i44];
                                        rh rhVar32 = riVar27.R[i44].e;
                                        if (rhVar30 != null) {
                                            if (riVar3 != riVar2) {
                                                qzVar.m(rhVar29.h, rhVar30.h, rhVar29.b(), 5);
                                            } else if (rhVar32 != null) {
                                                qzVar.d(rhVar29.h, rhVar30.h, rhVar29.b(), 0.5f, rhVar31.h, rhVar32.h, rhVar31.b(), 5);
                                            }
                                        }
                                        if (rhVar32 != null && riVar3 != riVar2) {
                                            qzVar.m(rhVar31.h, rhVar32.h, -rhVar31.b(), 5);
                                        }
                                    } else {
                                        riVar5 = riVar4;
                                    }
                                    riVar6 = riVar5;
                                    if ((!z4 || z6) && riVar6 != null && riVar6 != riVar2) {
                                        i12 = i3 + 1;
                                        rh[] rhVarArr6 = riVar6.R;
                                        rhVar3 = rhVarArr6[i3];
                                        if (riVar2 != null) {
                                            riVar15 = riVar6;
                                        } else {
                                            riVar15 = riVar2;
                                        }
                                        rhVar4 = riVar15.R[i12];
                                        rhVar5 = rhVar3.e;
                                        if (rhVar5 == null) {
                                            rdVar7 = rhVar5.h;
                                        } else {
                                            rdVar7 = null;
                                        }
                                        rhVar6 = rhVar4.e;
                                        if (rhVar6 == null) {
                                            rdVar8 = rhVar6.h;
                                        } else {
                                            rdVar8 = null;
                                        }
                                        if (riVar27 != riVar15) {
                                            rh rhVar33 = riVar27.R[i12].e;
                                            if (rhVar33 != null) {
                                                rdVar8 = rhVar33.h;
                                            } else {
                                                rdVar8 = null;
                                            }
                                        }
                                        if (riVar6 == riVar15) {
                                            rhVar4 = rhVarArr6[i12];
                                        }
                                        if (rdVar7 != null && rdVar8 != null) {
                                            qzVar.d(rhVar3.h, rdVar7, rhVar3.b(), 0.5f, rdVar8, rhVar4.h, riVar15.R[i12].b(), 5);
                                        }
                                    }
                                }
                                riVar6 = riVar3;
                                if (!z4) {
                                }
                                i12 = i3 + 1;
                                rh[] rhVarArr62 = riVar6.R;
                                rhVar3 = rhVarArr62[i3];
                                if (riVar2 != null) {
                                }
                                rhVar4 = riVar15.R[i12];
                                rhVar5 = rhVar3.e;
                                if (rhVar5 == null) {
                                }
                                rhVar6 = rhVar4.e;
                                if (rhVar6 == null) {
                                }
                                if (riVar27 != riVar15) {
                                }
                                if (riVar6 == riVar15) {
                                }
                                if (rdVar7 != null) {
                                    qzVar.d(rhVar3.h, rdVar7, rhVar3.b(), 0.5f, rdVar8, rhVar4.h, riVar15.R[i12].b(), 5);
                                }
                            }
                        }
                        if (z3) {
                            rh rhVar34 = rhVar13.e;
                            if (rhVar34.d == rjVar2) {
                                qzVar.m(rhVar13.h, rhVar34.h, -rhVar13.b(), 4);
                            }
                        }
                        qzVar.h(rhVar13.h, riVar27.R[i34].e.h, -rhVar13.b(), 6);
                        if (i29 == 2) {
                        }
                        arrayList2 = rgVar.h;
                        if (arrayList2 != null) {
                            if (!rgVar.q) {
                            }
                            f3 = f;
                            ri riVar352 = null;
                            i13 = 0;
                            float f72 = 0.0f;
                            while (i13 < size) {
                            }
                        }
                        if (riVar28 == null) {
                        }
                        riVar2 = riVar29;
                        riVar3 = riVar28;
                        int i392 = i4;
                        if (z4) {
                        }
                        if (!z6) {
                        }
                        riVar5 = riVar4;
                        riVar6 = riVar5;
                        if (!z4) {
                        }
                        i12 = i3 + 1;
                        rh[] rhVarArr622 = riVar6.R;
                        rhVar3 = rhVarArr622[i3];
                        if (riVar2 != null) {
                        }
                        rhVar4 = riVar15.R[i12];
                        rhVar5 = rhVar3.e;
                        if (rhVar5 == null) {
                        }
                        rhVar6 = rhVar4.e;
                        if (rhVar6 == null) {
                        }
                        if (riVar27 != riVar15) {
                        }
                        if (riVar6 == riVar15) {
                        }
                        if (rdVar7 != null) {
                        }
                    }
                }
                if (i29 == 2) {
                }
                arrayList2 = rgVar.h;
                if (arrayList2 != null) {
                }
                if (riVar28 == null) {
                }
                riVar2 = riVar29;
                riVar3 = riVar28;
                int i3922 = i4;
                if (z4) {
                }
                if (!z6) {
                }
                riVar5 = riVar4;
                riVar6 = riVar5;
                if (!z4) {
                }
                i12 = i3 + 1;
                rh[] rhVarArr6222 = riVar6.R;
                rhVar3 = rhVarArr6222[i3];
                if (riVar2 != null) {
                }
                rhVar4 = riVar15.R[i12];
                rhVar5 = rhVar3.e;
                if (rhVar5 == null) {
                }
                rhVar6 = rhVar4.e;
                if (rhVar6 == null) {
                }
                if (riVar27 != riVar15) {
                }
                if (riVar6 == riVar15) {
                }
                if (rdVar7 != null) {
                }
            }
            i20 = i4 + 1;
            i19 = 2;
            rjVar2 = rjVar;
            arrayList4 = arrayList;
            i2 = i5;
            rgVarArr = rgVarArr2;
        }
    }

    public static Object w(man manVar, oei oeiVar) {
        try {
            if (manVar.isDone()) {
                int i = qn.c;
                return a.i(manVar);
            }
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
            cancellableContinuationImpl.q();
            manVar.c(new qw(manVar, cancellableContinuationImpl), qt.a);
            cancellableContinuationImpl.r(new qu(manVar));
            Object a = cancellableContinuationImpl.a();
            if (a == oeq.a) {
                ogl.F(oeiVar);
            }
            return a;
        } catch (ExecutionException e) {
            throw x(e);
        }
    }

    public static Throwable x(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        ogo.b(cause);
        return cause;
    }

    public static man y(qq qqVar) {
        qo qoVar = new qo();
        qs qsVar = new qs(qoVar);
        qoVar.b = qsVar;
        qoVar.a = qqVar.getClass();
        try {
            qoVar.a = qqVar.a(qoVar);
        } catch (Exception e) {
            qsVar.a(e);
        }
        return qsVar;
    }

    public static void z(String str) {
        throw new IllegalArgumentException(str);
    }

    public void F() {
        throw null;
    }

    public void G(int i, int i2) {
        throw null;
    }

    public void H(int i, int i2) {
        throw null;
    }

    public void K(int i, Object obj) {
        J(i);
    }

    public void b(Rect rect, View view, RecyclerView recyclerView) {
        ((kx) view.getLayoutParams()).a();
        rect.set(0, 0, 0, 0);
    }

    public EdgeEffect n(RecyclerView recyclerView) {
        throw null;
    }

    public kr(char[] cArr) {
    }

    public kr(ri riVar) {
        new WeakReference(riVar);
        qz.o(riVar.J);
        qz.o(riVar.K);
        qz.o(riVar.L);
        qz.o(riVar.M);
        qz.o(riVar.N);
    }

    public void I() {
    }

    public void J(int i) {
    }

    public void c(RecyclerView recyclerView) {
    }

    public void j(Canvas canvas, RecyclerView recyclerView) {
    }

    public void a(Canvas canvas, RecyclerView recyclerView, lh lhVar) {
    }
}
