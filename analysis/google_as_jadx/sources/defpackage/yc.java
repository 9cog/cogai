package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: yc  reason: default package */
/* loaded from: classes.dex */
public final class yc {
    public int a;
    public int b;
    public float c;
    public float d;
    public float h;
    public int i;
    public long e = Long.MIN_VALUE;
    public long g = -1;
    public long f = 0;

    public final float a(long j) {
        long j2 = this.e;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.g;
        if (j3 >= 0 && j >= j3) {
            float f = this.h;
            return (1.0f - f) + (f * ye.a(((float) (j - j3)) / this.i, 0.0f, 1.0f));
        }
        return ye.a(((float) (j - j2)) / this.a, 0.0f, 1.0f) * 0.5f;
    }
}
