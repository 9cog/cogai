package defpackage;
/* compiled from: PG */
/* renamed from: ahk  reason: default package */
/* loaded from: classes.dex */
public final class ahk extends ofb implements ofx {
    int a;
    final /* synthetic */ aht b;
    final /* synthetic */ int[] c;
    final /* synthetic */ String[] d;
    private /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahk(aht ahtVar, int[] iArr, String[] strArr, oei oeiVar) {
        super(2, oeiVar);
        this.b = ahtVar;
        this.c = iArr;
        this.d = strArr;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahk) c((oob) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        if (r7 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
        if (defpackage.ogo.u((defpackage.oeo) r7, r11, r21) != r0) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
        if (r10.n(r11, r21) != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb A[Catch: all -> 0x00d3, TryCatch #1 {all -> 0x00d3, blocks: (B:32:0x00b8, B:34:0x00bb, B:36:0x00ca), top: B:48:0x00b8 }] */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        int[] iArr;
        oob oobVar;
        Object m;
        oeq oeqVar = oeq.a;
        int i = this.a;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        oobVar = (oob) this.e;
                        obr.k(obj);
                        ogw ogwVar = new ogw();
                        bdx bdxVar = this.b.f;
                        ahj ahjVar = new ahj(ogwVar, oobVar, this.d, this.c);
                        this.e = null;
                        this.a = 3;
                    } else {
                        obr.k(obj);
                        throw new obw();
                    }
                } else {
                    oobVar = (oob) this.e;
                    obr.k(obj);
                    m = obj;
                    ahh ahhVar = new ahh(this.b, null);
                    this.e = oobVar;
                    this.a = 2;
                }
            } else {
                obr.k(obj);
                oobVar = (oob) this.e;
                aht ahtVar = this.b;
                int[] iArr2 = this.c;
                ogo.e(iArr2, "tableIds");
                agf agfVar = ahtVar.d;
                agfVar.a.lock();
                try {
                    boolean z = false;
                    for (int i2 : iArr2) {
                        long[] jArr = agfVar.b;
                        long j = jArr[i2];
                        jArr[i2] = j + 1;
                        if (j == 0) {
                            agfVar.d = true;
                            z = true;
                        }
                    }
                    if (z) {
                        aht ahtVar2 = this.b;
                        this.e = oobVar;
                        this.a = 1;
                        m = wl.m(ahtVar2.a, false, this);
                    }
                    ogw ogwVar2 = new ogw();
                    bdx bdxVar2 = this.b.f;
                    ahj ahjVar2 = new ahj(ogwVar2, oobVar, this.d, this.c);
                    this.e = null;
                    this.a = 3;
                } finally {
                }
            }
        } catch (Throwable th) {
            aht ahtVar3 = this.b;
            iArr = this.c;
            ogo.e(iArr, "tableIds");
            agf agfVar2 = ahtVar3.d;
            agfVar2.a.lock();
            while (r8 < r6) {
            }
            throw th;
        }
        aht ahtVar32 = this.b;
        iArr = this.c;
        ogo.e(iArr, "tableIds");
        agf agfVar22 = ahtVar32.d;
        agfVar22.a.lock();
        try {
            for (int i3 : iArr) {
                long[] jArr2 = agfVar22.b;
                long j2 = jArr2[i3];
                jArr2[i3] = (-1) + j2;
                if (j2 == 1) {
                    agfVar22.d = true;
                }
            }
            throw th;
        } finally {
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ahk ahkVar = new ahk(this.b, this.c, this.d, oeiVar);
        ahkVar.e = obj;
        return ahkVar;
    }
}
