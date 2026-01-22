package defpackage;

import java.util.AbstractQueue;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: laz  reason: default package */
/* loaded from: classes.dex */
public final class laz extends AbstractQueue {
    final lcp a = new lax();

    @Override // java.util.Queue
    /* renamed from: a */
    public final lcp peek() {
        lcp lcpVar = this.a;
        lcp lcpVar2 = ((lax) lcpVar).a;
        if (lcpVar2 == lcpVar) {
            return null;
        }
        return lcpVar2;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        lcp lcpVar = ((lax) this.a).a;
        while (true) {
            lcp lcpVar2 = this.a;
            if (lcpVar != lcpVar2) {
                lcp f = lcpVar.f();
                lco.e(lcpVar);
                lcpVar = f;
            } else {
                lax laxVar = (lax) lcpVar2;
                laxVar.a = lcpVar2;
                laxVar.b = lcpVar2;
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (((lcp) obj).f() != lbs.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        lcp lcpVar = this.a;
        if (((lax) lcpVar).a == lcpVar) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new lay(this, peek());
    }

    @Override // java.util.Queue
    public final /* bridge */ /* synthetic */ boolean offer(Object obj) {
        lcp lcpVar = (lcp) obj;
        lco.c(lcpVar.h(), lcpVar.f());
        lco.c(((lax) this.a).b, lcpVar);
        lco.c(lcpVar, this.a);
        return true;
    }

    @Override // java.util.Queue
    public final /* bridge */ /* synthetic */ Object poll() {
        lcp lcpVar = this.a;
        lcp lcpVar2 = ((lax) lcpVar).a;
        if (lcpVar2 == lcpVar) {
            return null;
        }
        remove(lcpVar2);
        return lcpVar2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        lcp lcpVar = (lcp) obj;
        lcp h = lcpVar.h();
        lcp f = lcpVar.f();
        lco.c(h, f);
        lco.e(lcpVar);
        if (f != lbs.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i = 0;
        for (lcp lcpVar = ((lax) this.a).a; lcpVar != this.a; lcpVar = lcpVar.f()) {
            i++;
        }
        return i;
    }
}
