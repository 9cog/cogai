package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jfm  reason: default package */
/* loaded from: classes.dex */
public final class jfm implements jfj {
    private final ojc a = new ojc(odd.a, ojd.a);

    private final jfn e(Class cls) {
        Object obj = ((Map) this.a.a).get(cls);
        if (obj instanceof jfn) {
            return (jfn) obj;
        }
        return null;
    }

    @Override // defpackage.jfj
    public final int a() {
        Collection values = ((Map) this.a.a).values();
        ArrayList arrayList = new ArrayList(obr.aC(values));
        Iterator it = values.iterator();
        if (!it.hasNext()) {
            return obr.ae(arrayList);
        }
        jfn jfnVar = (jfn) it.next();
        throw null;
    }

    @Override // defpackage.jfj
    public final void b() {
        Iterator it = ((Map) this.a.a).values().iterator();
        if (!it.hasNext()) {
            return;
        }
        jfn jfnVar = (jfn) it.next();
        throw null;
    }

    @Override // defpackage.jfj
    public final void c(Class cls) {
        ogo.e(cls, "cls");
        if (e(cls) == null) {
            return;
        }
        throw null;
    }

    @Override // defpackage.jfj
    public final void d(Class cls) {
        ogo.e(cls, "cls");
        if (e(cls) == null) {
            return;
        }
        throw null;
    }
}
