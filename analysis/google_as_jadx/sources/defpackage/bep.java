package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bep  reason: default package */
/* loaded from: classes.dex */
final class bep {
    private static final abs a = abs.y("x", "y");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float a(bfl bflVar) {
        int p = bflVar.p();
        int i = p - 1;
        if (i != 0) {
            if (i == 6) {
                return (float) bflVar.a();
            }
            throw new IllegalArgumentException("Unknown value for token of type ".concat(a.n(p)));
        }
        bflVar.g();
        float a2 = (float) bflVar.a();
        while (bflVar.n()) {
            bflVar.m();
        }
        bflVar.i();
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(bfl bflVar) {
        bflVar.g();
        double a2 = bflVar.a() * 255.0d;
        double a3 = bflVar.a() * 255.0d;
        double a4 = bflVar.a() * 255.0d;
        while (bflVar.n()) {
            bflVar.m();
        }
        int i = (int) a3;
        int i2 = (int) a2;
        bflVar.i();
        return Color.argb(255, i2, i, (int) a4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PointF c(bfl bflVar, float f) {
        int p = bflVar.p() - 1;
        if (p != 0) {
            if (p != 2) {
                if (p == 6) {
                    float a2 = (float) bflVar.a();
                    float a3 = (float) bflVar.a();
                    while (bflVar.n()) {
                        bflVar.m();
                    }
                    return new PointF(a2 * f, a3 * f);
                }
                throw new IllegalArgumentException("Unknown point starts with ".concat(a.n(bflVar.p())));
            }
            bflVar.h();
            float f2 = 0.0f;
            float f3 = 0.0f;
            while (bflVar.n()) {
                int q = bflVar.q(a);
                if (q != 0) {
                    if (q != 1) {
                        bflVar.l();
                        bflVar.m();
                    } else {
                        f3 = a(bflVar);
                    }
                } else {
                    f2 = a(bflVar);
                }
            }
            bflVar.j();
            return new PointF(f2 * f, f3 * f);
        }
        bflVar.g();
        float a4 = (float) bflVar.a();
        float a5 = (float) bflVar.a();
        while (bflVar.p() != 2) {
            bflVar.m();
        }
        bflVar.i();
        return new PointF(a4 * f, a5 * f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List d(bfl bflVar, float f) {
        ArrayList arrayList = new ArrayList();
        bflVar.g();
        while (bflVar.p() == 1) {
            bflVar.g();
            arrayList.add(c(bflVar, f));
            bflVar.i();
        }
        bflVar.i();
        return arrayList;
    }
}
