package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: oic  reason: default package */
/* loaded from: classes.dex */
final class oic extends oid implements Iterator, oei, ogz {
    public oei a;
    private int b;
    private Object c;
    private Iterator d;

    private final Throwable c() {
        int i = this.b;
        if (i != 4) {
            if (i != 5) {
                return new IllegalStateException(a.ak(i, "Unexpected state of the iterator: "));
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    @Override // defpackage.oid
    public final Object a(Object obj, oei oeiVar) {
        this.c = obj;
        this.b = 3;
        this.a = oeiVar;
        oeq oeqVar = oeq.a;
        ogl.F(oeiVar);
        if (oeqVar == oeq.a) {
            return oeqVar;
        }
        return ocn.a;
    }

    @Override // defpackage.oid
    public final Object b(Iterator it, oei oeiVar) {
        if (it.hasNext()) {
            this.d = it;
            this.b = 2;
            this.a = oeiVar;
            oeq oeqVar = oeq.a;
            ogl.F(oeiVar);
            if (oeqVar == oeq.a) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oei
    public final void bN(Object obj) {
        obr.k(obj);
        this.b = 4;
    }

    @Override // defpackage.oei
    public final oeo e() {
        return oep.a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.b;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator it = this.d;
                ogo.b(it);
                if (it.hasNext()) {
                    this.b = 2;
                    return true;
                }
                this.d = null;
            }
            this.b = 5;
            oei oeiVar = this.a;
            ogo.b(oeiVar);
            this.a = null;
            oeiVar.bN(ocn.a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.b = 0;
                    Object obj = this.c;
                    this.c = null;
                    return obj;
                }
                throw c();
            }
            this.b = 1;
            Iterator it = this.d;
            ogo.b(it);
            return it.next();
        } else if (hasNext()) {
            return next();
        } else {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
