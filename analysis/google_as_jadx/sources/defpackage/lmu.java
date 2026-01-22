package defpackage;

import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lmu  reason: default package */
/* loaded from: classes.dex */
final class lmu extends lct {
    final Iterator a;
    final /* synthetic */ Set b;
    final /* synthetic */ Set c;

    public lmu(Set set, Set set2) {
        this.b = set;
        this.c = set2;
        this.a = set.iterator();
    }

    @Override // defpackage.lct
    protected final Object a() {
        while (this.a.hasNext()) {
            Iterator it = this.a;
            Set set = this.c;
            Object next = it.next();
            if (!set.contains(next)) {
                return next;
            }
        }
        b();
        return null;
    }
}
