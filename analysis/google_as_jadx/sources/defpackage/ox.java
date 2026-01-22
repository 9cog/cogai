package defpackage;

import java.util.HashMap;
/* compiled from: PG */
/* renamed from: ox  reason: default package */
/* loaded from: classes.dex */
public final class ox extends pe {
    public final HashMap a = new HashMap();

    @Override // defpackage.pe
    public final pa a(Object obj) {
        return (pa) this.a.get(obj);
    }

    @Override // defpackage.pe
    public final Object b(Object obj) {
        Object b = super.b(obj);
        this.a.remove(obj);
        return b;
    }

    public final boolean c(Object obj) {
        return this.a.containsKey(obj);
    }
}
