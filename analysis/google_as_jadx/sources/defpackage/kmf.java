package defpackage;

import android.util.Property;
/* compiled from: PG */
/* renamed from: kmf  reason: default package */
/* loaded from: classes.dex */
final class kmf extends Property {
    public kmf(Class cls) {
        super(cls, "growFraction");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return Float.valueOf(((kmg) obj).h());
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        ((kmg) obj).j(((Float) obj2).floatValue());
    }
}
