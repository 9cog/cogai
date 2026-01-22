package defpackage;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: odn  reason: default package */
/* loaded from: classes.dex */
public final class odn implements ListIterator, ogz {
    private int a;
    private int b = -1;
    private int c;
    private final /* synthetic */ int d;
    private final ocw e;

    public odn(odm odmVar, int i, int i2) {
        int i3;
        this.d = i2;
        this.e = odmVar;
        this.a = i;
        i3 = odmVar.modCount;
        this.c = i3;
    }

    private final void a() {
        int i;
        i = ((odo) this.e).modCount;
        if (i == this.c) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    private final void b() {
        int i;
        i = ((odm) this.e).d.modCount;
        if (i == this.c) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        int i2;
        if (this.d != 0) {
            b();
            int i3 = this.a;
            this.a = i3 + 1;
            ((odm) this.e).add(i3, obj);
            this.b = -1;
            i2 = ((odm) this.e).modCount;
            this.c = i2;
            return;
        }
        a();
        int i4 = this.a;
        this.a = i4 + 1;
        ((odo) this.e).add(i4, obj);
        this.b = -1;
        i = ((odo) this.e).modCount;
        this.c = i;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.d != 0) {
            if (this.a < ((odm) this.e).c) {
                return true;
            }
            return false;
        }
        if (this.a < ((odo) this.e).c) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        int i = this.d;
        int i2 = this.a;
        if (i != 0) {
            if (i2 > 0) {
                return true;
            }
            return false;
        } else if (i2 > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (this.d != 0) {
            b();
            ocw ocwVar = this.e;
            int i = this.a;
            odm odmVar = (odm) ocwVar;
            if (i < odmVar.c) {
                this.a = i + 1;
                this.b = i;
                return odmVar.a[odmVar.b + i];
            }
            throw new NoSuchElementException();
        }
        a();
        ocw ocwVar2 = this.e;
        int i2 = this.a;
        odo odoVar = (odo) ocwVar2;
        if (i2 < odoVar.c) {
            this.a = i2 + 1;
            this.b = i2;
            return odoVar.b[i2];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int i = this.d;
        return this.a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (this.d != 0) {
            b();
            int i = this.a;
            if (i > 0) {
                int i2 = i - 1;
                this.a = i2;
                this.b = i2;
                odm odmVar = (odm) this.e;
                return odmVar.a[odmVar.b + i2];
            }
            throw new NoSuchElementException();
        }
        a();
        int i3 = this.a;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.a = i4;
            this.b = i4;
            return ((odo) this.e).b[i4];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i = this.d;
        return this.a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        int i2;
        if (this.d != 0) {
            b();
            int i3 = this.b;
            if (i3 != -1) {
                this.e.b(i3);
                this.a = this.b;
                this.b = -1;
                i2 = ((odm) this.e).modCount;
                this.c = i2;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        a();
        int i4 = this.b;
        if (i4 != -1) {
            this.e.b(i4);
            this.a = this.b;
            this.b = -1;
            i = ((odo) this.e).modCount;
            this.c = i;
            return;
        }
        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        if (this.d != 0) {
            b();
            int i = this.b;
            if (i != -1) {
                ((odm) this.e).set(i, obj);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        a();
        int i2 = this.b;
        if (i2 != -1) {
            ((odo) this.e).set(i2, obj);
            return;
        }
        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
    }

    public odn(odo odoVar, int i, int i2) {
        int i3;
        this.d = i2;
        this.e = odoVar;
        this.a = i;
        i3 = odoVar.modCount;
        this.c = i3;
    }
}
