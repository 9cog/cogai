package defpackage;
/* compiled from: PG */
/* renamed from: cnx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cnx implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cnx(coa coaVar, cns cnsVar, int i) {
        this.c = i;
        this.b = coaVar;
        this.a = cnsVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00dc, code lost:
        if (r3 != 2) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        if (this.c != 0) {
            coa coaVar = (coa) this.b;
            if (!coaVar.c.y()) {
                ((lpe) ((lpe) coa.a.f()).j("com/google/android/apps/miphone/aiai/captions/logging/impl/ClearcutCaptionsEventLogger", "logCaptionsSessionEnded", 147, "ClearcutCaptionsEventLogger.java")).s("logCaptionsSessionEnded(): threshold reached, will not log.");
                return;
            }
            Object obj = this.a;
            coaVar.c.l();
            mns F = coa.F(10);
            cns cnsVar = (cns) obj;
            int w = dor.w(cnsVar.a);
            if (!F.b.isMutable()) {
                F.o();
            }
            fmr fmrVar = (fmr) F.b;
            fmr fmrVar2 = fmr.a;
            fmrVar.e = w - 1;
            fmrVar.b |= 4;
            int i2 = cnsVar.b;
            if (!F.b.isMutable()) {
                F.o();
            }
            mnz mnzVar = F.b;
            fmr fmrVar3 = (fmr) mnzVar;
            fmrVar3.b |= 16;
            fmrVar3.g = i2;
            int i3 = cnsVar.c;
            if (!mnzVar.isMutable()) {
                F.o();
            }
            mnz mnzVar2 = F.b;
            fmr fmrVar4 = (fmr) mnzVar2;
            fmrVar4.b |= 128;
            fmrVar4.j = i3;
            int i4 = cnsVar.e;
            if (!mnzVar2.isMutable()) {
                F.o();
            }
            fmr fmrVar5 = (fmr) F.b;
            fmrVar5.b |= 256;
            fmrVar5.k = i4;
            int i5 = cnsVar.G;
            chv chvVar = chv.AUDIO_SOURCE_MEDIA;
            int i6 = i5 - 1;
            if (i5 != 0) {
                int i7 = 3;
                if (i6 != 1) {
                    if (i6 != 2) {
                        i = 1;
                    } else {
                        i = 3;
                    }
                } else {
                    i = 2;
                }
                if (!F.b.isMutable()) {
                    F.o();
                }
                fmr fmrVar6 = (fmr) F.b;
                fmrVar6.i = i - 1;
                fmrVar6.b |= 64;
                int ordinal = cnsVar.f.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        i7 = 2;
                    }
                    if (!F.b.isMutable()) {
                        F.o();
                    }
                    fmr fmrVar7 = (fmr) F.b;
                    fmrVar7.l = i7 - 1;
                    fmrVar7.b |= 512;
                    long a = cnw.a(coaVar.f, cnsVar.g);
                    if (!F.b.isMutable()) {
                        F.o();
                    }
                    fmr fmrVar8 = (fmr) F.b;
                    fmrVar8.b |= 1024;
                    fmrVar8.m = a;
                    if (cnsVar.d.isPresent()) {
                        String c = cnw.c(coaVar.g, (String) cnsVar.d.get());
                        if (!F.b.isMutable()) {
                            F.o();
                        }
                        fmr fmrVar9 = (fmr) F.b;
                        c.getClass();
                        fmrVar9.b |= 8;
                        fmrVar9.f = c;
                    }
                    coaVar.E(F);
                    return;
                }
                i7 = 1;
                if (!F.b.isMutable()) {
                }
                fmr fmrVar72 = (fmr) F.b;
                fmrVar72.l = i7 - 1;
                fmrVar72.b |= 512;
                long a2 = cnw.a(coaVar.f, cnsVar.g);
                if (!F.b.isMutable()) {
                }
                fmr fmrVar82 = (fmr) F.b;
                fmrVar82.b |= 1024;
                fmrVar82.m = a2;
                if (cnsVar.d.isPresent()) {
                }
                coaVar.E(F);
                return;
            }
            throw null;
        }
        dor dorVar = (dor) ((coa) this.a).b.a();
        mns createBuilder = fmz.a.createBuilder();
        fmr fmrVar10 = (fmr) ((mns) this.b).m();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fmz fmzVar = (fmz) createBuilder.b;
        fmrVar10.getClass();
        fmzVar.d = fmrVar10;
        fmzVar.c = 15;
        fmz fmzVar2 = (fmz) createBuilder.m();
    }

    public /* synthetic */ cnx(coa coaVar, mns mnsVar, int i) {
        this.c = i;
        this.a = coaVar;
        this.b = mnsVar;
    }
}
