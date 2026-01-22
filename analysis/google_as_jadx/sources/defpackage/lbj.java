package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: PG */
/* renamed from: lbj  reason: default package */
/* loaded from: classes.dex */
abstract class lbj implements Iterator {
    int a;
    int b = -1;
    lbu c;
    AtomicReferenceArray d;
    lcp e;
    lcn f;
    lcn g;
    final /* synthetic */ lco h;

    public lbj(lco lcoVar) {
        this.h = lcoVar;
        this.a = lcoVar.f.length - 1;
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lcn a() {
        lcn lcnVar = this.f;
        if (lcnVar != null) {
            this.g = lcnVar;
            b();
            return this.g;
        }
        throw new NoSuchElementException();
    }

    final void b() {
        this.f = null;
        if (d() || e()) {
            return;
        }
        while (true) {
            int i = this.a;
            if (i >= 0) {
                lco lcoVar = this.h;
                this.a = i - 1;
                lbu lbuVar = lcoVar.f[i];
                this.c = lbuVar;
                if (lbuVar.b != 0) {
                    AtomicReferenceArray atomicReferenceArray = this.c.f;
                    this.d = atomicReferenceArray;
                    this.b = atomicReferenceArray.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        r6.f = new defpackage.lcn(r6.h, r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        r7 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean c(lcp lcpVar) {
        Object obj;
        try {
            long a = this.h.q.a();
            Object j = lcpVar.j();
            lco lcoVar = this.h;
            Object obj2 = null;
            if (lcpVar.j() != null && (obj = lcpVar.d().get()) != null && !lcoVar.k(lcpVar, a)) {
                obj2 = obj;
            }
            boolean z = false;
            return z;
        } finally {
            this.c.p();
        }
    }

    final boolean d() {
        lcp lcpVar = this.e;
        if (lcpVar == null) {
            return false;
        }
        while (true) {
            this.e = lcpVar.e();
            lcp lcpVar2 = this.e;
            if (lcpVar2 != null) {
                if (c(lcpVar2)) {
                    return true;
                }
                lcpVar = this.e;
            } else {
                return false;
            }
        }
    }

    final boolean e() {
        while (true) {
            int i = this.b;
            if (i >= 0) {
                AtomicReferenceArray atomicReferenceArray = this.d;
                this.b = i - 1;
                lcp lcpVar = (lcp) atomicReferenceArray.get(i);
                this.e = lcpVar;
                if (lcpVar != null && (c(lcpVar) || d())) {
                    return true;
                }
            } else {
                return false;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z;
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.am(z);
        this.h.remove(this.g.a);
        this.g = null;
    }
}
