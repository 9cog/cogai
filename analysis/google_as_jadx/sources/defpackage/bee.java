package defpackage;

import android.graphics.Color;
/* compiled from: PG */
/* renamed from: bee  reason: default package */
/* loaded from: classes.dex */
public final class bee implements bfi {
    public static final bee a = new bee();

    private bee() {
    }

    @Override // defpackage.bfi
    public final /* bridge */ /* synthetic */ Object a(bfl bflVar, float f) {
        double d;
        boolean z = true;
        if (bflVar.p() != 1) {
            z = false;
        }
        if (z) {
            bflVar.g();
        }
        double a2 = bflVar.a();
        double a3 = bflVar.a();
        double a4 = bflVar.a();
        if (bflVar.p() == 7) {
            d = bflVar.a();
        } else {
            d = 1.0d;
        }
        if (z) {
            bflVar.i();
        }
        if (a2 <= 1.0d && a3 <= 1.0d && a4 <= 1.0d) {
            a2 *= 255.0d;
            a3 *= 255.0d;
            a4 *= 255.0d;
            if (d <= 1.0d) {
                d *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) d, (int) a2, (int) a3, (int) a4));
    }
}
