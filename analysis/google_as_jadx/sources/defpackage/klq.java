package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: klq  reason: default package */
/* loaded from: classes.dex */
final class klq extends Property {
    public klq(Class cls) {
        super(cls, "animationFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        int[] iArr = kls.a;
        return Float.valueOf(((kls) obj).g);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        int i;
        kls klsVar = (kls) obj;
        float floatValue = ((Float) obj2).floatValue();
        klsVar.g = floatValue;
        float f = floatValue * 5400.0f;
        kmh kmhVar = (kmh) klsVar.k.get(0);
        float f2 = klsVar.g * 1520.0f;
        kmhVar.a = (-20.0f) + f2;
        kmhVar.b = f2;
        int i2 = 0;
        while (true) {
            i = (int) f;
            if (i2 >= 4) {
                break;
            }
            kmhVar.b += klsVar.d.getInterpolation(kls.f(i, kls.a[i2], 667)) * 250.0f;
            kmhVar.a += klsVar.d.getInterpolation(kls.f(i, kls.b[i2], 667)) * 250.0f;
            i2++;
        }
        float f3 = kmhVar.a;
        float f4 = kmhVar.b;
        float f5 = f3 + ((f4 - f3) * klsVar.h);
        kmhVar.a = f5;
        kmhVar.a = f5 / 360.0f;
        kmhVar.b = f4 / 360.0f;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            float f6 = kls.f(i, kls.c[i3], 333);
            if (f6 > 0.0f && f6 < 1.0f) {
                int i4 = i3 + klsVar.f;
                int[] iArr = klsVar.e.c;
                int length = iArr.length;
                int i5 = i4 % length;
                ((kmh) klsVar.k.get(0)).c = khg.a(klsVar.d.getInterpolation(f6), Integer.valueOf(iArr[i5]), Integer.valueOf(iArr[(i5 + 1) % length])).intValue();
                break;
            }
            i3++;
        }
        klsVar.j.invalidateSelf();
    }
}
