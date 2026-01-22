package defpackage;
/* compiled from: PG */
/* renamed from: gme  reason: default package */
/* loaded from: classes.dex */
final class gme extends gmt {
    public String a;
    public int b;
    public long c;
    public lgy d;
    public bhr e;
    public bhr f;
    public bhr g;
    public bhr h;
    public lgy i;
    public lgy j;
    public short k;
    private int l;
    private jux m;
    private String n;
    private long o;
    private boolean p;
    private int q;
    private boolean r;

    public gme() {
    }

    @Override // defpackage.gmt
    public final gmu a() {
        String str;
        jux juxVar;
        String str2;
        lgy lgyVar;
        bhr bhrVar;
        bhr bhrVar2;
        bhr bhrVar3;
        bhr bhrVar4;
        lgy lgyVar2;
        lgy lgyVar3;
        if (this.k == Short.MAX_VALUE && (str = this.a) != null && (juxVar = this.m) != null && (str2 = this.n) != null && (lgyVar = this.d) != null && (bhrVar = this.e) != null && (bhrVar2 = this.f) != null && (bhrVar3 = this.g) != null && (bhrVar4 = this.h) != null && (lgyVar2 = this.i) != null && (lgyVar3 = this.j) != null) {
            return new gmf(this.l, str, juxVar, this.b, str2, this.c, this.o, this.p, this.q, lgyVar, bhrVar, bhrVar2, bhrVar3, bhrVar4, lgyVar2, lgyVar3, this.r);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.k & 1) == 0) {
            sb.append(" modelVersion");
        }
        if (this.a == null) {
            sb.append(" locale");
        }
        if (this.m == null) {
            sb.append(" personalizationInfo");
        }
        if ((this.k & 2) == 0) {
            sb.append(" callerUid");
        }
        if (this.n == null) {
            sb.append(" callingPackageName");
        }
        if ((this.k & 4) == 0) {
            sb.append(" startTimeMs");
        }
        if ((this.k & 8) == 0) {
            sb.append(" endTimeMs");
        }
        if ((this.k & 16) == 0) {
            sb.append(" sodaFirstWordTranscriptionMs");
        }
        if ((this.k & 32) == 0) {
            sb.append(" firstTranscriptionSnapshotLatencyMs");
        }
        if ((this.k & 64) == 0) {
            sb.append(" isRestart");
        }
        if ((this.k & 128) == 0) {
            sb.append(" error");
        }
        if ((this.k & 256) == 0) {
            sb.append(" sodaUnstableWordsCount");
        }
        if ((this.k & 512) == 0) {
            sb.append(" clientUnstableWordsCount");
        }
        if ((this.k & 1024) == 0) {
            sb.append(" asrSessionCount");
        }
        if ((this.k & 2048) == 0) {
            sb.append(" asrSegmentsCount");
        }
        if ((this.k & 4096) == 0) {
            sb.append(" moreThan2SecondsOfDecoderSilence");
        }
        if ((this.k & 8192) == 0) {
            sb.append(" moreThan5SecondsOfDecoderSilence");
        }
        if (this.d == null) {
            sb.append(" sameWordAtLeastThreeTimesInARow");
        }
        if (this.e == null) {
            sb.append(" wordTranscriptionStats");
        }
        if (this.f == null) {
            sb.append(" punctuationTranscriptionStats");
        }
        if (this.g == null) {
            sb.append(" predictedPunctuationTranscriptionStats");
        }
        if (this.h == null) {
            sb.append(" emojiTranscriptionStats");
        }
        if (this.i == null) {
            sb.append(" biasedPhrasesTranscriptionStats");
        }
        if (this.j == null) {
            sb.append(" biasedPhrasesEditStats");
        }
        if ((this.k & 16384) == 0) {
            sb.append(" isSmartDictation");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // defpackage.gmt
    public final void b(String str) {
        if (str != null) {
            this.n = str;
            return;
        }
        throw new NullPointerException("Null callingPackageName");
    }

    @Override // defpackage.gmt
    public final void c(long j) {
        this.o = j;
        this.k = (short) (this.k | 8);
    }

    @Override // defpackage.gmt
    public final void d(int i) {
        this.q = i;
        this.k = (short) (this.k | 128);
    }

    @Override // defpackage.gmt
    public final void e(boolean z) {
        this.p = z;
        this.k = (short) (this.k | 64);
    }

    @Override // defpackage.gmt
    public final void f(boolean z) {
        this.r = z;
        this.k = (short) (this.k | 16384);
    }

    @Override // defpackage.gmt
    public final void g(int i) {
        this.l = i;
        this.k = (short) (this.k | 1);
    }

    @Override // defpackage.gmt
    public final void h(jux juxVar) {
        if (juxVar != null) {
            this.m = juxVar;
            return;
        }
        throw new NullPointerException("Null personalizationInfo");
    }

    public gme(gmu gmuVar) {
        gmf gmfVar = (gmf) gmuVar;
        this.l = gmfVar.a;
        this.a = gmfVar.b;
        this.m = gmfVar.c;
        this.b = gmfVar.d;
        this.n = gmfVar.e;
        this.c = gmfVar.f;
        this.o = gmfVar.g;
        this.p = gmfVar.h;
        this.q = gmfVar.i;
        this.d = gmfVar.j;
        this.e = gmfVar.k;
        this.f = gmfVar.l;
        this.g = gmfVar.m;
        this.h = gmfVar.n;
        this.i = gmfVar.o;
        this.j = gmfVar.p;
        this.r = gmfVar.q;
        this.k = Short.MAX_VALUE;
    }
}
