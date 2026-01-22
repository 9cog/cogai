package defpackage;

import java.util.AbstractQueue;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lcm  reason: default package */
/* loaded from: classes.dex */
public final class lcm extends AbstractQueue {
    final lcp a = new lck();

    @Override // java.util.Queue
    /* renamed from: a */
    public final lcp peek() {
        lcp lcpVar = this.a;
        lcp lcpVar2 = ((lck) lcpVar).a;
        if (lcpVar2 == lcpVar) {
            return null;
        }
        return lcpVar2;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        lcp lcpVar = ((lck) this.a).a;
        while (true) {
            lcp lcpVar2 = this.a;
            if (lcpVar != lcpVar2) {
                lcp g = lcpVar.g();
                lco.f(lcpVar);
                lcpVar = g;
            } else {
                lck lckVar = (lck) lcpVar2;
                lckVar.a = lcpVar2;
                lckVar.b = lcpVar2;
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (((lcp) obj).g() != lbs.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        lcp lcpVar = this.a;
        if (((lck) lcpVar).a == lcpVar) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new lcl(this, peek());
    }

    @Override // java.util.Queue
    public final /* bridge */ /* synthetic */ boolean offer(Object obj) {
        lcp lcpVar = (lcp) obj;
        lco.d(lcpVar.i(), lcpVar.g());
        lco.d(((lck) this.a).b, lcpVar);
        lco.d(lcpVar, this.a);
        return true;
    }

    @Override // java.util.Queue
    public final /* bridge */ /* synthetic */ Object poll() {
        lcp lcpVar = this.a;
        lcp lcpVar2 = ((lck) lcpVar).a;
        if (lcpVar2 == lcpVar) {
            return null;
        }
        remove(lcpVar2);
        return lcpVar2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        lcp lcpVar = (lcp) obj;
        lcp i = lcpVar.i();
        lcp g = lcpVar.g();
        lco.d(i, g);
        lco.f(lcpVar);
        if (g != lbs.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = 0;
        for (lcp lcpVar = ((lck) this.a).a; lcpVar != this.a; lcpVar = lcpVar.g()) {
            i++;
        }
        return i;
    }
}
