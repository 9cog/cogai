package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jut  reason: default package */
/* loaded from: classes.dex */
public final class jut {
    public final int A;
    public final int B;
    private final int C;
    private final lgq D;
    private final Optional E;
    private final boolean F;
    private final Optional G;
    private final Optional H;
    private final Optional I;
    private final lgq J;
    private final String K;
    public final String a;
    public final String b;
    public final String c;
    public final mxu d;
    public final boolean e;
    public final int f;
    public final int g;
    public final Optional h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final Optional l;
    public final boolean m;
    public final boolean n;
    public final Optional o;
    public final Optional p;
    public final String q;
    public final lgq r;
    public final boolean s;
    public final Optional t;
    public final Optional u;
    public final boolean v;
    public final boolean w;
    public final Optional x;
    public final Optional y;
    public final boolean z;

    public jut() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jut) {
            jut jutVar = (jut) obj;
            if (this.C == jutVar.C && this.a.equals(jutVar.a) && hie.T(this.D, jutVar.D) && this.b.equals(jutVar.b) && this.c.equals(jutVar.c)) {
                int i = this.A;
                int i2 = jutVar.A;
                if (i != 0) {
                    if (i == i2 && this.E.equals(jutVar.E) && this.d.equals(jutVar.d)) {
                        int i3 = this.B;
                        int i4 = jutVar.B;
                        if (i3 != 0) {
                            if (i3 == i4 && this.e == jutVar.e && this.F == jutVar.F && this.f == jutVar.f && this.g == jutVar.g && this.h.equals(jutVar.h) && this.i == jutVar.i && this.j == jutVar.j && this.k == jutVar.k && this.l.equals(jutVar.l) && this.m == jutVar.m && this.n == jutVar.n && this.o.equals(jutVar.o) && this.p.equals(jutVar.p) && this.q.equals(jutVar.q) && hie.T(this.r, jutVar.r) && this.s == jutVar.s && this.t.equals(jutVar.t) && this.u.equals(jutVar.u) && this.G.equals(jutVar.G) && this.v == jutVar.v && this.w == jutVar.w && this.x.equals(jutVar.x) && this.H.equals(jutVar.H) && this.I.equals(jutVar.I) && hie.T(this.J, jutVar.J) && this.K.equals(jutVar.K) && this.y.equals(jutVar.y) && this.z == jutVar.z) {
                                return true;
                            }
                        } else {
                            throw null;
                        }
                    }
                } else {
                    throw null;
                }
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
        int hashCode = ((((((((this.C ^ 1000003) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.D.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        int i11 = this.A;
        a.Q(i11);
        int hashCode2 = (((((hashCode * 1000003) ^ i11) * 1000003) ^ this.E.hashCode()) * 1000003) ^ this.d.hashCode();
        int i12 = this.B;
        a.Q(i12);
        boolean z = this.F;
        int hashCode3 = this.h.hashCode();
        int i13 = 1231;
        if (true != z) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.e) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i14 = (((((((((((hashCode2 * 1000003) ^ i12) * 1000003) ^ i2) * 1000003) ^ i) * 1000003) ^ this.f) * 1000003) ^ this.g) * 1000003) ^ hashCode3;
        Optional optional = this.l;
        boolean z2 = this.k;
        int hashCode4 = optional.hashCode();
        if (true != z2) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        if (true != this.j) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        if (true != this.i) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i15 = (((((((((i14 * 1000003) ^ 1237) * 1000003) ^ i5) * 1000003) ^ i4) * 1000003) ^ i3) * 1000003) ^ hashCode4;
        Optional optional2 = this.o;
        boolean z3 = this.n;
        int hashCode5 = optional2.hashCode();
        if (true != z3) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        if (true != this.m) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int hashCode6 = (((((((((((i15 * 1000003) ^ i7) * 1000003) ^ i6) * 1000003) ^ hashCode5) * 1000003) ^ this.p.hashCode()) * 1000003) ^ this.q.hashCode()) * 1000003) ^ this.r.hashCode();
        Optional optional3 = this.t;
        if (true != this.s) {
            i8 = 1237;
        } else {
            i8 = 1231;
        }
        int hashCode7 = ((((((((hashCode6 * 1000003) ^ i8) * 1000003) ^ optional3.hashCode()) * 1000003) ^ this.u.hashCode()) * 1000003) ^ this.G.hashCode()) * 1000003;
        if (true != this.v) {
            i9 = 1237;
        } else {
            i9 = 1231;
        }
        int i16 = (hashCode7 ^ i9) * 1000003;
        if (true != this.w) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        int hashCode8 = (((((((((((((((i16 ^ i10) * 1000003) ^ this.x.hashCode()) * 1000003) ^ this.H.hashCode()) * 1000003) ^ this.I.hashCode()) * 1000003) ^ this.J.hashCode()) * 1000003) ^ this.K.hashCode()) * 1000003) ^ this.y.hashCode()) * 1000003) ^ 1237) * 1000003;
        if (true != this.z) {
            i13 = 1237;
        }
        return hashCode8 ^ i13;
    }

    public final String toString() {
        String str;
        String valueOf = String.valueOf(this.D);
        int i = this.A;
        String str2 = "null";
        if (i == 0) {
            str = "null";
        } else {
            str = jro.i(i);
        }
        Optional optional = this.E;
        mxu mxuVar = this.d;
        int i2 = this.B;
        String valueOf2 = String.valueOf(optional);
        String valueOf3 = String.valueOf(mxuVar);
        if (i2 != 0) {
            str2 = jro.d(i2);
        }
        Optional optional2 = this.h;
        Optional optional3 = this.l;
        Optional optional4 = this.o;
        Optional optional5 = this.p;
        lgq lgqVar = this.r;
        Optional optional6 = this.t;
        Optional optional7 = this.u;
        Optional optional8 = this.G;
        Optional optional9 = this.x;
        Optional optional10 = this.H;
        String str3 = str2;
        Optional optional11 = this.I;
        lgq lgqVar2 = this.J;
        Optional optional12 = this.y;
        String valueOf4 = String.valueOf(optional2);
        String valueOf5 = String.valueOf(optional3);
        String valueOf6 = String.valueOf(optional4);
        String valueOf7 = String.valueOf(optional5);
        String valueOf8 = String.valueOf(lgqVar);
        String valueOf9 = String.valueOf(optional6);
        String valueOf10 = String.valueOf(optional7);
        String valueOf11 = String.valueOf(optional8);
        String valueOf12 = String.valueOf(optional9);
        String valueOf13 = String.valueOf(optional10);
        String valueOf14 = String.valueOf(optional11);
        String valueOf15 = String.valueOf(lgqVar2);
        String valueOf16 = String.valueOf(optional12);
        StringBuilder sb = new StringBuilder("TranscriptionParams{maxResults=");
        sb.append(this.C);
        sb.append(", language=");
        sb.append(this.a);
        sb.append(", additionalLanguages=");
        sb.append(valueOf);
        sb.append(", triggerApplicationId=");
        sb.append(this.b);
        sb.append(", overrideTriggerApplicationId=");
        sb.append(this.c);
        sb.append(", entrypoint=");
        sb.append(str);
        sb.append(", audioRecordingEncoding=");
        sb.append(valueOf2);
        sb.append(", applicationDomain=");
        sb.append(valueOf3);
        sb.append(", recognizerMode=");
        sb.append(str3);
        sb.append(", preferOffline=");
        sb.append(this.e);
        sb.append(", enablePartialResults=");
        sb.append(this.F);
        sb.append(", minSpeechLengthMs=");
        sb.append(this.f);
        sb.append(", speechInputCompleteSilenceLengthMs=");
        sb.append(this.g);
        sb.append(", audioSource=");
        sb.append(valueOf4);
        boolean z = this.z;
        String str4 = this.K;
        boolean z2 = this.w;
        boolean z3 = this.v;
        boolean z4 = this.s;
        String str5 = this.q;
        boolean z5 = this.n;
        boolean z6 = this.m;
        boolean z7 = this.k;
        boolean z8 = this.j;
        boolean z9 = this.i;
        sb.append(", muteMicForTalkBack=false, multiSegment=");
        sb.append(z9);
        sb.append(", requestSodaEvent=");
        sb.append(z8);
        sb.append(", profanityFilter=");
        sb.append(z7);
        sb.append(", enableFormatting=");
        sb.append(valueOf5);
        sb.append(", hidePartialTrailingPunctuation=");
        sb.append(z6);
        sb.append(", muteAudioBeeps=");
        sb.append(z5);
        sb.append(", attributionSource=");
        sb.append(valueOf6);
        sb.append(", diarizationConfig=");
        sb.append(valueOf7);
        sb.append(", languageModel=");
        sb.append(str5);
        sb.append(", biasingStrings=");
        sb.append(valueOf8);
        sb.append(", enableDeviceContextBiasing=");
        sb.append(z4);
        sb.append(", langIdConfig=");
        sb.append(valueOf9);
        sb.append(", multilangConfig=");
        sb.append(valueOf10);
        sb.append(", aiCoreConfig=");
        sb.append(valueOf11);
        sb.append(", requestWordTiming=");
        sb.append(z3);
        sb.append(", requestWordConfidence=");
        sb.append(z2);
        sb.append(", hostAppId=");
        sb.append(valueOf12);
        sb.append(", prebuiltBiasingConfig=");
        sb.append(valueOf13);
        sb.append(", s3DataDonationRequest=");
        sb.append(valueOf14);
        sb.append(", experimentIds=");
        sb.append(valueOf15);
        sb.append(", s3SecondaryRouting=");
        sb.append(str4);
        sb.append(", onDeviceRecognitionContext=");
        sb.append(valueOf16);
        sb.append(", enableReuseSodaInstance=false, enablePartialAlignments=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public jut(int i, String str, lgq lgqVar, String str2, String str3, int i2, Optional optional, mxu mxuVar, int i3, boolean z, boolean z2, int i4, int i5, Optional optional2, boolean z3, boolean z4, boolean z5, Optional optional3, boolean z6, boolean z7, Optional optional4, Optional optional5, String str4, lgq lgqVar2, boolean z8, Optional optional6, Optional optional7, Optional optional8, boolean z9, boolean z10, Optional optional9, Optional optional10, Optional optional11, lgq lgqVar3, String str5, Optional optional12, boolean z11) {
        this.C = i;
        this.a = str;
        this.D = lgqVar;
        this.b = str2;
        this.c = str3;
        this.A = i2;
        this.E = optional;
        this.d = mxuVar;
        this.B = i3;
        this.e = z;
        this.F = z2;
        this.f = i4;
        this.g = i5;
        this.h = optional2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = optional3;
        this.m = z6;
        this.n = z7;
        this.o = optional4;
        this.p = optional5;
        this.q = str4;
        this.r = lgqVar2;
        this.s = z8;
        this.t = optional6;
        this.u = optional7;
        this.G = optional8;
        this.v = z9;
        this.w = z10;
        this.x = optional9;
        this.H = optional10;
        this.I = optional11;
        this.J = lgqVar3;
        this.K = str5;
        this.y = optional12;
        this.z = z11;
    }
}
