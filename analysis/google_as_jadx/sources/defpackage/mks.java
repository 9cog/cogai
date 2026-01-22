package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: mks  reason: default package */
/* loaded from: classes.dex */
public final class mks {
    public final Locale a;
    public final float b;

    public mks() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mks) {
            mks mksVar = (mks) obj;
            if (this.a.equals(mksVar.a)) {
                if (Float.floatToIntBits(this.b) == Float.floatToIntBits(mksVar.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "LocaleConfidence{locale=" + obj + ", confidence=" + this.b + "}";
    }

    public mks(Locale locale, float f) {
        this.a = locale;
        this.b = f;
    }
}
