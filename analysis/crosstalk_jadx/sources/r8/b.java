package r8;

import i8.m;
import i8.n0;
import i8.o;
import i8.o2;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.h;
import n8.e0;
import n8.h0;
import o7.r;
import q7.g;
import y7.l;
import y7.q;
/* loaded from: classes.dex */
public class b extends d implements r8.a {

    /* renamed from: i  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15165i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner");

    /* renamed from: h  reason: collision with root package name */
    private final q<q8.b<?>, Object, Object, l<Throwable, r>> f15166h;
    private volatile Object owner;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class a implements i8.l<r>, o2 {

        /* renamed from: e  reason: collision with root package name */
        public final m<r> f15167e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f15168f;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: r8.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0205a extends kotlin.jvm.internal.l implements l<Throwable, r> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ b f15170e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ a f15171f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0205a(b bVar, a aVar) {
                super(1);
                this.f15170e = bVar;
                this.f15171f = aVar;
            }

            public final void a(Throwable th) {
                this.f15170e.b(this.f15171f.f15168f);
            }

            @Override // y7.l
            public /* bridge */ /* synthetic */ r invoke(Throwable th) {
                a(th);
                return r.f12379a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: r8.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0206b extends kotlin.jvm.internal.l implements l<Throwable, r> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ b f15172e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ a f15173f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0206b(b bVar, a aVar) {
                super(1);
                this.f15172e = bVar;
                this.f15173f = aVar;
            }

            public final void a(Throwable th) {
                b.f15165i.set(this.f15172e, this.f15173f.f15168f);
                this.f15172e.b(this.f15173f.f15168f);
            }

            @Override // y7.l
            public /* bridge */ /* synthetic */ r invoke(Throwable th) {
                a(th);
                return r.f12379a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(m<? super r> mVar, Object obj) {
            this.f15167e = mVar;
            this.f15168f = obj;
        }

        @Override // i8.l
        /* renamed from: a */
        public void g(r rVar, l<? super Throwable, r> lVar) {
            b.f15165i.set(b.this, this.f15168f);
            this.f15167e.g(rVar, new C0205a(b.this, this));
        }

        @Override // i8.l
        /* renamed from: b */
        public Object d(r rVar, Object obj, l<? super Throwable, r> lVar) {
            Object d10 = this.f15167e.d(rVar, obj, new C0206b(b.this, this));
            if (d10 != null) {
                b.f15165i.set(b.this, this.f15168f);
            }
            return d10;
        }

        @Override // i8.o2
        public void e(e0<?> e0Var, int i10) {
            this.f15167e.e(e0Var, i10);
        }

        @Override // q7.d
        public g getContext() {
            return this.f15167e.getContext();
        }

        @Override // i8.l
        public void j(l<? super Throwable, r> lVar) {
            this.f15167e.j(lVar);
        }

        @Override // i8.l
        public void k(Object obj) {
            this.f15167e.k(obj);
        }

        @Override // q7.d
        public void resumeWith(Object obj) {
            this.f15167e.resumeWith(obj);
        }
    }

    /* renamed from: r8.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0207b extends kotlin.jvm.internal.l implements q<q8.b<?>, Object, Object, l<? super Throwable, ? extends r>> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: r8.b$b$a */
        /* loaded from: classes.dex */
        public static final class a extends kotlin.jvm.internal.l implements l<Throwable, r> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ b f15175e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Object f15176f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, Object obj) {
                super(1);
                this.f15175e = bVar;
                this.f15176f = obj;
            }

            public final void a(Throwable th) {
                this.f15175e.b(this.f15176f);
            }

            @Override // y7.l
            public /* bridge */ /* synthetic */ r invoke(Throwable th) {
                a(th);
                return r.f12379a;
            }
        }

        C0207b() {
            super(3);
        }

        @Override // y7.q
        /* renamed from: a */
        public final l<Throwable, r> b(q8.b<?> bVar, Object obj, Object obj2) {
            return new a(b.this, obj);
        }
    }

    public b(boolean z9) {
        super(1, z9 ? 1 : 0);
        this.owner = z9 ? null : c.f15177a;
        this.f15166h = new C0207b();
    }

    private final int m(Object obj) {
        h0 h0Var;
        while (n()) {
            Object obj2 = f15165i.get(this);
            h0Var = c.f15177a;
            if (obj2 != h0Var) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object o(b bVar, Object obj, q7.d<? super r> dVar) {
        Object c10;
        if (bVar.q(obj)) {
            return r.f12379a;
        }
        Object p10 = bVar.p(obj, dVar);
        c10 = r7.d.c();
        return p10 == c10 ? p10 : r.f12379a;
    }

    private final Object p(Object obj, q7.d<? super r> dVar) {
        q7.d b10;
        Object c10;
        Object c11;
        b10 = r7.c.b(dVar);
        m b11 = o.b(b10);
        try {
            c(new a(b11, obj));
            Object w9 = b11.w();
            c10 = r7.d.c();
            if (w9 == c10) {
                h.c(dVar);
            }
            c11 = r7.d.c();
            return w9 == c11 ? w9 : r.f12379a;
        } catch (Throwable th) {
            b11.I();
            throw th;
        }
    }

    private final int r(Object obj) {
        while (!i()) {
            if (obj == null) {
                return 1;
            }
            int m10 = m(obj);
            if (m10 == 1) {
                return 2;
            }
            if (m10 == 2) {
                return 1;
            }
        }
        f15165i.set(this, obj);
        return 0;
    }

    @Override // r8.a
    public Object a(Object obj, q7.d<? super r> dVar) {
        return o(this, obj, dVar);
    }

    @Override // r8.a
    public void b(Object obj) {
        h0 h0Var;
        h0 h0Var2;
        while (n()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15165i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            h0Var = c.f15177a;
            if (obj2 != h0Var) {
                if (!(obj2 == obj || obj == null)) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                h0Var2 = c.f15177a;
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj2, h0Var2)) {
                    h();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public boolean n() {
        return g() == 0;
    }

    public boolean q(Object obj) {
        int r9 = r(obj);
        if (r9 != 0) {
            if (r9 != 1) {
                if (r9 != 2) {
                    throw new IllegalStateException("unexpected".toString());
                }
                throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
            }
            return false;
        }
        return true;
    }

    public String toString() {
        return "Mutex@" + n0.b(this) + "[isLocked=" + n() + ",owner=" + f15165i.get(this) + ']';
    }
}
