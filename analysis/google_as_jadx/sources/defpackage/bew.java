package defpackage;

import android.graphics.PointF;
/* compiled from: PG */
/* renamed from: bew  reason: default package */
/* loaded from: classes.dex */
public final class bew implements bfi {
    public static final bew a = new bew();

    private bew() {
    }

    @Override // defpackage.bfi
    public final /* bridge */ /* synthetic */ Object a(bfl bflVar, float f) {
        int p = bflVar.p();
        if (p == 1) {
            return bep.c(bflVar, f);
        }
        if (p == 3) {
            return bep.c(bflVar, f);
        }
        if (p == 7) {
            PointF pointF = new PointF(((float) bflVar.a()) * f, ((float) bflVar.a()) * f);
            while (bflVar.n()) {
                bflVar.m();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(a.n(p)));
    }
}
