package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: can  reason: default package */
/* loaded from: classes.dex */
public final class can {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public static final mjx g = mjx.g("\\s+");
    public static final Set a = obr.aW(new String[]{"zh", "jp", "hi", "ru", "vi"});

    public can(int i, int i2, int i3, int i4, int i5) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof can)) {
            return false;
        }
        can canVar = (can) obj;
        if (this.b == canVar.b && this.c == canVar.c && this.d == canVar.d && this.e == canVar.e && this.f == canVar.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f;
    }

    public final String toString() {
        return "InputContextStatistics(totalLength=" + this.b + ", totalWordNum=" + this.c + ", lastMsgLength=" + this.d + ", lastMsgWordNum=" + this.e + ", msgNum=" + this.f + ")";
    }
}
