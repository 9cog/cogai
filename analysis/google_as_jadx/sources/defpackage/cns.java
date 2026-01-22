package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cns  reason: default package */
/* loaded from: classes.dex */
public final class cns {
    public final int A;
    public final boolean B;
    public final int C;
    public final int D;
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final long a;
    public final int b;
    public final int c;
    public final Optional d;
    public final int e;
    public final chv f;
    public final long g;
    public final Locale h;
    public final Locale i;
    public final int j;
    public final int k;
    public final Locale l;
    public final boolean m;
    public final Locale n;
    public final Locale o;
    public final Locale p;
    public final Locale q;
    public final lgq r;
    public final lgq s;
    public final int t;
    public final cuk u;
    public final int v;
    public final Optional w;
    public final Optional x;
    public final Optional y;
    public final boolean z;

    public cns() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cns) {
            cns cnsVar = (cns) obj;
            if (this.a == cnsVar.a && this.b == cnsVar.b && this.c == cnsVar.c && this.d.equals(cnsVar.d)) {
                int i = this.G;
                int i2 = cnsVar.G;
                if (i != 0) {
                    if (i == i2 && this.e == cnsVar.e && this.f.equals(cnsVar.f) && this.g == cnsVar.g && this.h.equals(cnsVar.h) && this.i.equals(cnsVar.i) && this.j == cnsVar.j && this.k == cnsVar.k && this.l.equals(cnsVar.l) && this.m == cnsVar.m && this.n.equals(cnsVar.n) && this.o.equals(cnsVar.o) && this.p.equals(cnsVar.p) && this.q.equals(cnsVar.q) && hie.T(this.r, cnsVar.r) && hie.T(this.s, cnsVar.s) && this.t == cnsVar.t && this.u.equals(cnsVar.u) && this.v == cnsVar.v && this.w.equals(cnsVar.w) && this.x.equals(cnsVar.x) && this.y.equals(cnsVar.y) && this.z == cnsVar.z && this.A == cnsVar.A && this.B == cnsVar.B && this.C == cnsVar.C && this.D == cnsVar.D) {
                        int i3 = this.H;
                        int i4 = cnsVar.H;
                        if (i3 != 0) {
                            if (i3 == i4 && this.E == cnsVar.E && this.F == cnsVar.F) {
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
        long j = this.a;
        int hashCode = ((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * (-721379959)) ^ this.d.hashCode();
        int i5 = this.G;
        a.J(i5);
        int hashCode2 = (((((hashCode * 1000003) ^ i5) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
        Locale locale = this.h;
        long j2 = this.g;
        int hashCode3 = (((((((((((hashCode2 * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ locale.hashCode()) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j) * 1000003) ^ this.k) * 1000003) ^ this.l.hashCode();
        int i6 = 1237;
        if (true != this.m) {
            i = 1237;
        } else {
            i = 1231;
        }
        int hashCode4 = ((((((((((((((((((((((((((hashCode3 * 1000003) ^ i) * 1000003) ^ this.n.hashCode()) * 1000003) ^ this.o.hashCode()) * 1000003) ^ this.p.hashCode()) * 1000003) ^ this.q.hashCode()) * 1000003) ^ this.r.hashCode()) * 1000003) ^ this.s.hashCode()) * 1000003) ^ this.t) * 1000003) ^ this.u.hashCode()) * 1000003) ^ this.v) * 1000003) ^ this.w.hashCode()) * 1000003) ^ this.x.hashCode()) * 1000003) ^ this.y.hashCode()) * 1000003;
        if (true != this.z) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i7 = (((hashCode4 ^ i2) * 1000003) ^ this.A) * 1000003;
        if (true != this.B) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i8 = this.H;
        a.J(i8);
        int i9 = (((((((i7 ^ i3) * 1000003) ^ this.C) * 1000003) ^ this.D) * 1000003) ^ i8) * 1000003;
        if (true != this.E) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i10 = (i9 ^ i4) * 1000003;
        if (true == this.F) {
            i6 = 1231;
        }
        return i10 ^ i6;
    }

    public final String toString() {
        String str;
        String str2;
        int i = this.G;
        String valueOf = String.valueOf(this.d);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "null";
                } else {
                    str = "NOTIFICATION";
                }
            } else {
                str = "USER";
            }
        } else {
            str = "INTERNAL";
        }
        int i2 = this.e;
        chv chvVar = this.f;
        long j = this.g;
        Locale locale = this.h;
        Locale locale2 = this.i;
        int i3 = this.j;
        int i4 = this.k;
        Locale locale3 = this.l;
        boolean z = this.m;
        Locale locale4 = this.n;
        Locale locale5 = this.o;
        Locale locale6 = this.p;
        Locale locale7 = this.q;
        lgq lgqVar = this.r;
        lgq lgqVar2 = this.s;
        int i5 = this.t;
        cuk cukVar = this.u;
        int i6 = this.v;
        Optional optional = this.w;
        Optional optional2 = this.x;
        String str3 = str;
        Optional optional3 = this.y;
        boolean z2 = this.z;
        int i7 = this.A;
        boolean z3 = this.B;
        int i8 = this.C;
        int i9 = this.D;
        int i10 = this.H;
        String valueOf2 = String.valueOf(chvVar);
        String valueOf3 = String.valueOf(locale);
        String valueOf4 = String.valueOf(locale2);
        String valueOf5 = String.valueOf(locale3);
        String valueOf6 = String.valueOf(locale4);
        String valueOf7 = String.valueOf(locale5);
        String valueOf8 = String.valueOf(locale6);
        String valueOf9 = String.valueOf(locale7);
        String valueOf10 = String.valueOf(lgqVar);
        String valueOf11 = String.valueOf(lgqVar2);
        String valueOf12 = String.valueOf(cukVar);
        String valueOf13 = String.valueOf(optional);
        String valueOf14 = String.valueOf(optional2);
        String valueOf15 = String.valueOf(optional3);
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    str2 = "null";
                } else {
                    str2 = "RESTRICTED";
                }
            } else {
                str2 = "ALLOWED";
            }
        } else {
            str2 = "UNSPECIFIED";
        }
        int i11 = this.c;
        String str4 = str2;
        int i12 = this.b;
        long j2 = this.a;
        boolean z4 = this.E;
        boolean z5 = this.F;
        return "CaptionsSessionLoggingInfo{durationMillis=" + j2 + ", sessionInitialVolumeLevel=" + i12 + ", soundEventsCount=" + i11 + ", songEventsCount=0, packageName=" + valueOf + ", dismissedBy=" + str3 + ", charactersCount=" + i2 + ", audioSource=" + valueOf2 + ", averageAsrLatencyMillis=" + j + ", asrLocaleBeginning=" + valueOf3 + ", asrLocaleEnd=" + valueOf4 + ", numberOfLanguagePickerAccessed=" + i3 + ", numberOfTranslatePickerAccessed=" + i4 + ", devicePrimaryLocale=" + valueOf5 + ", translationTurnedOnDuringTheSession=" + z + ", translationSourceLocaleBeginning=" + valueOf6 + ", translationTargetLocaleBeginning=" + valueOf7 + ", translationSourceLocaleEnd=" + valueOf8 + ", translationTargetLocaleEnd=" + valueOf9 + ", asrDurationPerLocale=" + valueOf10 + ", translationDurationPerLanguagePair=" + valueOf11 + ", interestsModelAsrBiasingVersion=" + i5 + ", interestsModelBiasingStatus=" + valueOf12 + ", numInterestsModelBiasedTermsInTranscription=" + i6 + ", keyboardTogglesCount=" + valueOf13 + ", smartRepliesUsedCount=" + valueOf14 + ", typingMessagesSentCount=" + valueOf15 + ", userOverrideDuringSession=" + z2 + ", languageSwitchCount=" + i7 + ", ecEnabled=" + z3 + ", emotionSegmentCount=" + i8 + ", vocalBurstCount=" + i9 + ", expressiveCaptionSystemLocaleStatus=" + str4 + ", ecIntensityEnabled=" + z4 + ", ecSoundLabelsEnabled=" + z5 + "}";
    }

    public cns(long j, int i, int i2, Optional optional, int i3, int i4, chv chvVar, long j2, Locale locale, Locale locale2, int i5, int i6, Locale locale3, boolean z, Locale locale4, Locale locale5, Locale locale6, Locale locale7, lgq lgqVar, lgq lgqVar2, int i7, cuk cukVar, int i8, Optional optional2, Optional optional3, Optional optional4, boolean z2, int i9, boolean z3, int i10, int i11, int i12, boolean z4, boolean z5) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = optional;
        this.G = i3;
        this.e = i4;
        this.f = chvVar;
        this.g = j2;
        this.h = locale;
        this.i = locale2;
        this.j = i5;
        this.k = i6;
        this.l = locale3;
        this.m = z;
        this.n = locale4;
        this.o = locale5;
        this.p = locale6;
        this.q = locale7;
        this.r = lgqVar;
        this.s = lgqVar2;
        this.t = i7;
        this.u = cukVar;
        this.v = i8;
        this.w = optional2;
        this.x = optional3;
        this.y = optional4;
        this.z = z2;
        this.A = i9;
        this.B = z3;
        this.C = i10;
        this.D = i11;
        this.H = i12;
        this.E = z4;
        this.F = z5;
    }
}
