package l8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o7.k;
import o7.r;
/* loaded from: classes.dex */
final class n extends m8.d<l<?>> {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11628a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_state");
    private volatile Object _state;

    @Override // m8.d
    /* renamed from: d */
    public boolean a(l<?> lVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11628a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, m.b());
        return true;
    }

    public final Object e(q7.d<? super r> dVar) {
        q7.d b10;
        Object c10;
        Object c11;
        b10 = r7.c.b(dVar);
        i8.m mVar = new i8.m(b10, 1);
        mVar.z();
        if (!androidx.concurrent.futures.b.a(f11628a, this, m.b(), mVar)) {
            k.a aVar = o7.k.f12370e;
            mVar.resumeWith(o7.k.a(r.f12379a));
        }
        Object w9 = mVar.w();
        c10 = r7.d.c();
        if (w9 == c10) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        c11 = r7.d.c();
        return w9 == c11 ? w9 : r.f12379a;
    }

    @Override // m8.d
    /* renamed from: f */
    public q7.d<r>[] b(l<?> lVar) {
        f11628a.set(this, null);
        return m8.c.f11797a;
    }

    public final void g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11628a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null || obj == m.c()) {
                return;
            }
            if (obj == m.b()) {
                if (androidx.concurrent.futures.b.a(f11628a, this, obj, m.c())) {
                    return;
                }
            } else if (androidx.concurrent.futures.b.a(f11628a, this, obj, m.b())) {
                k.a aVar = o7.k.f12370e;
                ((i8.m) obj).resumeWith(o7.k.a(r.f12379a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = f11628a.getAndSet(this, m.b());
        kotlin.jvm.internal.k.b(andSet);
        return andSet == m.c();
    }
}
