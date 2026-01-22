package defpackage;

import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: htk  reason: default package */
/* loaded from: classes.dex */
public final class htk {
    private final ByteBuffer a;
    private final int b;
    private final int c;
    private final int d;

    public htk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof htk) {
            htk htkVar = (htk) obj;
            if (this.a.equals(htkVar.a) && this.b == htkVar.b && this.c == htkVar.c && this.d == htkVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "GrayscaleBuffer{buffer=" + valueOf + ", imageWidth=" + this.b + ", imageHeight=" + this.c + ", rowStride=" + this.d + "}";
    }

    public htk(ByteBuffer byteBuffer, int i, int i2, int i3) {
        this.a = byteBuffer;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
