package defpackage;
/* compiled from: PG */
/* renamed from: hqc  reason: default package */
/* loaded from: classes.dex */
public final class hqc {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final myy f;
    public final boolean g;
    public final mxu h;
    public final int i;
    public final mmy j;
    public final String k;
    public final hpw l;
    public final hqn m;
    public final mxy n;
    public final myq o;
    public final myt p;
    public final myn q;
    public final myx r;
    public final mxv s;
    public final String t;
    public final String u;
    public final String v;
    public final boolean w;
    public final boolean x;

    public hqc() {
        throw null;
    }

    public final boolean equals(Object obj) {
        myy myyVar;
        String str;
        hpw hpwVar;
        hqn hqnVar;
        mxy mxyVar;
        myq myqVar;
        myt mytVar;
        myn mynVar;
        myx myxVar;
        mxv mxvVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof hqc) {
            hqc hqcVar = (hqc) obj;
            if (this.a.equals(hqcVar.a) && this.b.equals(hqcVar.b) && this.c.equals(hqcVar.c) && this.d == hqcVar.d && this.e == hqcVar.e && ((myyVar = this.f) != null ? myyVar.equals(hqcVar.f) : hqcVar.f == null) && this.g == hqcVar.g && this.h.equals(hqcVar.h) && this.i == hqcVar.i && this.j.equals(hqcVar.j) && ((str = this.k) != null ? str.equals(hqcVar.k) : hqcVar.k == null) && ((hpwVar = this.l) != null ? hpwVar.equals(hqcVar.l) : hqcVar.l == null) && ((hqnVar = this.m) != null ? hqnVar.equals(hqcVar.m) : hqcVar.m == null) && ((mxyVar = this.n) != null ? mxyVar.equals(hqcVar.n) : hqcVar.n == null) && ((myqVar = this.o) != null ? myqVar.equals(hqcVar.o) : hqcVar.o == null) && ((mytVar = this.p) != null ? mytVar.equals(hqcVar.p) : hqcVar.p == null) && ((mynVar = this.q) != null ? mynVar.equals(hqcVar.q) : hqcVar.q == null) && ((myxVar = this.r) != null ? myxVar.equals(hqcVar.r) : hqcVar.r == null) && ((mxvVar = this.s) != null ? mxvVar.equals(hqcVar.s) : hqcVar.s == null) && this.t.equals(hqcVar.t) && this.u.equals(hqcVar.u) && this.v.equals(hqcVar.v) && this.w == hqcVar.w && this.x == hqcVar.x) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        int i2;
        int i3;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int i4;
        int hashCode10 = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        myy myyVar = this.f;
        int i5 = 0;
        if (myyVar == null) {
            hashCode = 0;
        } else {
            hashCode = myyVar.hashCode();
        }
        int i6 = ((((((((((hashCode10 * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003;
        int i7 = 1231;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i8 = (i6 ^ 1237) * 1000003;
        if (true != this.e) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i9 = (((((i8 ^ i) * 1000003) ^ i2) * 1000003) ^ hashCode) * 1000003;
        if (true != this.g) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int hashCode11 = (((((((((((((i9 ^ i3) * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i) * 1000003) ^ 1237) * 1000003) ^ this.j.hashCode()) * 1000003;
        String str = this.k;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i10 = (hashCode11 ^ hashCode2) * 1000003;
        hpw hpwVar = this.l;
        if (hpwVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = hpwVar.hashCode();
        }
        int i11 = (i10 ^ hashCode3) * 1000003;
        hqn hqnVar = this.m;
        if (hqnVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = hqnVar.hashCode();
        }
        int i12 = (i11 ^ hashCode4) * 1000003;
        mxy mxyVar = this.n;
        if (mxyVar == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = mxyVar.hashCode();
        }
        int i13 = (i12 ^ hashCode5) * 1000003;
        myq myqVar = this.o;
        if (myqVar == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = myqVar.hashCode();
        }
        int i14 = (i13 ^ hashCode6) * 1000003;
        myt mytVar = this.p;
        if (mytVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = mytVar.hashCode();
        }
        int i15 = (i14 ^ hashCode7) * 1000003;
        myn mynVar = this.q;
        if (mynVar == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = mynVar.hashCode();
        }
        int i16 = (i15 ^ hashCode8) * 1000003;
        myx myxVar = this.r;
        if (myxVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = myxVar.hashCode();
        }
        int i17 = (i16 ^ hashCode9) * 1000003;
        mxv mxvVar = this.s;
        if (mxvVar != null) {
            i5 = mxvVar.hashCode();
        }
        int hashCode12 = (((((((((i17 ^ i5) * (-721379959)) ^ this.t.hashCode()) * 1000003) ^ this.u.hashCode()) * 1000003) ^ 1237) * 1000003) ^ this.v.hashCode()) * 1000003;
        if (true != this.w) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i18 = (hashCode12 ^ i4) * 1000003;
        if (true != this.x) {
            i7 = 1237;
        }
        return ((i18 ^ i7) * 1000003) ^ 1237;
    }

    public final String toString() {
        mxv mxvVar = this.s;
        myx myxVar = this.r;
        myn mynVar = this.q;
        myt mytVar = this.p;
        myq myqVar = this.o;
        mxy mxyVar = this.n;
        hqn hqnVar = this.m;
        hpw hpwVar = this.l;
        mmy mmyVar = this.j;
        mxu mxuVar = this.h;
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(mxuVar);
        String valueOf3 = String.valueOf(mmyVar);
        String valueOf4 = String.valueOf(hpwVar);
        String valueOf5 = String.valueOf(hqnVar);
        String valueOf6 = String.valueOf(mxyVar);
        String valueOf7 = String.valueOf(myqVar);
        String valueOf8 = String.valueOf(mytVar);
        String valueOf9 = String.valueOf(mynVar);
        String valueOf10 = String.valueOf(myxVar);
        String valueOf11 = String.valueOf(mxvVar);
        StringBuilder sb = new StringBuilder("SodaParams{sodaResourcesDir=");
        sb.append(this.a);
        sb.append(", sodaCacheDir=");
        sb.append(this.b);
        sb.append(", hotwordModelPath=");
        sb.append(this.c);
        sb.append(", expectAsrAfterHotword=false, requireHotword=false, addHotwordBuffer=false, resetOnFinalResult=false, attachQueryAudio=false, uploadAudiosToServer=false, maskOffensiveWords=");
        sb.append(this.d);
        sb.append(", enableLongform=");
        sb.append(this.e);
        sb.append(", enableFormatting=");
        sb.append(valueOf);
        sb.append(", hidePartialTrailingPunctuation=");
        sb.append(this.g);
        sb.append(", forceDisableOpenMic=false, forceDisableSpeakerVerification=false, applicationDomain=");
        sb.append(valueOf2);
        sb.append(", channelCount=");
        sb.append(this.i);
        sb.append(", boostRecognizerPriority=false, hotwordModel=");
        sb.append(valueOf3);
        sb.append(", locale=");
        sb.append(this.k);
        sb.append(", sodaCallback=");
        sb.append(valueOf4);
        sb.append(", sodaDataProvider=");
        sb.append(valueOf5);
        sb.append(", clientInfo=");
        sb.append(valueOf6);
        sb.append(", diarizationConfig=");
        sb.append(valueOf7);
        sb.append(", langIdConfig=");
        sb.append(valueOf8);
        sb.append(", audioDumpConfig=");
        sb.append(valueOf9);
        sb.append(", multilangConfig=");
        sb.append(valueOf10);
        sb.append(", audioOutputConfig=");
        sb.append(valueOf11);
        sb.append(", aiCoreConfig=null, languageModel=");
        sb.append(this.t);
        sb.append(", tisidModelPath=");
        sb.append(this.u);
        boolean z = this.x;
        boolean z2 = this.w;
        String str = this.v;
        sb.append(", tisidStandaloneRuntimePreferred=false, personalizedResourcesDir=");
        sb.append(str);
        sb.append(", enableConcurrency=");
        sb.append(z2);
        sb.append(", enablePartialAlignments=");
        sb.append(z);
        sb.append(", enabledFasterAudioTranscription=false}");
        return sb.toString();
    }

    public hqc(String str, String str2, String str3, boolean z, boolean z2, myy myyVar, boolean z3, mxu mxuVar, int i, mmy mmyVar, String str4, hpw hpwVar, hqn hqnVar, mxy mxyVar, myq myqVar, myt mytVar, myn mynVar, myx myxVar, mxv mxvVar, String str5, String str6, String str7, boolean z4, boolean z5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = myyVar;
        this.g = z3;
        this.h = mxuVar;
        this.i = i;
        this.j = mmyVar;
        this.k = str4;
        this.l = hpwVar;
        this.m = hqnVar;
        this.n = mxyVar;
        this.o = myqVar;
        this.p = mytVar;
        this.q = mynVar;
        this.r = myxVar;
        this.s = mxvVar;
        this.t = str5;
        this.u = str6;
        this.v = str7;
        this.w = z4;
        this.x = z5;
    }
}
