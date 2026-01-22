package defpackage;
/* compiled from: PG */
/* renamed from: htm  reason: default package */
/* loaded from: classes.dex */
public final class htm {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final kzi f;
    public final kzi g;
    public final htj h;
    public final int i;
    public final int j;
    private final pj k;
    private final float l;

    public htm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof htm) {
            htm htmVar = (htm) obj;
            if (this.a == htmVar.a && this.b == htmVar.b && this.c == htmVar.c && this.d == htmVar.d && this.e == htmVar.e && this.f.equals(htmVar.f) && this.g.equals(htmVar.g) && this.h.equals(htmVar.h) && this.k.equals(htmVar.k)) {
                if (Float.floatToIntBits(this.l) == Float.floatToIntBits(htmVar.l)) {
                    int i = this.j;
                    int i2 = htmVar.j;
                    if (i != 0) {
                        if (i2 == 1 && this.i == htmVar.i) {
                            return true;
                        }
                    } else {
                        throw null;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        long j2 = this.a;
        int hashCode = ((((((((((((((((((int) (j ^ (j >>> 32))) ^ ((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ 1237) * 1000003)) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ 2040732332) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.k.hashCode()) * 1000003) ^ Float.floatToIntBits(this.l);
        a.J(this.j);
        return this.i ^ (((((hashCode * 1000003) ^ 1237) * 1000003) ^ 1) * 1000003);
    }

    public final String toString() {
        String str;
        int i = this.j;
        pj pjVar = this.k;
        htj htjVar = this.h;
        kzi kziVar = this.g;
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(kziVar);
        String valueOf3 = String.valueOf(htjVar);
        String valueOf4 = String.valueOf(pjVar);
        if (i != 1) {
            str = "null";
        } else {
            str = "RGB_BITMAP";
        }
        float f = this.l;
        int i2 = this.e;
        int i3 = this.d;
        int i4 = this.c;
        long j = this.b;
        long j2 = this.a;
        int i5 = this.i;
        return "Options{intervalMillis=" + j2 + ", faceDetectionEnabled=false, exposureNanoSec=" + j + ", sensorISO=" + i4 + ", imageWidth=" + i3 + ", imageHeight=" + i2 + ", autoExposureFpsRange=" + valueOf + ", streamUseCase=" + valueOf2 + ", cameraType=" + valueOf3 + ", cameraSelector=" + valueOf4 + ", zoomLevel=" + f + ", videoStabilization=false, outputFormat=" + str + ", oomOffset=" + i5 + "}";
    }

    public htm(long j, long j2, int i, int i2, int i3, kzi kziVar, kzi kziVar2, htj htjVar, pj pjVar, float f, int i4) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = kziVar;
        this.g = kziVar2;
        this.h = htjVar;
        this.k = pjVar;
        this.l = f;
        this.j = 1;
        this.i = i4;
    }
}
