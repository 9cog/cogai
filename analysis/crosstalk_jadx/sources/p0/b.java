package p0;

import java.util.ArrayList;
import p0.e;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(f fVar, o0.d dVar, int i10) {
        int i11;
        int i12;
        c[] cVarArr;
        if (i10 == 0) {
            int i13 = fVar.G0;
            cVarArr = fVar.J0;
            i12 = i13;
            i11 = 0;
        } else {
            i11 = 2;
            i12 = fVar.H0;
            cVarArr = fVar.I0;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            c cVar = cVarArr[i14];
            cVar.a();
            b(fVar, dVar, i10, i11, cVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        if (r7 == 2) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
        if (r7 == 2) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
        r5 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void b(f fVar, o0.d dVar, int i10, int i11, c cVar) {
        boolean z9;
        boolean z10;
        boolean z11;
        ArrayList<e> arrayList;
        e eVar;
        d dVar2;
        d dVar3;
        d dVar4;
        int i12;
        e eVar2;
        int i13;
        d dVar5;
        o0.i iVar;
        d dVar6;
        o0.i iVar2;
        e eVar3;
        d dVar7;
        int c10;
        int i14;
        int c11;
        d dVar8;
        o0.i iVar3;
        o0.i iVar4;
        e eVar4;
        o0.i iVar5;
        int size;
        int i15;
        ArrayList<e> arrayList2;
        boolean z12;
        boolean z13;
        boolean z14;
        e eVar5;
        int i16;
        e eVar6 = cVar.f12392a;
        e eVar7 = cVar.f12394c;
        e eVar8 = cVar.f12393b;
        e eVar9 = cVar.f12395d;
        e eVar10 = cVar.f12396e;
        float f10 = cVar.f12402k;
        boolean z15 = fVar.M[i10] == e.b.WRAP_CONTENT;
        if (i10 == 0) {
            int i17 = eVar10.f12448m0;
            z9 = i17 == 0;
            z10 = i17 == 1;
        } else {
            int i18 = eVar10.f12450n0;
            z9 = i18 == 0;
            z10 = i18 == 1;
        }
        boolean z16 = z10;
        boolean z17 = false;
        boolean z18 = z9;
        e eVar11 = eVar6;
        while (true) {
            if (z17) {
                break;
            }
            d dVar9 = eVar11.J[i11];
            int i19 = z11 ? 1 : 4;
            int c12 = dVar9.c();
            e.b bVar = eVar11.M[i10];
            float f11 = f10;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 && eVar11.f12449n[i10] == 0) {
                z12 = z17;
                z13 = true;
            } else {
                z12 = z17;
                z13 = false;
            }
            d dVar10 = dVar9.f12417d;
            if (dVar10 != null && eVar11 != eVar6) {
                c12 += dVar10.c();
            }
            int i20 = c12;
            if (!z11 || eVar11 == eVar6 || eVar11 == eVar8) {
                z14 = z18;
            } else {
                z14 = z18;
                i19 = 5;
            }
            d dVar11 = dVar9.f12417d;
            e eVar12 = eVar10;
            if (dVar11 != null) {
                if (eVar11 == eVar8) {
                    eVar5 = eVar6;
                    dVar.h(dVar9.f12420g, dVar11.f12420g, i20, 6);
                } else {
                    eVar5 = eVar6;
                    dVar.h(dVar9.f12420g, dVar11.f12420g, i20, 8);
                }
                dVar.e(dVar9.f12420g, dVar9.f12417d.f12420g, i20, (!z13 || z11) ? i19 : 5);
            } else {
                eVar5 = eVar6;
            }
            if (z15) {
                if (eVar11.O() == 8 || eVar11.M[i10] != bVar2) {
                    i16 = 0;
                } else {
                    d[] dVarArr = eVar11.J;
                    i16 = 0;
                    dVar.h(dVarArr[i11 + 1].f12420g, dVarArr[i11].f12420g, 0, 5);
                }
                dVar.h(eVar11.J[i11].f12420g, fVar.J[i11].f12420g, i16, 8);
            }
            d dVar12 = eVar11.J[i11 + 1].f12417d;
            if (dVar12 != null) {
                e eVar13 = dVar12.f12415b;
                d dVar13 = eVar13.J[i11].f12417d;
                if (dVar13 != null && dVar13.f12415b == eVar11) {
                    r20 = eVar13;
                }
            }
            if (r20 != null) {
                eVar11 = r20;
                z17 = z12;
            } else {
                z17 = true;
            }
            z18 = z14;
            f10 = f11;
            eVar10 = eVar12;
            eVar6 = eVar5;
        }
        e eVar14 = eVar10;
        float f12 = f10;
        e eVar15 = eVar6;
        boolean z19 = z18;
        if (eVar9 != null) {
            int i21 = i11 + 1;
            if (eVar7.J[i21].f12417d != null) {
                d dVar14 = eVar9.J[i21];
                if ((eVar9.M[i10] == e.b.MATCH_CONSTRAINT && eVar9.f12449n[i10] == 0) && !z11) {
                    d dVar15 = dVar14.f12417d;
                    if (dVar15.f12415b == fVar) {
                        dVar.e(dVar14.f12420g, dVar15.f12420g, -dVar14.c(), 5);
                        dVar.j(dVar14.f12420g, eVar7.J[i21].f12417d.f12420g, -dVar14.c(), 6);
                        if (z15) {
                            int i22 = i11 + 1;
                            o0.i iVar6 = fVar.J[i22].f12420g;
                            d dVar16 = eVar7.J[i22];
                            dVar.h(iVar6, dVar16.f12420g, dVar16.c(), 8);
                        }
                        arrayList = cVar.f12399h;
                        if (arrayList != null && (size = arrayList.size()) > 1) {
                            float f13 = (cVar.f12409r || cVar.f12411t) ? f12 : cVar.f12401j;
                            float f14 = 0.0f;
                            e eVar16 = null;
                            i15 = 0;
                            float f15 = 0.0f;
                            while (i15 < size) {
                                e eVar17 = arrayList.get(i15);
                                float f16 = eVar17.f12456q0[i10];
                                if (f16 < f14) {
                                    if (cVar.f12411t) {
                                        d[] dVarArr2 = eVar17.J;
                                        dVar.e(dVarArr2[i11 + 1].f12420g, dVarArr2[i11].f12420g, 0, 4);
                                        arrayList2 = arrayList;
                                        i15++;
                                        arrayList = arrayList2;
                                        f14 = 0.0f;
                                    } else {
                                        f16 = 1.0f;
                                    }
                                }
                                if (f16 == f14) {
                                    d[] dVarArr3 = eVar17.J;
                                    dVar.e(dVarArr3[i11 + 1].f12420g, dVarArr3[i11].f12420g, 0, 8);
                                    arrayList2 = arrayList;
                                    i15++;
                                    arrayList = arrayList2;
                                    f14 = 0.0f;
                                } else {
                                    if (eVar16 != null) {
                                        d[] dVarArr4 = eVar16.J;
                                        o0.i iVar7 = dVarArr4[i11].f12420g;
                                        int i23 = i11 + 1;
                                        o0.i iVar8 = dVarArr4[i23].f12420g;
                                        d[] dVarArr5 = eVar17.J;
                                        o0.i iVar9 = dVarArr5[i11].f12420g;
                                        o0.i iVar10 = dVarArr5[i23].f12420g;
                                        arrayList2 = arrayList;
                                        o0.b r9 = dVar.r();
                                        r9.l(f15, f13, f16, iVar7, iVar8, iVar9, iVar10);
                                        dVar.d(r9);
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    eVar16 = eVar17;
                                    f15 = f16;
                                    i15++;
                                    arrayList = arrayList2;
                                    f14 = 0.0f;
                                }
                            }
                        }
                        if (eVar8 == null && (eVar8 == eVar9 || z11)) {
                            d dVar17 = eVar15.J[i11];
                            int i24 = i11 + 1;
                            d dVar18 = eVar7.J[i24];
                            d dVar19 = dVar17.f12417d;
                            o0.i iVar11 = dVar19 != null ? dVar19.f12420g : null;
                            d dVar20 = dVar18.f12417d;
                            o0.i iVar12 = dVar20 != null ? dVar20.f12420g : null;
                            d dVar21 = eVar8.J[i11];
                            d dVar22 = eVar9.J[i24];
                            if (iVar11 != null && iVar12 != null) {
                                dVar.c(dVar21.f12420g, iVar11, dVar21.c(), i10 == 0 ? eVar14.f12426b0 : eVar14.f12428c0, iVar12, dVar22.f12420g, dVar22.c(), 7);
                            }
                        } else if (z19 || eVar8 == null) {
                            int i25 = 8;
                            if (z16 && eVar8 != null) {
                                int i26 = cVar.f12401j;
                                boolean z20 = i26 <= 0 && cVar.f12400i == i26;
                                eVar = eVar8;
                                e eVar18 = eVar;
                                while (eVar != null) {
                                    e eVar19 = eVar.f12460s0[i10];
                                    while (eVar19 != null && eVar19.O() == i25) {
                                        eVar19 = eVar19.f12460s0[i10];
                                    }
                                    if (eVar == eVar8 || eVar == eVar9 || eVar19 == null) {
                                        eVar2 = eVar18;
                                        i13 = 8;
                                    } else {
                                        e eVar20 = eVar19 == eVar9 ? null : eVar19;
                                        d dVar23 = eVar.J[i11];
                                        o0.i iVar13 = dVar23.f12420g;
                                        d dVar24 = dVar23.f12417d;
                                        if (dVar24 != null) {
                                            o0.i iVar14 = dVar24.f12420g;
                                        }
                                        int i27 = i11 + 1;
                                        o0.i iVar15 = eVar18.J[i27].f12420g;
                                        int c13 = dVar23.c();
                                        int c14 = eVar.J[i27].c();
                                        if (eVar20 != null) {
                                            dVar5 = eVar20.J[i11];
                                            iVar = dVar5.f12420g;
                                            dVar6 = dVar5.f12417d;
                                            if (dVar6 == null) {
                                                iVar2 = null;
                                                if (dVar5 != null) {
                                                    c14 += dVar5.c();
                                                }
                                                int i28 = c14;
                                                int c15 = eVar18.J[i27].c() + c13;
                                                int i29 = !z20 ? 8 : 4;
                                                if (iVar13 != null || iVar15 == null || iVar == null || iVar2 == null) {
                                                    eVar3 = eVar20;
                                                    eVar2 = eVar18;
                                                    i13 = 8;
                                                } else {
                                                    eVar3 = eVar20;
                                                    eVar2 = eVar18;
                                                    i13 = 8;
                                                    dVar.c(iVar13, iVar15, c15, 0.5f, iVar, iVar2, i28, i29);
                                                }
                                                eVar19 = eVar3;
                                            }
                                        } else {
                                            dVar5 = eVar9.J[i11];
                                            iVar = dVar5 != null ? dVar5.f12420g : null;
                                            dVar6 = eVar.J[i27];
                                        }
                                        iVar2 = dVar6.f12420g;
                                        if (dVar5 != null) {
                                        }
                                        int i282 = c14;
                                        int c152 = eVar18.J[i27].c() + c13;
                                        if (!z20) {
                                        }
                                        if (iVar13 != null) {
                                        }
                                        eVar3 = eVar20;
                                        eVar2 = eVar18;
                                        i13 = 8;
                                        eVar19 = eVar3;
                                    }
                                    if (eVar.O() == i13) {
                                        eVar = eVar2;
                                    }
                                    eVar18 = eVar;
                                    i25 = 8;
                                    eVar = eVar19;
                                }
                                d dVar25 = eVar8.J[i11];
                                dVar2 = eVar15.J[i11].f12417d;
                                int i30 = i11 + 1;
                                dVar3 = eVar9.J[i30];
                                dVar4 = eVar7.J[i30].f12417d;
                                if (dVar2 != null) {
                                    i12 = 5;
                                } else if (eVar8 != eVar9) {
                                    i12 = 5;
                                    dVar.e(dVar25.f12420g, dVar2.f12420g, dVar25.c(), 5);
                                } else {
                                    i12 = 5;
                                    if (dVar4 != null) {
                                        dVar.c(dVar25.f12420g, dVar2.f12420g, dVar25.c(), 0.5f, dVar3.f12420g, dVar4.f12420g, dVar3.c(), 5);
                                    }
                                }
                                if (dVar4 != null && eVar8 != eVar9) {
                                    dVar.e(dVar3.f12420g, dVar4.f12420g, -dVar3.c(), i12);
                                }
                            }
                        } else {
                            int i31 = cVar.f12401j;
                            boolean z21 = i31 > 0 && cVar.f12400i == i31;
                            e eVar21 = eVar8;
                            e eVar22 = eVar21;
                            while (eVar21 != null) {
                                e eVar23 = eVar21.f12460s0[i10];
                                while (eVar23 != null && eVar23.O() == 8) {
                                    eVar23 = eVar23.f12460s0[i10];
                                }
                                if (eVar23 != null || eVar21 == eVar9) {
                                    d dVar26 = eVar21.J[i11];
                                    o0.i iVar16 = dVar26.f12420g;
                                    d dVar27 = dVar26.f12417d;
                                    o0.i iVar17 = dVar27 != null ? dVar27.f12420g : null;
                                    if (eVar22 != eVar21) {
                                        dVar7 = eVar22.J[i11 + 1];
                                    } else {
                                        if (eVar21 == eVar8 && eVar22 == eVar21) {
                                            dVar7 = eVar15.J[i11].f12417d;
                                            if (dVar7 == null) {
                                                iVar17 = null;
                                            }
                                        }
                                        c10 = dVar26.c();
                                        i14 = i11 + 1;
                                        c11 = eVar21.J[i14].c();
                                        if (eVar23 == null) {
                                            dVar8 = eVar23.J[i11];
                                            o0.i iVar18 = dVar8.f12420g;
                                            iVar4 = eVar21.J[i14].f12420g;
                                            iVar3 = iVar18;
                                        } else {
                                            dVar8 = eVar7.J[i14].f12417d;
                                            iVar3 = dVar8 != null ? dVar8.f12420g : null;
                                            iVar4 = eVar21.J[i14].f12420g;
                                        }
                                        if (dVar8 != null) {
                                            c11 += dVar8.c();
                                        }
                                        if (eVar22 != null) {
                                            c10 += eVar22.J[i14].c();
                                        }
                                        if (iVar16 != null && iVar17 != null && iVar3 != null && iVar4 != null) {
                                            if (eVar21 == eVar8) {
                                                c10 = eVar8.J[i11].c();
                                            }
                                            int i32 = c10;
                                            eVar4 = eVar23;
                                            dVar.c(iVar16, iVar17, i32, 0.5f, iVar3, iVar4, eVar21 != eVar9 ? eVar9.J[i14].c() : c11, !z21 ? 8 : 5);
                                            if (eVar21.O() != 8) {
                                                eVar22 = eVar21;
                                            }
                                            eVar21 = eVar4;
                                        }
                                    }
                                    iVar17 = dVar7.f12420g;
                                    c10 = dVar26.c();
                                    i14 = i11 + 1;
                                    c11 = eVar21.J[i14].c();
                                    if (eVar23 == null) {
                                    }
                                    if (dVar8 != null) {
                                    }
                                    if (eVar22 != null) {
                                    }
                                    if (iVar16 != null) {
                                        if (eVar21 == eVar8) {
                                        }
                                        int i322 = c10;
                                        if (eVar21 != eVar9) {
                                        }
                                        eVar4 = eVar23;
                                        dVar.c(iVar16, iVar17, i322, 0.5f, iVar3, iVar4, eVar21 != eVar9 ? eVar9.J[i14].c() : c11, !z21 ? 8 : 5);
                                        if (eVar21.O() != 8) {
                                        }
                                        eVar21 = eVar4;
                                    }
                                }
                                eVar4 = eVar23;
                                if (eVar21.O() != 8) {
                                }
                                eVar21 = eVar4;
                            }
                        }
                        if ((z19 && !z16) || eVar8 == null || eVar8 == eVar9) {
                            return;
                        }
                        d[] dVarArr6 = eVar8.J;
                        d dVar28 = dVarArr6[i11];
                        int i33 = i11 + 1;
                        d dVar29 = eVar9.J[i33];
                        d dVar30 = dVar28.f12417d;
                        iVar5 = dVar30 != null ? dVar30.f12420g : null;
                        d dVar31 = dVar29.f12417d;
                        o0.i iVar19 = dVar31 != null ? dVar31.f12420g : null;
                        if (eVar7 != eVar9) {
                            d dVar32 = eVar7.J[i33].f12417d;
                            iVar19 = dVar32 != null ? dVar32.f12420g : null;
                        }
                        if (eVar8 == eVar9) {
                            dVar29 = dVarArr6[i33];
                        }
                        if (iVar5 == null || iVar19 == null) {
                            return;
                        }
                        dVar.c(dVar28.f12420g, iVar5, dVar28.c(), 0.5f, iVar19, dVar29.f12420g, eVar9.J[i33].c(), 5);
                        return;
                    }
                }
                if (z11) {
                    d dVar33 = dVar14.f12417d;
                    if (dVar33.f12415b == fVar) {
                        dVar.e(dVar14.f12420g, dVar33.f12420g, -dVar14.c(), 4);
                    }
                }
                dVar.j(dVar14.f12420g, eVar7.J[i21].f12417d.f12420g, -dVar14.c(), 6);
                if (z15) {
                }
                arrayList = cVar.f12399h;
                if (arrayList != null) {
                    if (cVar.f12409r) {
                    }
                    float f142 = 0.0f;
                    e eVar162 = null;
                    i15 = 0;
                    float f152 = 0.0f;
                    while (i15 < size) {
                    }
                }
                if (eVar8 == null) {
                }
                if (z19) {
                }
                int i252 = 8;
                if (z16) {
                    int i262 = cVar.f12401j;
                    if (i262 <= 0) {
                    }
                    eVar = eVar8;
                    e eVar182 = eVar;
                    while (eVar != null) {
                    }
                    d dVar252 = eVar8.J[i11];
                    dVar2 = eVar15.J[i11].f12417d;
                    int i302 = i11 + 1;
                    dVar3 = eVar9.J[i302];
                    dVar4 = eVar7.J[i302].f12417d;
                    if (dVar2 != null) {
                    }
                    if (dVar4 != null) {
                        dVar.e(dVar3.f12420g, dVar4.f12420g, -dVar3.c(), i12);
                    }
                }
                if (z19) {
                }
                d[] dVarArr62 = eVar8.J;
                d dVar282 = dVarArr62[i11];
                int i332 = i11 + 1;
                d dVar292 = eVar9.J[i332];
                d dVar302 = dVar282.f12417d;
                if (dVar302 != null) {
                }
                d dVar312 = dVar292.f12417d;
                if (dVar312 != null) {
                }
                if (eVar7 != eVar9) {
                }
                if (eVar8 == eVar9) {
                }
                if (iVar5 == null) {
                    return;
                }
                return;
            }
        }
        if (z15) {
        }
        arrayList = cVar.f12399h;
        if (arrayList != null) {
        }
        if (eVar8 == null) {
        }
        if (z19) {
        }
        int i2522 = 8;
        if (z16) {
        }
        if (z19) {
        }
        d[] dVarArr622 = eVar8.J;
        d dVar2822 = dVarArr622[i11];
        int i3322 = i11 + 1;
        d dVar2922 = eVar9.J[i3322];
        d dVar3022 = dVar2822.f12417d;
        if (dVar3022 != null) {
        }
        d dVar3122 = dVar2922.f12417d;
        if (dVar3122 != null) {
        }
        if (eVar7 != eVar9) {
        }
        if (eVar8 == eVar9) {
        }
        if (iVar5 == null) {
        }
    }
}
