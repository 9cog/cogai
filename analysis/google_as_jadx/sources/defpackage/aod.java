package defpackage;
/* compiled from: PG */
/* renamed from: aod  reason: default package */
/* loaded from: classes.dex */
public final class aod extends ogp implements oft {
    final /* synthetic */ float a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aod(float f) {
        super(1);
        this.a = f;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ((Number) obj).floatValue();
        double d = this.a;
        boolean z = false;
        if (d >= 0.0d && d <= 1.0d && !obr.aX(new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)}, Float.valueOf(this.a))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
