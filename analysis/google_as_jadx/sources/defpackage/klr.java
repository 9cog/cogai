package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: klr  reason: default package */
/* loaded from: classes.dex */
final class klr extends Property {
    public klr(Class cls) {
        super(cls, "completeEndFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        int[] iArr = kls.a;
        return Float.valueOf(((kls) obj).h);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        float floatValue = ((Float) obj2).floatValue();
        int[] iArr = kls.a;
        ((kls) obj).h = floatValue;
    }
}
