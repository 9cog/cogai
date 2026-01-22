package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
/* compiled from: PG */
/* renamed from: nro  reason: default package */
/* loaded from: classes.dex */
public abstract class nro {
    public final Set b = Collections.newSetFromMap(new IdentityHashMap());

    protected abstract void a();

    protected abstract void b();

    public final void c(Object obj, boolean z) {
        int size = this.b.size();
        if (z) {
            this.b.add(obj);
            if (size == 0) {
                a();
            }
        } else if (this.b.remove(obj) && size == 1) {
            b();
        }
    }
}
