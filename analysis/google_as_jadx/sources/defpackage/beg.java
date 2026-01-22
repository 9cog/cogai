package defpackage;

import android.graphics.PointF;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: beg  reason: default package */
/* loaded from: classes.dex */
public final class beg implements bfi {
    public static final beg a = new beg();
    private static final abs b = abs.y("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private beg() {
    }

    @Override // defpackage.bfi
    public final /* synthetic */ Object a(bfl bflVar, float f) {
        bflVar.h();
        String str = null;
        String str2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        boolean z = true;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 3;
            while (bflVar.n()) {
                switch (bflVar.q(b)) {
                    case 0:
                        str = bflVar.f();
                    case 1:
                        str2 = bflVar.f();
                    case 2:
                        f2 = (float) bflVar.a();
                    case 3:
                        int b2 = bflVar.b();
                        if (b2 <= 2 && b2 >= 0) {
                            i4 = a.y()[b2];
                        }
                        break;
                    case 4:
                        i = bflVar.b();
                    case Barcode.PRODUCT /* 5 */:
                        f3 = (float) bflVar.a();
                    case Barcode.SMS /* 6 */:
                        f4 = (float) bflVar.a();
                    case Barcode.TEXT /* 7 */:
                        i2 = bep.b(bflVar);
                    case 8:
                        i3 = bep.b(bflVar);
                    case Barcode.WIFI /* 9 */:
                        f5 = (float) bflVar.a();
                    case Barcode.GEO /* 10 */:
                        z = bflVar.o();
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        bflVar.g();
                        PointF pointF3 = new PointF(((float) bflVar.a()) * f, ((float) bflVar.a()) * f);
                        bflVar.i();
                        pointF = pointF3;
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        bflVar.g();
                        PointF pointF4 = new PointF(((float) bflVar.a()) * f, ((float) bflVar.a()) * f);
                        bflVar.i();
                        pointF2 = pointF4;
                    default:
                        bflVar.l();
                        bflVar.m();
                }
            }
            bflVar.j();
            return new bcb(str, str2, f2, i4, i, f3, f4, i2, i3, f5, z, pointF, pointF2);
        }
    }
}
