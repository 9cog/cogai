package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: kmr  reason: default package */
/* loaded from: classes.dex */
final class kmr extends Property {
    public kmr(Class cls) {
        super(cls, "animationFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        int[] iArr = kms.a;
        return Float.valueOf(((kms) obj).g);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        kms kmsVar = (kms) obj;
        float floatValue = ((Float) obj2).floatValue();
        kmsVar.g = floatValue;
        float f = floatValue * 1800.0f;
        for (int i = 0; i < kmsVar.k.size(); i++) {
            int i2 = (int) f;
            kmh kmhVar = (kmh) kmsVar.k.get(i);
            int i3 = i + i;
            kmhVar.a = ta.C(kmsVar.c[i3].getInterpolation(kms.f(i2, kms.b[i3], kms.a[i3])), 0.0f, 1.0f);
            int i4 = i3 + 1;
            kmhVar.b = ta.C(kmsVar.c[i4].getInterpolation(kms.f(i2, kms.b[i4], kms.a[i4])), 0.0f, 1.0f);
        }
        if (kmsVar.f) {
            for (kmh kmhVar2 : kmsVar.k) {
                kmhVar2.c = kmsVar.d.c[kmsVar.e];
            }
            kmsVar.f = false;
        }
        kmsVar.j.invalidateSelf();
    }
}
