package n8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public class s {

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f12157e = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_next");

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f12158f = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_prev");

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f12159g = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* loaded from: classes.dex */
    public static abstract class a extends n8.b<s> {

        /* renamed from: b  reason: collision with root package name */
        public final s f12160b;

        /* renamed from: c  reason: collision with root package name */
        public s f12161c;

        public a(s sVar) {
            this.f12160b = sVar;
        }

        @Override // n8.b
        /* renamed from: e */
        public void b(s sVar, Object obj) {
            boolean z9 = obj == null;
            s sVar2 = z9 ? this.f12160b : this.f12161c;
            if (sVar2 != null && androidx.concurrent.futures.b.a(s.f12157e, sVar, this, sVar2) && z9) {
                s sVar3 = this.f12160b;
                s sVar4 = this.f12161c;
                kotlin.jvm.internal.k.b(sVar4);
                sVar3.l(sVar4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
        if (androidx.concurrent.futures.b.a(r4, r3, r2, ((n8.b0) r5).f12110a) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final s j(a0 a0Var) {
        while (true) {
            s sVar = (s) f12158f.get(this);
            s sVar2 = sVar;
            while (true) {
                s sVar3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12157e;
                    Object obj = atomicReferenceFieldUpdater.get(sVar2);
                    if (obj == this) {
                        if (sVar == sVar2 || androidx.concurrent.futures.b.a(f12158f, this, sVar, sVar2)) {
                            return sVar2;
                        }
                    } else if (p()) {
                        return null;
                    } else {
                        if (obj == a0Var) {
                            return sVar2;
                        }
                        if (obj instanceof a0) {
                            ((a0) obj).a(sVar2);
                            break;
                        } else if (!(obj instanceof b0)) {
                            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                            sVar3 = sVar2;
                            sVar2 = (s) obj;
                        } else if (sVar3 != null) {
                            break;
                        } else {
                            sVar2 = (s) f12158f.get(sVar2);
                        }
                    }
                }
                sVar2 = sVar3;
            }
        }
    }

    private final s k(s sVar) {
        while (sVar.p()) {
            sVar = (s) f12158f.get(sVar);
        }
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(s sVar) {
        s sVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12158f;
        do {
            sVar2 = (s) atomicReferenceFieldUpdater.get(sVar);
            if (m() != sVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f12158f, sVar, sVar2, this));
        if (p()) {
            sVar.j(null);
        }
    }

    private final b0 s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12159g;
        b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
        if (b0Var == null) {
            b0 b0Var2 = new b0(this);
            atomicReferenceFieldUpdater.lazySet(this, b0Var2);
            return b0Var2;
        }
        return b0Var;
    }

    public final boolean h(s sVar) {
        f12158f.lazySet(sVar, this);
        f12157e.lazySet(sVar, this);
        while (m() == this) {
            if (androidx.concurrent.futures.b.a(f12157e, this, this, sVar)) {
                sVar.l(this);
                return true;
            }
        }
        return false;
    }

    public final Object m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12157e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof a0)) {
                return obj;
            }
            ((a0) obj).a(this);
        }
    }

    public final s n() {
        return r.b(m());
    }

    public final s o() {
        s j10 = j(null);
        return j10 == null ? k((s) f12158f.get(this)) : j10;
    }

    public boolean p() {
        return m() instanceof b0;
    }

    public boolean q() {
        return r() == null;
    }

    public final s r() {
        Object m10;
        s sVar;
        do {
            m10 = m();
            if (m10 instanceof b0) {
                return ((b0) m10).f12110a;
            }
            if (m10 == this) {
                return (s) m10;
            }
            kotlin.jvm.internal.k.c(m10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            sVar = (s) m10;
        } while (!androidx.concurrent.futures.b.a(f12157e, this, m10, sVar.s()));
        sVar.j(null);
        return null;
    }

    public final int t(s sVar, s sVar2, a aVar) {
        f12158f.lazySet(sVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12157e;
        atomicReferenceFieldUpdater.lazySet(sVar, sVar2);
        aVar.f12161c = sVar2;
        if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, sVar2, aVar)) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new kotlin.jvm.internal.o(this) { // from class: n8.s.b
            @Override // f8.f
            public Object get() {
                return i8.n0.a(this.receiver);
            }
        } + '@' + i8.n0.b(this);
    }
}
