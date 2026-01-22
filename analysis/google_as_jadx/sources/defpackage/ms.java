package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ms  reason: default package */
/* loaded from: classes.dex */
final class ms implements mu {
    final /* synthetic */ mt a;
    final jjw b;

    public ms(mt mtVar, jjw jjwVar) {
        this.a = mtVar;
        this.b = jjwVar;
    }

    @Override // defpackage.mu
    public final int b(int i) {
        List list = (List) this.a.a.get(i);
        if (list == null) {
            list = new ArrayList();
            this.a.a.put(i, list);
        }
        if (!list.contains(this.b)) {
            list.add(this.b);
        }
        return i;
    }

    @Override // defpackage.mu
    public final int a(int i) {
        return i;
    }
}
