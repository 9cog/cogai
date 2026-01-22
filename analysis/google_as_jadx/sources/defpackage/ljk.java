package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: PG */
/* renamed from: ljk  reason: default package */
/* loaded from: classes.dex */
abstract class ljk implements Iterator {
    int a;
    int b = -1;
    ljp c;
    AtomicReferenceArray d;
    ljl e;
    lko f;
    lko g;
    final /* synthetic */ lkp h;

    public ljk(lkp lkpVar) {
        this.h = lkpVar;
        this.a = lkpVar.d.length - 1;
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lko a() {
        lko lkoVar = this.f;
        if (lkoVar != null) {
            this.g = lkoVar;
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
                lkp lkpVar = this.h;
                this.a = i - 1;
                ljp ljpVar = lkpVar.d[i];
                this.c = ljpVar;
                if (ljpVar.b != 0) {
                    AtomicReferenceArray atomicReferenceArray = this.c.e;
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

    final boolean c(ljl ljlVar) {
        Object d;
        boolean z;
        try {
            Object c = ljlVar.c();
            if (ljlVar.c() == null) {
                d = null;
            } else {
                d = ljlVar.d();
            }
            if (d != null) {
                this.f = new lko(this.h, c, d);
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            this.c.i();
        }
    }

    final boolean d() {
        ljl ljlVar = this.e;
        if (ljlVar == null) {
            return false;
        }
        while (true) {
            this.e = ljlVar.b();
            ljl ljlVar2 = this.e;
            if (ljlVar2 != null) {
                if (c(ljlVar2)) {
                    return true;
                }
                ljlVar = this.e;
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
                ljl ljlVar = (ljl) atomicReferenceArray.get(i);
                this.e = ljlVar;
                if (ljlVar != null && (c(ljlVar) || d())) {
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
        hgz.R(z);
        this.h.remove(this.g.a);
        this.g = null;
    }
}
