package defpackage;
/* compiled from: PG */
/* renamed from: git  reason: default package */
/* loaded from: classes.dex */
public final class git {
    public static final lgq a;
    public static final jpv b;
    public static final hin c;
    public static final hip d;
    public static final mxk e;
    private final boolean A;
    private final hin B;
    private final hip C;
    public final lgq f;
    public final jpv g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final mxk m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public final int q;
    public final boolean r;
    public final boolean s;
    public final int t;
    public final int u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    private final boolean z;

    static {
        int i = lgq.d;
        a = lmc.a;
        b = jpv.a;
        c = hin.a;
        d = hip.a;
        e = mxk.a;
    }

    public git() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof git) {
            git gitVar = (git) obj;
            if (hie.T(this.f, gitVar.f) && this.g.equals(gitVar.g) && this.h == gitVar.h && this.i == gitVar.i && this.j == gitVar.j && this.k == gitVar.k && this.l == gitVar.l && this.m.equals(gitVar.m) && this.z == gitVar.z && this.A == gitVar.A && this.n == gitVar.n && this.B.equals(gitVar.B) && this.C.equals(gitVar.C) && this.o == gitVar.o && this.p == gitVar.p && this.q == gitVar.q && this.r == gitVar.r && this.s == gitVar.s && this.t == gitVar.t && this.u == gitVar.u && this.v == gitVar.v && this.w == gitVar.w && this.x == gitVar.x && this.y == gitVar.y) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int hashCode = ((this.f.hashCode() ^ 1000003) * 1000003) ^ this.g.hashCode();
        int i13 = 1231;
        if (true != this.h) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i14 = ((hashCode * 1000003) ^ i) * 1000003;
        if (true != this.i) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i15 = (((i14 ^ i2) * 1000003) ^ this.j) * 1000003;
        if (true != this.k) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i16 = (i15 ^ i3) * 1000003;
        if (true != this.l) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int hashCode2 = (((i16 ^ i4) * 1000003) ^ this.m.hashCode()) * 1000003;
        if (true != this.z) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i17 = (hashCode2 ^ i5) * 1000003;
        if (true != this.A) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i18 = (i17 ^ i6) * 1000003;
        if (true != this.n) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int hashCode3 = (((((i18 ^ i7) * 1000003) ^ this.B.hashCode()) * 1000003) ^ this.C.hashCode()) * 1000003;
        if (true != this.o) {
            i8 = 1237;
        } else {
            i8 = 1231;
        }
        int i19 = (((((hashCode3 ^ i8) * 1000003) ^ this.p) * 1000003) ^ this.q) * 1000003;
        if (true != this.r) {
            i9 = 1237;
        } else {
            i9 = 1231;
        }
        int i20 = (i19 ^ i9) * 1000003;
        if (true != this.s) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        int i21 = (((((i20 ^ i10) * 1000003) ^ this.t) * 1000003) ^ this.u) * 1000003;
        if (true != this.v) {
            i11 = 1237;
        } else {
            i11 = 1231;
        }
        int i22 = (((i21 ^ i11) * 1000003) ^ this.w) * 1000003;
        if (true != this.x) {
            i12 = 1237;
        } else {
            i12 = 1231;
        }
        int i23 = (i22 ^ i12) * 1000003;
        if (true != this.y) {
            i13 = 1237;
        }
        return ((i23 ^ i13) * 1000003) ^ 1237;
    }

    public final String toString() {
        hip hipVar = this.C;
        hin hinVar = this.B;
        mxk mxkVar = this.m;
        jpv jpvVar = this.g;
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(jpvVar);
        String valueOf3 = String.valueOf(mxkVar);
        String valueOf4 = String.valueOf(hinVar);
        String valueOf5 = String.valueOf(hipVar);
        StringBuilder sb = new StringBuilder("SpeechRecognitionServiceConfig{firstPartyAppWhitelist=");
        sb.append(valueOf);
        sb.append(", domainIdMap=");
        sb.append(valueOf2);
        sb.append(", enabled=");
        sb.append(this.h);
        sb.append(", systemLpDownloadOnStartEnabled=");
        sb.append(this.i);
        sb.append(", sodaTtlSec=");
        sb.append(this.j);
        sb.append(", sodaAudioDumpToDiskEnabled=");
        sb.append(this.k);
        sb.append(", resumableDiarizationEnabled=");
        sb.append(this.l);
        sb.append(", onDeviceBiasingParams=");
        sb.append(valueOf3);
        sb.append(", recognitionSessionLoggingUsesWordSeparator=");
        sb.append(this.z);
        sb.append(", recognitionSessionLoggingUsesLangIdEvents=");
        sb.append(this.A);
        sb.append(", clearLoggingEventsIfTooMuchMemory=");
        sb.append(this.n);
        sb.append(", biasNameOptions=");
        sb.append(valueOf4);
        sb.append(", commandBiasingEmergencyFixConfig=");
        sb.append(valueOf5);
        sb.append(", skipModelDownloadUserConfirmation=");
        sb.append(this.o);
        sb.append(", multilangMaxNumberOfSwitchesPerFinal=");
        sb.append(this.p);
        sb.append(", multilangNoSwitchAfterMsPerFinal=");
        sb.append(this.q);
        sb.append(", enableContextBiasingForMultilang=");
        sb.append(this.r);
        sb.append(", enableBestEffortSwitchUponFinalForMultilang=");
        sb.append(this.s);
        sb.append(", wordLevelConfidenceVersion=");
        sb.append(this.t);
        sb.append(", triggerModelDownloadTimeoutSec=");
        sb.append(this.u);
        sb.append(", triggerModelDownloadListenerEnabled=");
        sb.append(this.v);
        sb.append(", maxConcurrentRecognitionSessions=");
        sb.append(this.w);
        sb.append(", multilangSessionRewindEnabled=");
        sb.append(this.x);
        boolean z = this.y;
        sb.append(", diarizationContextAlignmentEnabled=");
        sb.append(z);
        sb.append(", enableLocaleValidation=false}");
        return sb.toString();
    }

    public git(lgq lgqVar, jpv jpvVar, boolean z, boolean z2, int i, boolean z3, boolean z4, mxk mxkVar, boolean z5, boolean z6, boolean z7, hin hinVar, hip hipVar, boolean z8, int i2, int i3, boolean z9, boolean z10, int i4, int i5, boolean z11, int i6, boolean z12, boolean z13) {
        this.f = lgqVar;
        this.g = jpvVar;
        this.h = z;
        this.i = z2;
        this.j = i;
        this.k = z3;
        this.l = z4;
        this.m = mxkVar;
        this.z = z5;
        this.A = z6;
        this.n = z7;
        this.B = hinVar;
        this.C = hipVar;
        this.o = z8;
        this.p = i2;
        this.q = i3;
        this.r = z9;
        this.s = z10;
        this.t = i4;
        this.u = i5;
        this.v = z11;
        this.w = i6;
        this.x = z12;
        this.y = z13;
    }
}
