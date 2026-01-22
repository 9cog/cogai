package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: klv  reason: default package */
/* loaded from: classes.dex */
final class klv extends Property {
    public klv(Class cls) {
        super(cls, "animationFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        int[] iArr = klx.a;
        return Float.valueOf(((klx) obj).f);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        int i;
        klx klxVar = (klx) obj;
        float floatValue = ((Float) obj2).floatValue();
        klxVar.f = floatValue;
        float f = floatValue * 6000.0f;
        kmh kmhVar = (kmh) klxVar.k.get(0);
        float f2 = klxVar.f * 1080.0f;
        int[] iArr = klx.a;
        int length = iArr.length;
        int i2 = 0;
        float f3 = 0.0f;
        while (true) {
            i = (int) f;
            if (i2 >= 4) {
                break;
            }
            f3 += klxVar.c.getInterpolation(klx.f(i, iArr[i2], 500)) * 90.0f;
            i2++;
        }
        kmhVar.g = f2 + f3;
        float interpolation = klxVar.c.getInterpolation(klx.f(i, 0, 3000)) - klxVar.c.getInterpolation(klx.f(i, 3000, 3000));
        kmhVar.a = 0.0f;
        float[] fArr = klx.b;
        float m = kjt.m(fArr[0], fArr[1], interpolation);
        kmhVar.b = m;
        float f4 = klxVar.g;
        if (f4 > 0.0f) {
            kmhVar.b = m * (1.0f - f4);
        }
        int i3 = 0;
        while (true) {
            int[] iArr2 = klx.a;
            int length2 = iArr2.length;
            if (i3 >= 4) {
                break;
            }
            float f5 = klx.f(i, iArr2[i3], 100);
            if (f5 >= 0.0f && f5 <= 1.0f) {
                int i4 = i3 + klxVar.e;
                int[] iArr3 = klxVar.d.c;
                int length3 = iArr3.length;
                int i5 = i4 % length3;
                ((kmh) klxVar.k.get(0)).c = khg.a(klxVar.c.getInterpolation(f5), Integer.valueOf(iArr3[i5]), Integer.valueOf(iArr3[(i5 + 1) % length3])).intValue();
                break;
            }
            i3++;
        }
        klxVar.j.invalidateSelf();
    }
}
