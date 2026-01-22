package l8;

import i8.q1;
import i8.u1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n8.h0;
import o7.r;
/* loaded from: classes.dex */
final class l<T> extends m8.b<n> implements j<T>, b {

    /* renamed from: i  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11616i = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_state");
    private volatile Object _state;

    /* renamed from: h  reason: collision with root package name */
    private int f11617h;

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {384, 396, 401}, m = "collect")
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f11618e;

        /* renamed from: f  reason: collision with root package name */
        Object f11619f;

        /* renamed from: g  reason: collision with root package name */
        Object f11620g;

        /* renamed from: h  reason: collision with root package name */
        Object f11621h;

        /* renamed from: i  reason: collision with root package name */
        Object f11622i;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f11623j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ l<T> f11624k;

        /* renamed from: l  reason: collision with root package name */
        int f11625l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l<T> lVar, q7.d<? super a> dVar) {
            super(dVar);
            this.f11624k = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11623j = obj;
            this.f11625l |= Integer.MIN_VALUE;
            return this.f11624k.a(null, this);
        }
    }

    public l(Object obj) {
        this._state = obj;
    }

    private final boolean i(Object obj, Object obj2) {
        int i10;
        n[] f10;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11616i;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.k.a(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.k.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f11617h;
            if ((i11 & 1) != 0) {
                this.f11617h = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f11617h = i12;
            n[] f11 = f();
            r rVar = r.f12379a;
            while (true) {
                n[] nVarArr = f11;
                if (nVarArr != null) {
                    for (n nVar : nVarArr) {
                        if (nVar != null) {
                            nVar.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f11617h;
                    if (i10 == i12) {
                        this.f11617h = i12 + 1;
                        return true;
                    }
                    f10 = f();
                    r rVar2 = r.f12379a;
                }
                f11 = f10;
                i12 = i10;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b7, code lost:
        if (kotlin.jvm.internal.k.a(r11, r12) == false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:14:0x003e, B:34:0x00a6, B:36:0x00ae, B:38:0x00b3, B:48:0x00d4, B:50:0x00da, B:40:0x00b9, B:44:0x00c0, B:19:0x005c, B:22:0x006f, B:33:0x0097), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:14:0x003e, B:34:0x00a6, B:36:0x00ae, B:38:0x00b3, B:48:0x00d4, B:50:0x00da, B:40:0x00b9, B:44:0x00c0, B:19:0x005c, B:22:0x006f, B:33:0x0097), top: B:57:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:14:0x003e, B:34:0x00a6, B:36:0x00ae, B:38:0x00b3, B:48:0x00d4, B:50:0x00da, B:40:0x00b9, B:44:0x00c0, B:19:0x005c, B:22:0x006f, B:33:0x0097), top: B:57:0x0024 }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [m8.d] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d8 -> B:34:0x00a6). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00ea -> B:34:0x00a6). Please submit an issue!!! */
    @Override // l8.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(c<? super T> cVar, q7.d<?> dVar) {
        a aVar;
        Object c10;
        int i10;
        l<T> lVar;
        n nVar;
        c cVar2;
        q1 q1Var;
        Object obj;
        c<? super T> cVar3;
        n nVar2;
        boolean h10;
        Object obj2;
        try {
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i11 = aVar.f11625l;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    aVar.f11625l = i11 - Integer.MIN_VALUE;
                    Object obj3 = aVar.f11623j;
                    c10 = r7.d.c();
                    i10 = aVar.f11625l;
                    n nVar3 = 1;
                    if (i10 != 0) {
                        o7.l.b(obj3);
                        n b10 = b();
                        try {
                            if (cVar instanceof o) {
                                aVar.f11618e = this;
                                aVar.f11619f = cVar;
                                aVar.f11620g = b10;
                                aVar.f11625l = 1;
                                if (((o) cVar).a(aVar) == c10) {
                                    return c10;
                                }
                            }
                            lVar = this;
                            nVar = b10;
                        } catch (Throwable th) {
                            th = th;
                            lVar = this;
                            nVar3 = b10;
                            lVar.e(nVar3);
                            throw th;
                        }
                    } else if (i10 == 1) {
                        nVar = (n) aVar.f11620g;
                        cVar = (c) aVar.f11619f;
                        lVar = (l) aVar.f11618e;
                        o7.l.b(obj3);
                    } else if (i10 == 2) {
                        obj = aVar.f11622i;
                        q1Var = (q1) aVar.f11621h;
                        n nVar4 = (n) aVar.f11620g;
                        c<? super T> cVar4 = (c) aVar.f11619f;
                        lVar = (l) aVar.f11618e;
                        o7.l.b(obj3);
                        nVar2 = nVar4;
                        cVar3 = cVar4;
                        h10 = nVar2.h();
                        nVar3 = nVar2;
                        cVar2 = cVar3;
                        if (!h10) {
                        }
                        Object obj4 = f11616i.get(lVar);
                        if (q1Var != null) {
                        }
                        if (obj != null) {
                        }
                        if (obj4 == m8.h.f11802a) {
                        }
                        aVar.f11618e = lVar;
                        aVar.f11619f = cVar2;
                        aVar.f11620g = nVar3;
                        aVar.f11621h = q1Var;
                        aVar.f11622i = obj4;
                        aVar.f11625l = 2;
                        if (cVar2.emit(obj2, aVar) == c10) {
                        }
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        obj = aVar.f11622i;
                        q1Var = (q1) aVar.f11621h;
                        n nVar5 = (n) aVar.f11620g;
                        c cVar5 = (c) aVar.f11619f;
                        lVar = (l) aVar.f11618e;
                        o7.l.b(obj3);
                        nVar3 = nVar5;
                        cVar2 = cVar5;
                        Object obj42 = f11616i.get(lVar);
                        if (q1Var != null) {
                            u1.e(q1Var);
                        }
                        if (obj != null) {
                            nVar2 = nVar3;
                            cVar3 = cVar2;
                        }
                        obj2 = obj42 == m8.h.f11802a ? null : obj42;
                        aVar.f11618e = lVar;
                        aVar.f11619f = cVar2;
                        aVar.f11620g = nVar3;
                        aVar.f11621h = q1Var;
                        aVar.f11622i = obj42;
                        aVar.f11625l = 2;
                        if (cVar2.emit(obj2, aVar) == c10) {
                            return c10;
                        }
                        obj = obj42;
                        nVar2 = nVar3;
                        cVar3 = cVar2;
                        h10 = nVar2.h();
                        nVar3 = nVar2;
                        cVar2 = cVar3;
                        if (!h10) {
                            aVar.f11618e = lVar;
                            aVar.f11619f = cVar3;
                            aVar.f11620g = nVar2;
                            aVar.f11621h = q1Var;
                            aVar.f11622i = obj;
                            aVar.f11625l = 3;
                            Object e10 = nVar2.e(aVar);
                            nVar3 = nVar2;
                            cVar2 = cVar3;
                            if (e10 == c10) {
                                return c10;
                            }
                        }
                        Object obj422 = f11616i.get(lVar);
                        if (q1Var != null) {
                        }
                        if (obj != null) {
                        }
                        if (obj422 == m8.h.f11802a) {
                        }
                        aVar.f11618e = lVar;
                        aVar.f11619f = cVar2;
                        aVar.f11620g = nVar3;
                        aVar.f11621h = q1Var;
                        aVar.f11622i = obj422;
                        aVar.f11625l = 2;
                        if (cVar2.emit(obj2, aVar) == c10) {
                        }
                    }
                    cVar2 = cVar;
                    q1Var = (q1) aVar.getContext().b(q1.f9756b);
                    obj = null;
                    nVar3 = nVar;
                    Object obj4222 = f11616i.get(lVar);
                    if (q1Var != null) {
                    }
                    if (obj != null) {
                    }
                    if (obj4222 == m8.h.f11802a) {
                    }
                    aVar.f11618e = lVar;
                    aVar.f11619f = cVar2;
                    aVar.f11620g = nVar3;
                    aVar.f11621h = q1Var;
                    aVar.f11622i = obj4222;
                    aVar.f11625l = 2;
                    if (cVar2.emit(obj2, aVar) == c10) {
                    }
                }
            }
            if (i10 != 0) {
            }
            cVar2 = cVar;
            q1Var = (q1) aVar.getContext().b(q1.f9756b);
            obj = null;
            nVar3 = nVar;
            Object obj42222 = f11616i.get(lVar);
            if (q1Var != null) {
            }
            if (obj != null) {
            }
            if (obj42222 == m8.h.f11802a) {
            }
            aVar.f11618e = lVar;
            aVar.f11619f = cVar2;
            aVar.f11620g = nVar3;
            aVar.f11621h = q1Var;
            aVar.f11622i = obj42222;
            aVar.f11625l = 2;
            if (cVar2.emit(obj2, aVar) == c10) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        aVar = new a(this, dVar);
        Object obj32 = aVar.f11623j;
        c10 = r7.d.c();
        i10 = aVar.f11625l;
        n nVar32 = 1;
    }

    @Override // l8.c
    public Object emit(T t9, q7.d<? super r> dVar) {
        setValue(t9);
        return r.f12379a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m8.b
    /* renamed from: g */
    public n c() {
        return new n();
    }

    @Override // l8.j
    public T getValue() {
        h0 h0Var = m8.h.f11802a;
        T t9 = (T) f11616i.get(this);
        if (t9 == h0Var) {
            return null;
        }
        return t9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m8.b
    /* renamed from: h */
    public n[] d(int i10) {
        return new n[i10];
    }

    @Override // l8.j
    public void setValue(T t9) {
        if (t9 == null) {
            t9 = (T) m8.h.f11802a;
        }
        i(null, t9);
    }
}
