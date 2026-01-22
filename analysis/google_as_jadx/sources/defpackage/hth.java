package defpackage;

import android.graphics.Bitmap;
/* compiled from: PG */
/* renamed from: hth  reason: default package */
/* loaded from: classes.dex */
public final class hth {
    public final Bitmap a;
    private final htk b;
    private final long c;
    private final gsc d;

    public hth() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hth) {
            hth hthVar = (hth) obj;
            Bitmap bitmap = this.a;
            if (bitmap != null ? bitmap.equals(hthVar.a) : hthVar.a == null) {
                gsc gscVar = this.d;
                if (gscVar != null ? gscVar.equals(hthVar.d) : hthVar.d == null) {
                    htk htkVar = this.b;
                    if (htkVar != null ? htkVar.equals(hthVar.b) : hthVar.b == null) {
                        if (this.c == hthVar.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        Bitmap bitmap = this.a;
        int i = 0;
        if (bitmap == null) {
            hashCode = 0;
        } else {
            hashCode = bitmap.hashCode();
        }
        gsc gscVar = this.d;
        if (gscVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = gscVar.hashCode();
        }
        int i2 = hashCode ^ 1000003;
        htk htkVar = this.b;
        if (htkVar != null) {
            i = htkVar.hashCode();
        }
        long j = this.c;
        return ((int) (j ^ (j >>> 32))) ^ (((((i2 * 1000003) ^ hashCode2) * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        htk htkVar = this.b;
        gsc gscVar = this.d;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(gscVar);
        String valueOf3 = String.valueOf(htkVar);
        return "CameraFrame{bitmap=" + valueOf + ", faceProxy=" + valueOf2 + ", grayscaleBuffer=" + valueOf3 + ", timestampMillis=" + this.c + "}";
    }

    public hth(Bitmap bitmap, gsc gscVar, htk htkVar, long j) {
        this.a = bitmap;
        this.d = gscVar;
        this.b = htkVar;
        this.c = j;
    }
}
