package defpackage;
/* compiled from: PG */
/* renamed from: jtu  reason: default package */
/* loaded from: classes.dex */
public final class jtu {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    private final boolean e;
    private final boolean f;
    private final int g;
    private final int h;

    public jtu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jtu) {
            jtu jtuVar = (jtu) obj;
            if (this.a == jtuVar.a && this.b.equals(jtuVar.b) && this.c.equals(jtuVar.c)) {
                int i = this.g;
                int i2 = jtuVar.g;
                if (i != 0) {
                    if (i == i2 && this.e == jtuVar.e && this.d == jtuVar.d) {
                        int i3 = this.h;
                        int i4 = jtuVar.h;
                        if (i3 != 0) {
                            if (i3 == i4 && this.f == jtuVar.f) {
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
        int hashCode = ((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        int i3 = this.g;
        a.Q(i3);
        int i4 = this.h;
        a.Q(i4);
        int i5 = 1231;
        if (true != this.f) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.d) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        if (true != this.e) {
            i5 = 1237;
        }
        return (((((((((((hashCode * 1000003) ^ i3) * 1000003) ^ i5) * 1000003) ^ i2) * 1000003) ^ 1237) * 1000003) ^ i4) * 1000003) ^ i;
    }

    public final String toString() {
        String str;
        int i = this.g;
        String str2 = "null";
        if (i == 0) {
            str = "null";
        } else {
            str = jro.d(i);
        }
        int i2 = this.h;
        if (i2 != 0) {
            str2 = jro.i(i2);
        }
        return "RecognitionStartConfig{callingUid=" + this.a + ", callingPackageName=" + this.b + ", locale=" + this.c + ", recognizerMode=" + str + ", isExternalAudioSource=" + this.e + ", isSmartDictation=" + this.d + ", enableIncognitoMode=false, clientType=" + str2 + ", preferOffline=" + this.f + "}";
    }

    public jtu(int i, String str, String str2, int i2, boolean z, boolean z2, int i3, boolean z3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.g = i2;
        this.e = z;
        this.d = z2;
        this.h = i3;
        this.f = z3;
    }
}
