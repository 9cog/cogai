package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public class q1 extends AbstractList<String> implements g0, RandomAccess {

    /* renamed from: e  reason: collision with root package name */
    private final g0 f3942e;

    /* loaded from: classes.dex */
    class a implements ListIterator<String> {

        /* renamed from: e  reason: collision with root package name */
        ListIterator<String> f3943e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f3944f;

        a(int i10) {
            this.f3944f = i10;
            this.f3943e = q1.this.f3942e.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* renamed from: b */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c */
        public String next() {
            return this.f3943e.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: d */
        public String previous() {
            return this.f3943e.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: e */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f3943e.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f3943e.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f3943e.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f3943e.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    class b implements Iterator<String> {

        /* renamed from: e  reason: collision with root package name */
        Iterator<String> f3946e;

        b() {
            this.f3946e = q1.this.f3942e.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public String next() {
            return this.f3946e.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3946e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public q1(g0 g0Var) {
        this.f3942e = g0Var;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public void j(h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public List<?> k() {
        return this.f3942e.k();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m */
    public String get(int i10) {
        return (String) this.f3942e.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public g0 n() {
        return this;
    }

    @Override // androidx.datastore.preferences.protobuf.g0
    public Object r(int i10) {
        return this.f3942e.r(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3942e.size();
    }
}
