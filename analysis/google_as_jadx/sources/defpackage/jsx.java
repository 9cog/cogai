package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jsx  reason: default package */
/* loaded from: classes.dex */
public final class jsx {
    public final Optional a;
    public final int b;
    public final int c;
    private final Optional d;
    private final int e;
    private final boolean f;

    public jsx() {
        throw null;
    }

    public static jsw a() {
        jsw jswVar = new jsw(null);
        jswVar.h(Optional.empty());
        jswVar.e(Optional.empty());
        jswVar.g(16000);
        jswVar.c(1);
        jswVar.d(2);
        jswVar.f(true);
        jswVar.a = (byte) (jswVar.a | 16);
        return jswVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jsx) {
            jsx jsxVar = (jsx) obj;
            if (this.d.equals(jsxVar.d) && this.a.equals(jsxVar.a) && this.b == jsxVar.b && this.c == jsxVar.c && this.e == jsxVar.e && this.f == jsxVar.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((this.d.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
        if (true != this.f) {
            i = 1237;
        } else {
            i = 1231;
        }
        return ((((this.e ^ (((((hashCode * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003)) * 1000003) ^ i) * 1000003) ^ 1237;
    }

    public final String toString() {
        Optional optional = this.a;
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(optional);
        return "AudioSourceParams{uri=" + valueOf + ", fileDescriptor=" + valueOf2 + ", samplingRate=" + this.b + ", channelCount=" + this.c + ", encoding=" + this.e + ", isFromMic=" + this.f + ", enableFastTranscription=false}";
    }

    public jsx(Optional optional, Optional optional2, int i, int i2, int i3, boolean z) {
        this.d = optional;
        this.a = optional2;
        this.b = i;
        this.c = i2;
        this.e = i3;
        this.f = z;
    }
}
