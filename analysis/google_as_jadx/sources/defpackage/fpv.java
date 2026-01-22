package defpackage;

import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: fpv  reason: default package */
/* loaded from: classes.dex */
public class fpv {
    public final String a;
    public final Rect b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public fpv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fpv) {
            fpv fpvVar = (fpv) obj;
            if (this.a.equals(fpvVar.a) && this.b.equals(fpvVar.b) && this.c == fpvVar.c && this.d == fpvVar.d && this.e == fpvVar.e && this.f == fpvVar.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003);
    }

    public String toString() {
        String obj = this.b.toString();
        return "Block{text=" + this.a + ", rect=" + obj + ", beginChar=" + this.c + ", endChar=" + this.d + ", lineId=" + this.e + ", groupIndex=" + this.f + "}";
    }

    public fpv(String str, Rect rect, int i, int i2, int i3, int i4) {
        if (str == null) {
            throw new NullPointerException("Null text");
        }
        this.a = str;
        this.b = rect;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }
}
