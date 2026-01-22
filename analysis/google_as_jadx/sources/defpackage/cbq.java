package defpackage;

import j$.util.Collection;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cbq  reason: default package */
/* loaded from: classes.dex */
public final class cbq implements caj {
    private static final lph a = flb.a;
    private final egr b;
    private final fqf c;

    public cbq(fqf fqfVar, egr egrVar) {
        ogo.e(fqfVar, "packageAllowlist");
        ogo.e(egrVar, "intelligenceLogger");
        this.c = fqfVar;
        this.b = egrVar;
    }

    private final String c(String str) {
        if (str.length() != 0 && !this.c.c(str)) {
            return "NON-LOGGABLE";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0530 A[SYNTHETIC] */
    @Override // defpackage.caj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(cax caxVar) {
        msh mshVar;
        String str;
        boolean z;
        mrt mrtVar;
        mrv mrvVar;
        gbe gbeVar;
        mnz mnzVar;
        mnz mnzVar2;
        int intValue;
        cax caxVar2 = caxVar;
        ogo.e(caxVar2, "scoredRequest");
        cav cavVar = caxVar2.a;
        cah cahVar = cavVar.d;
        lhz c = cahVar.c();
        int size = ((cag) cahVar).b.c().size();
        mns createBuilder = bgo.a.createBuilder();
        ogo.e(createBuilder, "builder");
        cav cavVar2 = caxVar2.a;
        int i = cavVar2.b;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgo bgoVar = (bgo) createBuilder.b;
        bgoVar.b |= 1;
        bgoVar.c = i;
        ogo.b(cavVar2);
        long r = wr.r(cavVar2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgo bgoVar2 = (bgo) createBuilder.b;
        bgoVar2.b |= 2;
        bgoVar2.d = r;
        String c2 = c(cavVar2.c.a);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgo bgoVar3 = (bgo) createBuilder.b;
        bgoVar3.b |= 4;
        bgoVar3.e = c2;
        String str2 = "<this>";
        ogo.e(cavVar2, "<this>");
        if (!((cag) cavVar2.d).b.d()) {
            mshVar = msh.VALIDATED;
        } else {
            cau cauVar = cavVar2.e;
            if (cauVar != null) {
                int ordinal = cauVar.ordinal();
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        mshVar = msh.REJECTED_BY_USER;
                    }
                } else {
                    mshVar = msh.ACCEPTED_BY_USER;
                }
            }
            mshVar = msh.DISPLAYED_TO_USER;
        }
        ogo.e(mshVar, "value");
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgo bgoVar4 = (bgo) createBuilder.b;
        bgoVar4.g = mshVar.h;
        bgoVar4.b |= 16;
        lhz lhzVar = caxVar2.b;
        lge lgeVar = cbn.a;
        long longValue = ((Long) Collection.EL.stream(lhzVar).map(new cbl(0)).reduce(0L, new cbm(0))).longValue();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        bgo bgoVar5 = (bgo) mnzVar3;
        bgoVar5.b |= 32;
        bgoVar5.h = longValue;
        long j = cavVar2.g;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        bgo bgoVar6 = (bgo) mnzVar4;
        bgoVar6.b |= 64;
        bgoVar6.i = j;
        long j2 = size;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        bgo bgoVar7 = (bgo) createBuilder.b;
        bgoVar7.b |= 512;
        bgoVar7.l = j2;
        msf msfVar = (msf) cavVar2.i.a.get(gax.AICORE_SMART_REPLY);
        if (msfVar != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgo bgoVar8 = (bgo) createBuilder.b;
            bgoVar8.j = msfVar.p;
            bgoVar8.b |= 128;
        }
        msf msfVar2 = (msf) cavVar2.i.a.get(gax.SMART_REPLY);
        if (msfVar2 != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgo bgoVar9 = (bgo) createBuilder.b;
            bgoVar9.k = msfVar2.p;
            bgoVar9.b |= 256;
        }
        msf msfVar3 = (msf) cavVar2.i.a.get(gax.SCREENSHOT_MEMORY);
        if (msfVar3 != null) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgo bgoVar10 = (bgo) createBuilder.b;
            bgoVar10.s = msfVar3.p;
            bgoVar10.b |= 65536;
        }
        Integer num = (Integer) cavVar2.i.b.get(gax.AICORE_SMART_REPLY);
        Integer num2 = null;
        if (num != null && (intValue = num.intValue()) > 0) {
            num2 = Integer.valueOf(intValue);
        }
        if (num2 != null) {
            long intValue2 = num2.intValue();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgo bgoVar11 = (bgo) createBuilder.b;
            bgoVar11.b |= 1024;
            bgoVar11.m = intValue2;
        }
        can canVar = cavVar2.j;
        if (canVar == null) {
            str = "value";
        } else {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar5 = createBuilder.b;
            bgo bgoVar12 = (bgo) mnzVar5;
            bgoVar12.b |= 2048;
            bgoVar12.n = canVar.b;
            if (!mnzVar5.isMutable()) {
                createBuilder.o();
            }
            int i2 = canVar.c;
            mnz mnzVar6 = createBuilder.b;
            bgo bgoVar13 = (bgo) mnzVar6;
            bgoVar13.b |= 4096;
            str = "value";
            bgoVar13.o = i2;
            int i3 = canVar.d;
            if (!mnzVar6.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar7 = createBuilder.b;
            bgo bgoVar14 = (bgo) mnzVar7;
            bgoVar14.b |= 8192;
            bgoVar14.p = i3;
            int i4 = canVar.e;
            if (!mnzVar7.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar8 = createBuilder.b;
            bgo bgoVar15 = (bgo) mnzVar8;
            bgoVar15.b |= 16384;
            bgoVar15.q = i4;
            int i5 = canVar.f;
            if (!mnzVar8.isMutable()) {
                createBuilder.o();
            }
            long j3 = i5;
            bgo bgoVar16 = (bgo) createBuilder.b;
            bgoVar16.b |= 32768;
            bgoVar16.r = j3;
        }
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        bgo bgoVar17 = (bgo) m;
        this.b.n(bgoVar17);
        a.m().v("WestworldDataLogger logged request: %s", bgoVar17);
        lnq it = c.iterator();
        ogo.d(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            ogo.d(next, "next(...)");
            boa boaVar = (boa) next;
            ogo.b(cavVar);
            cal calVar = (cal) caxVar2.c.get(boaVar);
            if (calVar != null) {
                z = calVar.b;
            } else {
                z = false;
            }
            Optional g = ((cag) cavVar.d).a.g(boaVar);
            ogo.d(g, "candidateEvaluation(...)");
            boh bohVar = (boh) ogy.d(g, boh.b);
            Optional g2 = ((cag) cavVar.d).b.g(boaVar);
            ogo.d(g2, "candidateEvaluation(...)");
            boh bohVar2 = (boh) ogy.d(g2, boh.b);
            boolean z2 = bohVar2.c;
            mns createBuilder2 = bgn.a.createBuilder();
            ogo.e(createBuilder2, "builder");
            String str3 = str2;
            long r2 = wr.r(cavVar);
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            bgn bgnVar = (bgn) createBuilder2.b;
            bgnVar.b |= 1;
            bgnVar.c = r2;
            String c3 = c(boaVar.c.a);
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            bgn bgnVar2 = (bgn) createBuilder2.b;
            bgnVar2.b |= 2;
            bgnVar2.d = c3;
            msi k = wq.k(boaVar.b.b);
            String str4 = str;
            ogo.e(k, str4);
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            bgn bgnVar3 = (bgn) createBuilder2.b;
            bgnVar3.e = k.W;
            bgnVar3.b |= 4;
            gax gaxVar = boaVar.d;
            ogo.d(gaxVar, "candidateProviderType(...)");
            str2 = str3;
            ogo.e(gaxVar, str2);
            int ordinal2 = gaxVar.ordinal();
            if (ordinal2 != 1) {
                if (ordinal2 != 4) {
                    if (ordinal2 != 10) {
                        if (ordinal2 != 11) {
                            mrtVar = mrt.CANDIDATE_UNKNOWN;
                        } else {
                            mrtVar = mrt.SCREEMSHOT_MEMORY;
                        }
                    } else {
                        mrtVar = mrt.AICORE_SMART_REPLY;
                    }
                } else {
                    mrtVar = mrt.TC_SMART_REPLY;
                }
            } else {
                mrtVar = mrt.VISUAL_CORTEX;
            }
            ogo.e(mrtVar, str4);
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar9 = createBuilder2.b;
            bgn bgnVar4 = (bgn) mnzVar9;
            bgnVar4.f = mrtVar.k;
            bgnVar4.b |= 8;
            if (!mnzVar9.isMutable()) {
                createBuilder2.o();
            }
            bgn bgnVar5 = (bgn) createBuilder2.b;
            bgnVar5.b |= 16;
            bgnVar5.g = z;
            ogo.e(boaVar, "candidate");
            ogo.e(cavVar, "requestData");
            if (!z2) {
                mrvVar = mrv.OBSERVED;
            } else {
                cau cauVar2 = cavVar.e;
                if (cauVar2 == null) {
                    mrvVar = mrv.CANDIDATE_STATUS_UNKNOWN;
                } else {
                    int ordinal3 = cauVar2.ordinal();
                    if (ordinal3 != 0) {
                        if (ordinal3 != 1) {
                            if (ordinal3 == 2) {
                                mrvVar = mrv.REJECTED;
                            } else {
                                throw new obz();
                            }
                        } else if (ogo.i(boaVar, cavVar.h)) {
                            mrvVar = mrv.ACCEPTED;
                        }
                        ogo.e(mrvVar, str4);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar6 = (bgn) createBuilder2.b;
                        bgnVar6.i = mrvVar.g;
                        bgnVar6.b |= 64;
                        Optional optional = bohVar2.d;
                        ogo.d(optional, "rank(...)");
                        int intValue3 = ((Number) ogy.d(optional, Integer.MAX_VALUE)).intValue();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar7 = (bgn) createBuilder2.b;
                        lnq lnqVar = it;
                        bgnVar7.b |= 128;
                        bgnVar7.j = intValue3;
                        Optional optional2 = bohVar.d;
                        ogo.d(optional2, "rank(...)");
                        int intValue4 = ((Number) ogy.d(optional2, Integer.MAX_VALUE)).intValue();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar8 = (bgn) createBuilder2.b;
                        bgnVar8.b |= 256;
                        bgnVar8.k = intValue4;
                        lhz lhzVar2 = ((boh) ((cag) cavVar.d).a.g(boaVar).orElse(boh.b)).f;
                        ogo.d(lhzVar2, "getScenarios(...)");
                        gbeVar = (gbe) obr.ah(lhzVar2);
                        if (gbeVar == null) {
                            gbeVar = gbe.SCENARIO_UNKNOWN;
                        }
                        ogo.e(gbeVar, str4);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar9 = (bgn) createBuilder2.b;
                        bgnVar9.m = gbeVar.B;
                        bgnVar9.b |= 1024;
                        cav cavVar3 = cavVar;
                        long a2 = cbn.a(bohVar.e) | cbn.a(bohVar2.e);
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        mnzVar = createBuilder2.b;
                        bgn bgnVar10 = (bgn) mnzVar;
                        bgnVar10.b |= 2048;
                        bgnVar10.n = a2;
                        boolean z3 = bohVar.c;
                        if (!mnzVar.isMutable()) {
                            createBuilder2.o();
                        }
                        mnzVar2 = createBuilder2.b;
                        bgn bgnVar11 = (bgn) mnzVar2;
                        bgnVar11.b |= 4096;
                        bgnVar11.o = z3;
                        if (!mnzVar2.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar12 = (bgn) createBuilder2.b;
                        bgnVar12.b |= 8192;
                        bgnVar12.p = z2;
                        Optional optional3 = bohVar2.g;
                        ogo.d(optional3, "processingDurationMillis(...)");
                        long longValue2 = ((Number) ogy.d(optional3, Long.MAX_VALUE)).longValue();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar13 = (bgn) createBuilder2.b;
                        bgnVar13.b |= 32768;
                        bgnVar13.r = longValue2;
                        long length = boaVar.b.a.length();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        bgn bgnVar14 = (bgn) createBuilder2.b;
                        bgnVar14.b |= 65536;
                        bgnVar14.s = length;
                        mnz m2 = createBuilder2.m();
                        ogo.d(m2, "build(...)");
                        bgn bgnVar15 = (bgn) m2;
                        this.b.m(bgnVar15);
                        a.m().v("WestworldDataLogger logged candidate: %s", bgnVar15);
                        caxVar2 = caxVar;
                        cavVar = cavVar3;
                        str = str4;
                        it = lnqVar;
                    }
                    mrvVar = mrv.DISPLAYED;
                    ogo.e(mrvVar, str4);
                    if (!createBuilder2.b.isMutable()) {
                    }
                    bgn bgnVar62 = (bgn) createBuilder2.b;
                    bgnVar62.i = mrvVar.g;
                    bgnVar62.b |= 64;
                    Optional optional4 = bohVar2.d;
                    ogo.d(optional4, "rank(...)");
                    int intValue32 = ((Number) ogy.d(optional4, Integer.MAX_VALUE)).intValue();
                    if (!createBuilder2.b.isMutable()) {
                    }
                    bgn bgnVar72 = (bgn) createBuilder2.b;
                    lnq lnqVar2 = it;
                    bgnVar72.b |= 128;
                    bgnVar72.j = intValue32;
                    Optional optional22 = bohVar.d;
                    ogo.d(optional22, "rank(...)");
                    int intValue42 = ((Number) ogy.d(optional22, Integer.MAX_VALUE)).intValue();
                    if (!createBuilder2.b.isMutable()) {
                    }
                    bgn bgnVar82 = (bgn) createBuilder2.b;
                    bgnVar82.b |= 256;
                    bgnVar82.k = intValue42;
                    lhz lhzVar22 = ((boh) ((cag) cavVar.d).a.g(boaVar).orElse(boh.b)).f;
                    ogo.d(lhzVar22, "getScenarios(...)");
                    gbeVar = (gbe) obr.ah(lhzVar22);
                    if (gbeVar == null) {
                    }
                    ogo.e(gbeVar, str4);
                    if (!createBuilder2.b.isMutable()) {
                    }
                    bgn bgnVar92 = (bgn) createBuilder2.b;
                    bgnVar92.m = gbeVar.B;
                    bgnVar92.b |= 1024;
                    cav cavVar32 = cavVar;
                    long a22 = cbn.a(bohVar.e) | cbn.a(bohVar2.e);
                    if (!createBuilder2.b.isMutable()) {
                    }
                    mnzVar = createBuilder2.b;
                    bgn bgnVar102 = (bgn) mnzVar;
                    bgnVar102.b |= 2048;
                    bgnVar102.n = a22;
                    boolean z32 = bohVar.c;
                    if (!mnzVar.isMutable()) {
                    }
                    mnzVar2 = createBuilder2.b;
                    bgn bgnVar112 = (bgn) mnzVar2;
                    bgnVar112.b |= 4096;
                    bgnVar112.o = z32;
                    if (!mnzVar2.isMutable()) {
                    }
                    bgn bgnVar122 = (bgn) createBuilder2.b;
                    bgnVar122.b |= 8192;
                    bgnVar122.p = z2;
                    Optional optional32 = bohVar2.g;
                    ogo.d(optional32, "processingDurationMillis(...)");
                    long longValue22 = ((Number) ogy.d(optional32, Long.MAX_VALUE)).longValue();
                    if (!createBuilder2.b.isMutable()) {
                    }
                    bgn bgnVar132 = (bgn) createBuilder2.b;
                    bgnVar132.b |= 32768;
                    bgnVar132.r = longValue22;
                    long length2 = boaVar.b.a.length();
                    if (!createBuilder2.b.isMutable()) {
                    }
                    bgn bgnVar142 = (bgn) createBuilder2.b;
                    bgnVar142.b |= 65536;
                    bgnVar142.s = length2;
                    mnz m22 = createBuilder2.m();
                    ogo.d(m22, "build(...)");
                    bgn bgnVar152 = (bgn) m22;
                    this.b.m(bgnVar152);
                    a.m().v("WestworldDataLogger logged candidate: %s", bgnVar152);
                    caxVar2 = caxVar;
                    cavVar = cavVar32;
                    str = str4;
                    it = lnqVar2;
                }
            }
            ogo.e(mrvVar, str4);
            if (!createBuilder2.b.isMutable()) {
            }
            bgn bgnVar622 = (bgn) createBuilder2.b;
            bgnVar622.i = mrvVar.g;
            bgnVar622.b |= 64;
            Optional optional42 = bohVar2.d;
            ogo.d(optional42, "rank(...)");
            int intValue322 = ((Number) ogy.d(optional42, Integer.MAX_VALUE)).intValue();
            if (!createBuilder2.b.isMutable()) {
            }
            bgn bgnVar722 = (bgn) createBuilder2.b;
            lnq lnqVar22 = it;
            bgnVar722.b |= 128;
            bgnVar722.j = intValue322;
            Optional optional222 = bohVar.d;
            ogo.d(optional222, "rank(...)");
            int intValue422 = ((Number) ogy.d(optional222, Integer.MAX_VALUE)).intValue();
            if (!createBuilder2.b.isMutable()) {
            }
            bgn bgnVar822 = (bgn) createBuilder2.b;
            bgnVar822.b |= 256;
            bgnVar822.k = intValue422;
            lhz lhzVar222 = ((boh) ((cag) cavVar.d).a.g(boaVar).orElse(boh.b)).f;
            ogo.d(lhzVar222, "getScenarios(...)");
            gbeVar = (gbe) obr.ah(lhzVar222);
            if (gbeVar == null) {
            }
            ogo.e(gbeVar, str4);
            if (!createBuilder2.b.isMutable()) {
            }
            bgn bgnVar922 = (bgn) createBuilder2.b;
            bgnVar922.m = gbeVar.B;
            bgnVar922.b |= 1024;
            cav cavVar322 = cavVar;
            long a222 = cbn.a(bohVar.e) | cbn.a(bohVar2.e);
            if (!createBuilder2.b.isMutable()) {
            }
            mnzVar = createBuilder2.b;
            bgn bgnVar1022 = (bgn) mnzVar;
            bgnVar1022.b |= 2048;
            bgnVar1022.n = a222;
            boolean z322 = bohVar.c;
            if (!mnzVar.isMutable()) {
            }
            mnzVar2 = createBuilder2.b;
            bgn bgnVar1122 = (bgn) mnzVar2;
            bgnVar1122.b |= 4096;
            bgnVar1122.o = z322;
            if (!mnzVar2.isMutable()) {
            }
            bgn bgnVar1222 = (bgn) createBuilder2.b;
            bgnVar1222.b |= 8192;
            bgnVar1222.p = z2;
            Optional optional322 = bohVar2.g;
            ogo.d(optional322, "processingDurationMillis(...)");
            long longValue222 = ((Number) ogy.d(optional322, Long.MAX_VALUE)).longValue();
            if (!createBuilder2.b.isMutable()) {
            }
            bgn bgnVar1322 = (bgn) createBuilder2.b;
            bgnVar1322.b |= 32768;
            bgnVar1322.r = longValue222;
            long length22 = boaVar.b.a.length();
            if (!createBuilder2.b.isMutable()) {
            }
            bgn bgnVar1422 = (bgn) createBuilder2.b;
            bgnVar1422.b |= 65536;
            bgnVar1422.s = length22;
            mnz m222 = createBuilder2.m();
            ogo.d(m222, "build(...)");
            bgn bgnVar1522 = (bgn) m222;
            this.b.m(bgnVar1522);
            a.m().v("WestworldDataLogger logged candidate: %s", bgnVar1522);
            caxVar2 = caxVar;
            cavVar = cavVar322;
            str = str4;
            it = lnqVar22;
        }
    }

    @Override // defpackage.caj
    public final void b() {
    }
}
