package defpackage;
/* compiled from: PG */
/* renamed from: bfb  reason: default package */
/* loaded from: classes.dex */
public final class bfb implements bfi {
    public static final bfb a = new bfb();

    private bfb() {
    }

    @Override // defpackage.bfi
    public final /* bridge */ /* synthetic */ Object a(bfl bflVar, float f) {
        boolean z = true;
        if (bflVar.p() != 1) {
            z = false;
        }
        if (z) {
            bflVar.g();
        }
        float a2 = (float) bflVar.a();
        float a3 = (float) bflVar.a();
        while (bflVar.n()) {
            bflVar.m();
        }
        if (z) {
            bflVar.i();
        }
        return new bgb((a2 / 100.0f) * f, (a3 / 100.0f) * f);
    }
}
