package defpackage;
/* compiled from: PG */
/* renamed from: kni  reason: default package */
/* loaded from: classes.dex */
public final class kni extends knj {
    public kni() {
        super(null);
    }

    @Override // defpackage.knj
    public final void a(knz knzVar, float f, float f2) {
        float f3 = f2 * f;
        knzVar.f(f3, 180.0f, 90.0f);
        double d = f3;
        knzVar.d((float) (Math.sin(Math.toRadians(90.0d)) * d), (float) (Math.sin(Math.toRadians(0.0d)) * d));
    }
}
