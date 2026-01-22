package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class p<T> extends r<T> {

    /* renamed from: l  reason: collision with root package name */
    private m.b<LiveData<?>, a<?>> f4636l = new m.b<>();

    /* loaded from: classes.dex */
    private static class a<V> implements s<V> {

        /* renamed from: a  reason: collision with root package name */
        final LiveData<V> f4637a;

        /* renamed from: b  reason: collision with root package name */
        final s<? super V> f4638b;

        /* renamed from: c  reason: collision with root package name */
        int f4639c = -1;

        a(LiveData<V> liveData, s<? super V> sVar) {
            this.f4637a = liveData;
            this.f4638b = sVar;
        }

        @Override // androidx.lifecycle.s
        public void a(V v9) {
            if (this.f4639c != this.f4637a.f()) {
                this.f4639c = this.f4637a.f();
                this.f4638b.a(v9);
            }
        }

        void b() {
            this.f4637a.i(this);
        }

        void c() {
            this.f4637a.m(this);
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void j() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f4636l.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void k() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.f4636l.iterator();
        while (it.hasNext()) {
            it.next().getValue().c();
        }
    }

    public <S> void p(LiveData<S> liveData, s<? super S> sVar) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(liveData, sVar);
        a<?> v9 = this.f4636l.v(liveData, aVar);
        if (v9 != null && v9.f4638b != sVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (v9 == null && g()) {
            aVar.b();
        }
    }

    public <S> void q(LiveData<S> liveData) {
        a<?> w9 = this.f4636l.w(liveData);
        if (w9 != null) {
            w9.c();
        }
    }
}
