package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: kmn  reason: default package */
/* loaded from: classes.dex */
final class kmn extends Property {
    public kmn(Class cls) {
        super(cls, "animationFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        int i = kmo.f;
        return Float.valueOf(((kmo) obj).e);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        kmo kmoVar = (kmo) obj;
        float floatValue = ((Float) obj2).floatValue();
        kmoVar.e = floatValue;
        ((kmh) kmoVar.k.get(0)).a = 0.0f;
        aaj aajVar = kmoVar.a;
        float f = kmo.f((int) (floatValue * 333.0f), 0, 667);
        float interpolation = aajVar.getInterpolation(f);
        ((kmh) kmoVar.k.get(1)).a = interpolation;
        ((kmh) kmoVar.k.get(0)).b = interpolation;
        float interpolation2 = kmoVar.a.getInterpolation(f + 0.49925038f);
        ((kmh) kmoVar.k.get(2)).a = interpolation2;
        ((kmh) kmoVar.k.get(1)).b = interpolation2;
        ((kmh) kmoVar.k.get(2)).b = 1.0f;
        if (kmoVar.d && ((kmh) kmoVar.k.get(1)).b < 1.0f) {
            ((kmh) kmoVar.k.get(2)).c = ((kmh) kmoVar.k.get(1)).c;
            ((kmh) kmoVar.k.get(1)).c = ((kmh) kmoVar.k.get(0)).c;
            ((kmh) kmoVar.k.get(0)).c = kmoVar.b.c[kmoVar.c];
            kmoVar.d = false;
        }
        kmoVar.j.invalidateSelf();
    }
}
