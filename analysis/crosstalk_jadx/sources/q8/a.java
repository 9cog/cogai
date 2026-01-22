package q8;

import i8.j;
import i8.o2;
import i8.x0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.k;
import n8.e0;
import n8.h0;
import o7.r;
import p7.m;
import p7.v;
import q7.g;
import y7.l;
import y7.q;
/* loaded from: classes.dex */
public class a<R> extends j implements b, o2 {

    /* renamed from: j  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f14065j = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "state");

    /* renamed from: e  reason: collision with root package name */
    private final g f14066e;

    /* renamed from: f  reason: collision with root package name */
    private List<a<R>.C0200a> f14067f;

    /* renamed from: g  reason: collision with root package name */
    private Object f14068g;

    /* renamed from: h  reason: collision with root package name */
    private int f14069h;

    /* renamed from: i  reason: collision with root package name */
    private Object f14070i;
    private volatile Object state;

    /* renamed from: q8.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0200a {

        /* renamed from: a  reason: collision with root package name */
        public final Object f14071a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f14072b;

        /* renamed from: c  reason: collision with root package name */
        public final q<b<?>, Object, Object, l<Throwable, r>> f14073c;

        /* renamed from: d  reason: collision with root package name */
        public Object f14074d;

        /* renamed from: e  reason: collision with root package name */
        public int f14075e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ a<R> f14076f;

        public final l<Throwable, r> a(b<?> bVar, Object obj) {
            q<b<?>, Object, Object, l<Throwable, r>> qVar = this.f14073c;
            if (qVar != null) {
                return qVar.b(bVar, this.f14072b, obj);
            }
            return null;
        }

        public final void b() {
            Object obj = this.f14074d;
            a<R> aVar = this.f14076f;
            if (obj instanceof e0) {
                ((e0) obj).o(this.f14075e, null, aVar.getContext());
                return;
            }
            x0 x0Var = obj instanceof x0 ? (x0) obj : null;
            if (x0Var != null) {
                x0Var.dispose();
            }
        }
    }

    private final a<R>.C0200a h(Object obj) {
        boolean z9;
        List<a<R>.C0200a> list = this.f14067f;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C0200a) next).f14071a == obj) {
                z9 = true;
                continue;
            } else {
                z9 = false;
                continue;
            }
            if (z9) {
                obj2 = next;
                break;
            }
        }
        a<R>.C0200a c0200a = (C0200a) obj2;
        if (c0200a != null) {
            return c0200a;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    private final int j(Object obj, Object obj2) {
        boolean h10;
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        List b10;
        List y9;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14065j;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof i8.l) {
                a<R>.C0200a h11 = h(obj);
                if (h11 == null) {
                    continue;
                } else {
                    l<Throwable, r> a10 = h11.a(this, obj2);
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, h11)) {
                        this.f14070i = obj2;
                        h10 = c.h((i8.l) obj3, a10);
                        if (h10) {
                            return 0;
                        }
                        this.f14070i = null;
                        return 2;
                    }
                }
            } else {
                h0Var = c.f14079c;
                if (k.a(obj3, h0Var) ? true : obj3 instanceof C0200a) {
                    return 3;
                }
                h0Var2 = c.f14080d;
                if (k.a(obj3, h0Var2)) {
                    return 2;
                }
                h0Var3 = c.f14078b;
                if (k.a(obj3, h0Var3)) {
                    b10 = m.b(obj);
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, b10)) {
                        return 1;
                    }
                } else if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                } else {
                    y9 = v.y((Collection) obj3, obj);
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, y9)) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // q8.b
    public boolean a(Object obj, Object obj2) {
        return j(obj, obj2) == 0;
    }

    @Override // q8.b
    public void d(Object obj) {
        this.f14070i = obj;
    }

    @Override // i8.o2
    public void e(e0<?> e0Var, int i10) {
        this.f14068g = e0Var;
        this.f14069h = i10;
    }

    @Override // i8.k
    public void g(Throwable th) {
        Object obj;
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14065j;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            h0Var = c.f14079c;
            if (obj == h0Var) {
                return;
            }
            h0Var2 = c.f14080d;
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, h0Var2));
        List<a<R>.C0200a> list = this.f14067f;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C0200a) it.next()).b();
        }
        h0Var3 = c.f14081e;
        this.f14070i = h0Var3;
        this.f14067f = null;
    }

    @Override // q8.b
    public g getContext() {
        return this.f14066e;
    }

    public final d i(Object obj, Object obj2) {
        d a10;
        a10 = c.a(j(obj, obj2));
        return a10;
    }

    @Override // y7.l
    public /* bridge */ /* synthetic */ r invoke(Throwable th) {
        g(th);
        return r.f12379a;
    }
}
