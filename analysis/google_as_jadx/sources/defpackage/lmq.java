package defpackage;

import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lmq  reason: default package */
/* loaded from: classes.dex */
final class lmq extends lct {
    final Iterator a;
    final Iterator b;
    final /* synthetic */ Set c;
    final /* synthetic */ Set d;

    public lmq(Set set, Set set2) {
        this.c = set;
        this.d = set2;
        this.a = set.iterator();
        this.b = ((lmi) set2).iterator();
    }

    @Override // defpackage.lct
    protected final Object a() {
        if (!this.a.hasNext()) {
            while (this.b.hasNext()) {
                Iterator it = this.b;
                Set set = this.c;
                Object next = it.next();
                if (!set.contains(next)) {
                    return next;
                }
            }
            b();
            return null;
        }
        return this.a.next();
    }
}
