package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dzc  reason: default package */
/* loaded from: classes.dex */
public final class dzc {
    public final Locale a;
    public final man b;
    public final lhz c;
    public final Optional d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public dzc() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dzc) {
            dzc dzcVar = (dzc) obj;
            if (this.a.equals(dzcVar.a) && this.b.equals(dzcVar.b) && this.c.equals(dzcVar.c) && this.d.equals(dzcVar.d) && this.e == dzcVar.e && this.f == dzcVar.f && this.g == dzcVar.g && this.h == dzcVar.h && this.i == dzcVar.i) {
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
        int hashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        int i5 = 1237;
        if (true != this.e) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i6 = ((hashCode * 1000003) ^ i) * 1000003;
        if (true != this.f) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i7 = (i6 ^ i2) * 1000003;
        if (true != this.g) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i8 = (i7 ^ i3) * 1000003;
        if (true != this.h) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i9 = (i8 ^ i4) * 1000003;
        if (true == this.i) {
            i5 = 1231;
        }
        return i9 ^ i5;
    }

    public final String toString() {
        Optional optional = this.d;
        lhz lhzVar = this.c;
        man manVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(manVar);
        String valueOf3 = String.valueOf(lhzVar);
        String valueOf4 = String.valueOf(optional);
        return "SodaCoreConfigParams{initialLocale=" + valueOf + ", availableOnDeviceLangIdLocalesAsync=" + valueOf2 + ", allowedLangIdLocales=" + valueOf3 + ", asrBiasingInfo=" + valueOf4 + ", shouldEnableProfanityMask=" + this.e + ", shouldEnableLangId=" + this.f + ", shouldEnableDomainBiasing=" + this.g + ", shouldEnablePunctuation=" + this.h + ", shouldEnableWordTiming=" + this.i + "}";
    }

    public dzc(Locale locale, man manVar, lhz lhzVar, Optional optional, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = locale;
        this.b = manVar;
        this.c = lhzVar;
        this.d = optional;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
    }
}
