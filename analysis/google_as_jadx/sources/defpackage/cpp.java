package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cpp  reason: default package */
/* loaded from: classes.dex */
public final class cpp {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final cps f;
    public final boolean g;
    public final Optional h;
    public final boolean i;
    public final cpo j;

    public cpp() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cpp) {
            cpp cppVar = (cpp) obj;
            if (this.a == cppVar.a && this.b == cppVar.b && this.c == cppVar.c && this.d == cppVar.d && this.e == cppVar.e && this.f.equals(cppVar.f) && this.g == cppVar.g && this.h.equals(cppVar.h) && this.i == cppVar.i && this.j.equals(cppVar.j)) {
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
        int i7 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.b) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i8 = i ^ 1000003;
        if (true != this.c) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i9 = ((((i8 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true != this.d) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i10 = (i9 ^ i4) * 1000003;
        if (true != this.e) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int hashCode = (((i10 ^ i5) * 1000003) ^ this.f.hashCode()) * 1000003;
        if (true != this.g) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int hashCode2 = (((hashCode ^ i6) * 1000003) ^ this.h.hashCode()) * 1000003;
        if (true == this.i) {
            i7 = 1231;
        }
        return this.j.hashCode() ^ ((hashCode2 ^ i7) * 1000003);
    }

    public final String toString() {
        cpo cpoVar = this.j;
        Optional optional = this.h;
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(optional);
        String valueOf3 = String.valueOf(cpoVar);
        return "CaptionsMultiprocessPreferences{hideProfanity=" + this.a + ", showSoundLabels=" + this.b + ", isLangIdEnabled=" + this.c + ", showEcEffects=" + this.d + ", showEmotionalIntensity=" + this.e + ", enableCallCaptionsState=" + valueOf + ", enableTypedInputForCalls=" + this.g + ", preferredTtsVoice=" + valueOf2 + ", didUseCallCaptionsBefore=" + this.i + ", lastConfirmationDialogChoice=" + valueOf3 + "}";
    }

    public cpp(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, cps cpsVar, boolean z6, Optional optional, boolean z7, cpo cpoVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = cpsVar;
        this.g = z6;
        this.h = optional;
        this.i = z7;
        this.j = cpoVar;
    }
}
