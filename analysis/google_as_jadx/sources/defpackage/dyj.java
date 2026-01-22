package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: dyj  reason: default package */
/* loaded from: classes.dex */
public final class dyj implements Iterable {
    public final ArrayList a = hie.Q(5);
    public int b;

    public final void a(Object obj) {
        if (this.a.size() < 5) {
            this.a.add(obj);
        } else {
            this.a.set(this.b, obj);
        }
        this.b = (this.b + 1) % 5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new dyi(this);
    }
}
