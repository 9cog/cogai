package defpackage;

import android.support.v7.widget.SwitchCompat;
import android.util.Property;
/* compiled from: PG */
/* renamed from: lx  reason: default package */
/* loaded from: classes.dex */
public final class lx extends Property {
    public lx(Class cls) {
        super(cls, "thumbPos");
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return Float.valueOf(((SwitchCompat) obj).j);
    }

    @Override // android.util.Property
    public final /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        ((SwitchCompat) obj).h(((Float) obj2).floatValue());
    }
}
