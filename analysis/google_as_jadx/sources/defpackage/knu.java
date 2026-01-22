package defpackage;
/* compiled from: PG */
/* renamed from: knu  reason: default package */
/* loaded from: classes.dex */
final class knu extends kny {
    private final knw a;
    private final float b;
    private final float c;

    public knu(knw knwVar, float f, float f2) {
        this.a = knwVar;
        this.b = f;
        this.c = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float a() {
        knw knwVar = this.a;
        return (float) Math.toDegrees(Math.atan((knwVar.b - this.c) / (knwVar.a - this.b)));
    }
}
