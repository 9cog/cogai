package n5;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k5.u;
import k5.v;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class j extends w<Object> {

    /* renamed from: c  reason: collision with root package name */
    private static final x f11926c = f(u.DOUBLE);

    /* renamed from: a  reason: collision with root package name */
    private final k5.e f11927a;

    /* renamed from: b  reason: collision with root package name */
    private final v f11928b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements x {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ v f11929e;

        a(v vVar) {
            this.f11929e = vVar;
        }

        @Override // k5.x
        public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
            if (aVar.c() == Object.class) {
                return new j(eVar, this.f11929e, null);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11930a;

        static {
            int[] iArr = new int[s5.b.values().length];
            f11930a = iArr;
            try {
                iArr[s5.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11930a[s5.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11930a[s5.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11930a[s5.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11930a[s5.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11930a[s5.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private j(k5.e eVar, v vVar) {
        this.f11927a = eVar;
        this.f11928b = vVar;
    }

    /* synthetic */ j(k5.e eVar, v vVar, a aVar) {
        this(eVar, vVar);
    }

    public static x e(v vVar) {
        return vVar == u.DOUBLE ? f11926c : f(vVar);
    }

    private static x f(v vVar) {
        return new a(vVar);
    }

    private Object g(s5.a aVar, s5.b bVar) {
        int i10 = b.f11930a[bVar.ordinal()];
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        aVar.K();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: " + bVar);
                }
                return Boolean.valueOf(aVar.B());
            }
            return this.f11928b.g(aVar);
        }
        return aVar.O();
    }

    private Object h(s5.a aVar, s5.b bVar) {
        int i10 = b.f11930a[bVar.ordinal()];
        if (i10 == 1) {
            aVar.a();
            return new ArrayList();
        } else if (i10 != 2) {
            return null;
        } else {
            aVar.b();
            return new m5.h();
        }
    }

    @Override // k5.w
    public Object b(s5.a aVar) {
        s5.b Q = aVar.Q();
        Object h10 = h(aVar, Q);
        if (h10 == null) {
            return g(aVar, Q);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.u()) {
                String I = h10 instanceof Map ? aVar.I() : null;
                s5.b Q2 = aVar.Q();
                Object h11 = h(aVar, Q2);
                boolean z9 = h11 != null;
                if (h11 == null) {
                    h11 = g(aVar, Q2);
                }
                if (h10 instanceof List) {
                    ((List) h10).add(h11);
                } else {
                    ((Map) h10).put(I, h11);
                }
                if (z9) {
                    arrayDeque.addLast(h10);
                    h10 = h11;
                }
            } else {
                if (h10 instanceof List) {
                    aVar.i();
                } else {
                    aVar.l();
                }
                if (arrayDeque.isEmpty()) {
                    return h10;
                }
                h10 = arrayDeque.removeLast();
            }
        }
    }

    @Override // k5.w
    public void d(s5.c cVar, Object obj) {
        if (obj == null) {
            cVar.y();
            return;
        }
        w k10 = this.f11927a.k(obj.getClass());
        if (!(k10 instanceof j)) {
            k10.d(cVar, obj);
            return;
        }
        cVar.g();
        cVar.l();
    }
}
