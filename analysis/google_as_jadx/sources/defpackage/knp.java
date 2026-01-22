package defpackage;
/* compiled from: PG */
/* renamed from: knp  reason: default package */
/* loaded from: classes.dex */
public final class knp extends knj {
    public knp() {
        super(null);
    }

    @Override // defpackage.knj
    public final void a(knz knzVar, float f, float f2) {
        float f3 = f2 * f;
        knzVar.f(f3, 180.0f, 90.0f);
        float f4 = f3 + f3;
        knv knvVar = new knv(0.0f, 0.0f, f4, f4);
        knvVar.e = 180.0f;
        knvVar.f = 90.0f;
        knzVar.f.add(knvVar);
        knzVar.b(new kny(), 180.0f, 270.0f);
        float f5 = f4 + 0.0f;
        float f6 = f5 / 2.0f;
        float f7 = f5 * 0.5f;
        knzVar.b = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f7;
        knzVar.c = f7 + (f6 * ((float) Math.sin(Math.toRadians(270.0d))));
    }
}
