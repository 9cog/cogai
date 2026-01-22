package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fqv  reason: default package */
/* loaded from: classes.dex */
final class fqv {
    public final Object a = new Object();
    public final Map b = new LinkedHashMap(6);
    public foz c = null;
    public foc d = null;
    private final String e;
    private final long f;
    private final String g;
    private final ftc h;
    private final fqf i;

    public fqv(ftc ftcVar, fqf fqfVar, String str, long j, String str2) {
        this.h = ftcVar;
        this.i = fqfVar;
        this.e = str;
        this.f = j;
        this.g = str2;
    }

    public final foc a() {
        foc focVar;
        foc focVar2;
        synchronized (this.a) {
            focVar = null;
            if (!this.b.isEmpty() && (focVar2 = this.d) != null) {
                focVar = fqx.a(focVar2, this.c, this.b.values());
            }
            this.b.clear();
        }
        return focVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        c(a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x0222, code lost:
        if (r4 != 7) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x02f4, code lost:
        if (r4 == 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0323, code lost:
        if (r4 == 0) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:235:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(foc focVar) {
        fok fokVar;
        mns createBuilder;
        fmu c;
        mns mnsVar;
        int ad;
        fod fodVar;
        int i;
        fok fokVar2;
        fok fokVar3;
        int ac;
        int i2;
        fnw fnwVar;
        fnw fnwVar2;
        String str;
        fmz fmzVar;
        fok fokVar4;
        String e;
        fnw fnwVar3;
        fol folVar;
        fod fodVar2;
        fok fokVar5;
        fnw fnwVar4;
        fok fokVar6;
        fnw fnwVar5;
        fol folVar2;
        fnw fnwVar6;
        fmu c2;
        if (focVar != null) {
            mns createBuilder2 = fmz.a.createBuilder();
            ftc ftcVar = this.h;
            int i3 = focVar.c;
            int ad2 = dor.ad(i3);
            if (ad2 != 0) {
                int i4 = ad2 - 1;
                if (i4 != 1) {
                    if (i4 != 2) {
                        mnsVar = fnc.a.createBuilder();
                        int i5 = focVar.c;
                        ad = dor.ad(i5);
                        int i6 = ad - 1;
                        if (ad == 0) {
                            int i7 = 3;
                            if (i6 != 0) {
                                if (i6 != 1) {
                                    if (i6 != 2) {
                                        if (i6 != 3 && i6 == 4) {
                                            if (i5 == 10) {
                                                folVar2 = (fol) focVar.d;
                                            } else {
                                                folVar2 = fol.a;
                                            }
                                            int F = dor.F(folVar2.c);
                                            if (F == 0) {
                                                F = 1;
                                            }
                                            switch (F - 1) {
                                                case 1:
                                                    i = 32;
                                                    break;
                                                case 2:
                                                    i = 33;
                                                    break;
                                                case 3:
                                                    i = 34;
                                                    break;
                                                case 4:
                                                    i = 35;
                                                    break;
                                                case Barcode.PRODUCT /* 5 */:
                                                    i = 36;
                                                    break;
                                                case Barcode.SMS /* 6 */:
                                                    i = 37;
                                                    break;
                                            }
                                        }
                                        i = 1;
                                    } else {
                                        if (i5 == 8) {
                                            fnwVar5 = (fnw) focVar.d;
                                        } else {
                                            fnwVar5 = fnw.a;
                                        }
                                        int E = a.E(fnwVar5.g);
                                        if (E == 0) {
                                            E = 1;
                                        }
                                        int i8 = E - 1;
                                        if (i8 != 1) {
                                            if (i8 != 2) {
                                                if (i8 != 3) {
                                                    if (i8 == 4) {
                                                        i = 55;
                                                    }
                                                    i = 1;
                                                } else {
                                                    i = 54;
                                                }
                                            } else {
                                                i = 53;
                                            }
                                        } else {
                                            i = 52;
                                        }
                                    }
                                } else {
                                    if (i5 == 7) {
                                        fokVar6 = (fok) focVar.d;
                                    } else {
                                        fokVar6 = fok.a;
                                    }
                                    int D = dor.D(fokVar6.f);
                                    if (D == 0) {
                                        D = 1;
                                    }
                                    int i9 = D - 1;
                                    if (i9 != 1) {
                                        if (i9 != 2) {
                                            if (i9 != 3) {
                                                if (i9 != 4) {
                                                    if (i9 == 5) {
                                                        i = 26;
                                                    }
                                                }
                                                i = 27;
                                            } else {
                                                i = 24;
                                            }
                                        } else {
                                            i = 23;
                                        }
                                    } else {
                                        i = 22;
                                    }
                                }
                            } else {
                                if (i5 == 6) {
                                    fodVar = (fod) focVar.d;
                                } else {
                                    fodVar = fod.a;
                                }
                                int E2 = dor.E(fodVar.c);
                                if (E2 == 0) {
                                    E2 = 1;
                                }
                                switch (E2 - 1) {
                                    case 1:
                                        i = 12;
                                        break;
                                    case 2:
                                        i = 13;
                                        break;
                                    case 3:
                                        i = 14;
                                        break;
                                    case 4:
                                        i = 15;
                                        break;
                                    case Barcode.PRODUCT /* 5 */:
                                        i = 16;
                                        break;
                                    case Barcode.SMS /* 6 */:
                                        i = 17;
                                        break;
                                    case Barcode.TEXT /* 7 */:
                                        i = 72;
                                        break;
                                    case 8:
                                        i = 73;
                                        break;
                                    case Barcode.WIFI /* 9 */:
                                        i = 74;
                                        break;
                                    case Barcode.GEO /* 10 */:
                                        i = 75;
                                        break;
                                    case Barcode.CALENDAR_EVENT /* 11 */:
                                        i = 76;
                                        break;
                                    default:
                                        i = 1;
                                        break;
                                }
                            }
                            if (!mnsVar.b.isMutable()) {
                                mnsVar.o();
                            }
                            fnc fncVar = (fnc) mnsVar.b;
                            fncVar.f = i - 1;
                            fncVar.b |= 8;
                            if (!ftc.f(focVar)) {
                                int i10 = focVar.c;
                                int ad3 = dor.ad(i10);
                                int i11 = ad3 - 1;
                                if (ad3 != 0) {
                                    if (i11 != 0) {
                                        if (i11 != 1) {
                                            if (i11 == 2) {
                                                if (i10 == 8) {
                                                    fnwVar4 = (fnw) focVar.d;
                                                } else {
                                                    fnwVar4 = fnw.a;
                                                }
                                                i7 = fnwVar4.h;
                                            }
                                            i7 = 0;
                                        } else {
                                            if (i10 == 7) {
                                                fokVar5 = (fok) focVar.d;
                                            } else {
                                                fokVar5 = fok.a;
                                            }
                                            i7 = fokVar5.g;
                                        }
                                    } else {
                                        if (i10 == 6) {
                                            fodVar2 = (fod) focVar.d;
                                        } else {
                                            fodVar2 = fod.a;
                                        }
                                        i7 = fodVar2.d;
                                    }
                                    if (!mnsVar.b.isMutable()) {
                                        mnsVar.o();
                                    }
                                    fnc fncVar2 = (fnc) mnsVar.b;
                                    fncVar2.b = 16 | fncVar2.b;
                                    fncVar2.g = i7;
                                    fnc fncVar3 = (fnc) mnsVar.m();
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    fmz fmzVar2 = (fmz) createBuilder2.b;
                                    fncVar3.getClass();
                                    fmzVar2.d = fncVar3;
                                    fmzVar2.c = 8;
                                    if (ftc.f(focVar)) {
                                        int i12 = focVar.c;
                                        int ad4 = dor.ad(i12);
                                        int i13 = ad4 - 1;
                                        if (ad4 != 0) {
                                            if (i13 != 1) {
                                                if (i13 != 2) {
                                                    if (i13 != 4) {
                                                        e = "null_session_id";
                                                    } else {
                                                        if (i12 == 10) {
                                                            folVar = (fol) focVar.d;
                                                        } else {
                                                            folVar = fol.a;
                                                        }
                                                        e = ftc.e(folVar.g);
                                                    }
                                                } else {
                                                    if (i12 == 8) {
                                                        fnwVar3 = (fnw) focVar.d;
                                                    } else {
                                                        fnwVar3 = fnw.a;
                                                    }
                                                    e = ftc.e(fnwVar3.l);
                                                }
                                            } else {
                                                if (i12 == 7) {
                                                    fokVar4 = (fok) focVar.d;
                                                } else {
                                                    fokVar4 = fok.a;
                                                }
                                                e = ftc.e(fokVar4.j);
                                            }
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            mnz mnzVar = createBuilder2.b;
                                            fmz fmzVar3 = (fmz) mnzVar;
                                            e.getClass();
                                            fmzVar3.b |= 2;
                                            fmzVar3.e = e;
                                            if (!mnzVar.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            fmz fmzVar4 = (fmz) createBuilder2.b;
                                            fmzVar4.b |= 4;
                                            fmzVar4.f = 1100L;
                                        } else {
                                            throw null;
                                        }
                                    } else {
                                        String str2 = this.g;
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        mnz mnzVar2 = createBuilder2.b;
                                        fmz fmzVar5 = (fmz) mnzVar2;
                                        str2.getClass();
                                        fmzVar5.b |= 2;
                                        fmzVar5.e = str2;
                                        long j = this.f;
                                        if (!mnzVar2.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fmz fmzVar6 = (fmz) createBuilder2.b;
                                        fmzVar6.b |= 4;
                                        fmzVar6.f = j;
                                    }
                                    str = this.e;
                                    if (str == null && this.i.c(str)) {
                                        String str3 = this.e;
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fmz fmzVar7 = (fmz) createBuilder2.b;
                                        str3.getClass();
                                        fmzVar7.b |= 8;
                                        fmzVar7.g = str3;
                                    } else {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        fmz fmzVar8 = (fmz) createBuilder2.b;
                                        fmzVar8.b |= 8;
                                        fmzVar8.g = "UNKNOWN_PACKAGE_NAME";
                                    }
                                    fmzVar = (fmz) createBuilder2.m();
                                    if (!fmzVar.e.isEmpty()) {
                                        int i14 = fmzVar.c;
                                        return;
                                    }
                                    return;
                                }
                                throw null;
                            }
                            int i15 = focVar.c;
                            int ad5 = dor.ad(i15);
                            int i16 = ad5 - 1;
                            if (ad5 != 0) {
                                if (i16 != 1) {
                                    if (i16 == 2) {
                                        if (i15 == 8) {
                                            fnwVar = (fnw) focVar.d;
                                        } else {
                                            fnwVar = fnw.a;
                                        }
                                        if ((fnwVar.b & 4096) != 0) {
                                            if (focVar.c == 8) {
                                                fnwVar2 = (fnw) focVar.d;
                                            } else {
                                                fnwVar2 = fnw.a;
                                            }
                                            ac = dor.ac(fnwVar2.q);
                                        }
                                    }
                                    ac = 1;
                                    i2 = ac - 1;
                                    if (i2 == 1) {
                                        if (i2 != 2) {
                                            if (i2 != 3) {
                                                if (i2 == 4) {
                                                    i7 = 4;
                                                }
                                                i7 = 0;
                                            } else {
                                                i7 = 2;
                                            }
                                        }
                                    } else {
                                        i7 = 1;
                                    }
                                    if (!mnsVar.b.isMutable()) {
                                    }
                                    fnc fncVar22 = (fnc) mnsVar.b;
                                    fncVar22.b = 16 | fncVar22.b;
                                    fncVar22.g = i7;
                                    fnc fncVar32 = (fnc) mnsVar.m();
                                    if (!createBuilder2.b.isMutable()) {
                                    }
                                    fmz fmzVar22 = (fmz) createBuilder2.b;
                                    fncVar32.getClass();
                                    fmzVar22.d = fncVar32;
                                    fmzVar22.c = 8;
                                    if (ftc.f(focVar)) {
                                    }
                                    str = this.e;
                                    if (str == null) {
                                    }
                                    if (!createBuilder2.b.isMutable()) {
                                    }
                                    fmz fmzVar82 = (fmz) createBuilder2.b;
                                    fmzVar82.b |= 8;
                                    fmzVar82.g = "UNKNOWN_PACKAGE_NAME";
                                    fmzVar = (fmz) createBuilder2.m();
                                    if (!fmzVar.e.isEmpty()) {
                                    }
                                } else {
                                    if (i15 == 7) {
                                        fokVar2 = (fok) focVar.d;
                                    } else {
                                        fokVar2 = fok.a;
                                    }
                                    foz fozVar = fokVar2.d;
                                    if (fozVar == null) {
                                        fozVar = foz.a;
                                    }
                                    if ((fozVar.b & 16384) != 0) {
                                        if (focVar.c == 7) {
                                            fokVar3 = (fok) focVar.d;
                                        } else {
                                            fokVar3 = fok.a;
                                        }
                                        foz fozVar2 = fokVar3.d;
                                        if (fozVar2 == null) {
                                            fozVar2 = foz.a;
                                        }
                                        ac = dor.ac(fozVar2.s);
                                    }
                                    ac = 1;
                                    i2 = ac - 1;
                                    if (i2 == 1) {
                                    }
                                    if (!mnsVar.b.isMutable()) {
                                    }
                                    fnc fncVar222 = (fnc) mnsVar.b;
                                    fncVar222.b = 16 | fncVar222.b;
                                    fncVar222.g = i7;
                                    fnc fncVar322 = (fnc) mnsVar.m();
                                    if (!createBuilder2.b.isMutable()) {
                                    }
                                    fmz fmzVar222 = (fmz) createBuilder2.b;
                                    fncVar322.getClass();
                                    fmzVar222.d = fncVar322;
                                    fmzVar222.c = 8;
                                    if (ftc.f(focVar)) {
                                    }
                                    str = this.e;
                                    if (str == null) {
                                    }
                                    if (!createBuilder2.b.isMutable()) {
                                    }
                                    fmz fmzVar822 = (fmz) createBuilder2.b;
                                    fmzVar822.b |= 8;
                                    fmzVar822.g = "UNKNOWN_PACKAGE_NAME";
                                    fmzVar = (fmz) createBuilder2.m();
                                    if (!fmzVar.e.isEmpty()) {
                                    }
                                }
                            } else {
                                throw null;
                            }
                        } else {
                            throw null;
                        }
                    } else {
                        if (i3 == 8) {
                            fnwVar6 = (fnw) focVar.d;
                        } else {
                            fnwVar6 = fnw.a;
                        }
                        createBuilder = fnc.a.createBuilder();
                        int i17 = fnwVar6.b;
                        if ((i17 & 2) != 0) {
                            if ((i17 & 1) != 0) {
                                foz fozVar3 = fnwVar6.d;
                                if (fozVar3 == null) {
                                    fozVar3 = foz.a;
                                }
                                int B = dor.B(fnwVar6.c);
                                if (B == 0) {
                                    B = 1;
                                }
                                c2 = ftcVar.i(fozVar3, B);
                            } else {
                                foz fozVar4 = fnwVar6.d;
                                if (fozVar4 == null) {
                                    fozVar4 = foz.a;
                                }
                                c2 = ftcVar.c(fozVar4);
                            }
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            fnc fncVar4 = (fnc) createBuilder.b;
                            c2.getClass();
                            fncVar4.c = c2;
                            fncVar4.b |= 1;
                        }
                        if ((fnwVar6.b & 32) != 0) {
                            foj fojVar = fnwVar6.i;
                            if (fojVar == null) {
                                fojVar = foj.a;
                            }
                            fnf g = ftc.g(fojVar);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            fnc fncVar5 = (fnc) createBuilder.b;
                            g.getClass();
                            fncVar5.h = g;
                            fncVar5.b |= 64;
                        }
                        for (fou fouVar : fnwVar6.e) {
                            fml b = ftcVar.b(fouVar);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            fnc fncVar6 = (fnc) createBuilder.b;
                            b.getClass();
                            moo mooVar = fncVar6.d;
                            if (!mooVar.c()) {
                                fncVar6.d = mnz.mutableCopy(mooVar);
                            }
                            fncVar6.d.add(b);
                        }
                        if ((fnwVar6.b & 4) != 0) {
                            fou fouVar2 = fnwVar6.f;
                            if (fouVar2 == null) {
                                fouVar2 = fou.a;
                            }
                            fml b2 = ftcVar.b(fouVar2);
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            fnc fncVar7 = (fnc) createBuilder.b;
                            b2.getClass();
                            fncVar7.e = b2;
                            fncVar7.b |= 4;
                        }
                    }
                } else {
                    if (i3 == 7) {
                        fokVar = (fok) focVar.d;
                    } else {
                        fokVar = fok.a;
                    }
                    createBuilder = fnc.a.createBuilder();
                    int i18 = fokVar.b;
                    if ((i18 & 2) != 0) {
                        if ((i18 & 1) != 0) {
                            foz fozVar5 = fokVar.d;
                            if (fozVar5 == null) {
                                fozVar5 = foz.a;
                            }
                            int B2 = dor.B(fokVar.c);
                            if (B2 == 0) {
                                B2 = 1;
                            }
                            c = ftcVar.i(fozVar5, B2);
                        } else {
                            foz fozVar6 = fokVar.d;
                            if (fozVar6 == null) {
                                fozVar6 = foz.a;
                            }
                            c = ftcVar.c(fozVar6);
                        }
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        fnc fncVar8 = (fnc) createBuilder.b;
                        c.getClass();
                        fncVar8.c = c;
                        fncVar8.b |= 1;
                    }
                    if ((fokVar.b & 4) != 0) {
                        foj fojVar2 = fokVar.e;
                        if (fojVar2 == null) {
                            fojVar2 = foj.a;
                        }
                        fnf g2 = ftc.g(fojVar2);
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        fnc fncVar9 = (fnc) createBuilder.b;
                        g2.getClass();
                        fncVar9.h = g2;
                        fncVar9.b |= 64;
                    }
                }
                mnsVar = createBuilder;
                int i52 = focVar.c;
                ad = dor.ad(i52);
                int i62 = ad - 1;
                if (ad == 0) {
                }
            } else {
                throw null;
            }
        }
    }
}
