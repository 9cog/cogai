package defpackage;

import java.util.Collection;
import java.util.HashSet;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ntf  reason: default package */
/* loaded from: classes.dex */
public final class ntf {
    final Object a = new Object();
    Collection b = new HashSet();
    nkf c;
    final /* synthetic */ ntg d;

    public ntf(ntg ntgVar) {
        this.d = ntgVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(nkf nkfVar) {
        synchronized (this.a) {
            if (this.c != null) {
                return;
            }
            this.c = nkfVar;
            boolean isEmpty = this.b.isEmpty();
            if (isEmpty) {
                this.d.x.o(nkfVar);
            }
        }
    }
}
