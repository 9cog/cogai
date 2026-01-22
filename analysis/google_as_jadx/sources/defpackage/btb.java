package defpackage;
/* compiled from: PG */
/* renamed from: btb  reason: default package */
/* loaded from: classes.dex */
final class btb {
    public static final lph a = fkz.a;
    public final double b;
    public boolean c;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public double g = 0.0d;

    public btb(float f) {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/attention/sensors/impl/InHandsMotionDetector", "<init>", 29, "InHandsMotionDetector.java")).v("Created InHandsMotionDetector with threshold: %s mss", Float.valueOf(f));
        this.b = Math.pow(f, 2.0d);
    }

    public final void a(float[] fArr) {
        this.d = fArr[0];
        this.e = fArr[1];
        this.f = fArr[2];
    }
}
