package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: anr  reason: default package */
/* loaded from: classes.dex */
public final class anr implements anp {
    final /* synthetic */ ans a;

    public anr(ans ansVar) {
        this.a = ansVar;
    }

    @Override // defpackage.anp
    public final void b() {
        Iterator it = this.a.c.iterator();
        if (!it.hasNext()) {
            return;
        }
        xf xfVar = (xf) it.next();
        throw null;
    }

    @Override // defpackage.anp
    public final void a() {
    }
}
