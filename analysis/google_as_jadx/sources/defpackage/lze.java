package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: lze  reason: default package */
/* loaded from: classes.dex */
public final class lze extends lyw {
    private List b;

    public lze(lgh lghVar, boolean z) {
        super(lghVar, z, true);
        List Q;
        if (lghVar.isEmpty()) {
            Q = Collections.emptyList();
        } else {
            Q = hie.Q(lghVar.size());
        }
        for (int i = 0; i < lghVar.size(); i++) {
            Q.add(null);
        }
        this.b = Q;
        q();
    }

    @Override // defpackage.lyw
    public final void f(int i, Object obj) {
        List list = this.b;
        if (list != null) {
            list.set(i, new nzl(obj));
        }
    }

    @Override // defpackage.lyw
    public final void h() {
        Object obj;
        List<nzl> list = this.b;
        if (list != null) {
            ArrayList Q = hie.Q(list.size());
            for (nzl nzlVar : list) {
                if (nzlVar != null) {
                    obj = nzlVar.a;
                } else {
                    obj = null;
                }
                Q.add(obj);
            }
            d(DesugarCollections.unmodifiableList(Q));
        }
    }

    @Override // defpackage.lyw
    public final void s(lyv lyvVar) {
        super.s(lyvVar);
        this.b = null;
    }
}
