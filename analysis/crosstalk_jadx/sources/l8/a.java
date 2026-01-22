package l8;

import o7.r;
/* loaded from: classes.dex */
public abstract class a<T> implements b<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {230}, m = "collect")
    /* renamed from: l8.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0178a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f11596e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f11597f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ a<T> f11598g;

        /* renamed from: h  reason: collision with root package name */
        int f11599h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0178a(a<T> aVar, q7.d<? super C0178a> dVar) {
            super(dVar);
            this.f11598g = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11597f = obj;
            this.f11599h |= Integer.MIN_VALUE;
            return this.f11598g.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    @Override // l8.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(c<? super T> cVar, q7.d<? super r> dVar) {
        C0178a c0178a;
        Object c10;
        int i10;
        Throwable th;
        m8.i iVar;
        if (dVar instanceof C0178a) {
            c0178a = (C0178a) dVar;
            int i11 = c0178a.f11599h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0178a.f11599h = i11 - Integer.MIN_VALUE;
                Object obj = c0178a.f11597f;
                c10 = r7.d.c();
                i10 = c0178a.f11599h;
                if (i10 != 0) {
                    o7.l.b(obj);
                    c<? super T> iVar2 = new m8.i<>(cVar, c0178a.getContext());
                    try {
                        c0178a.f11596e = iVar2;
                        c0178a.f11599h = 1;
                        if (b(iVar2, c0178a) == c10) {
                            return c10;
                        }
                        iVar = iVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        iVar = iVar2;
                        iVar.releaseIntercepted();
                        throw th;
                    }
                } else if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    iVar = (m8.i) c0178a.f11596e;
                    try {
                        o7.l.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        iVar.releaseIntercepted();
                        throw th;
                    }
                }
                iVar.releaseIntercepted();
                return r.f12379a;
            }
        }
        c0178a = new C0178a(this, dVar);
        Object obj2 = c0178a.f11597f;
        c10 = r7.d.c();
        i10 = c0178a.f11599h;
        if (i10 != 0) {
        }
        iVar.releaseIntercepted();
        return r.f12379a;
    }

    public abstract Object b(c<? super T> cVar, q7.d<? super r> dVar);
}
