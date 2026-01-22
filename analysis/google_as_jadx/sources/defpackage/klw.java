package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: klw  reason: default package */
/* loaded from: classes.dex */
final class klw extends Property {
    public klw(Class cls) {
        super(cls, "completeEndFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        int[] iArr = klx.a;
        return Float.valueOf(((klx) obj).g);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        float floatValue = ((Float) obj2).floatValue();
        int[] iArr = klx.a;
        ((klx) obj).g = floatValue;
    }
}
