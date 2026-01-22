package m5;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class d implements x, Cloneable {

    /* renamed from: k  reason: collision with root package name */
    public static final d f11725k = new d();

    /* renamed from: h  reason: collision with root package name */
    private boolean f11729h;

    /* renamed from: e  reason: collision with root package name */
    private double f11726e = -1.0d;

    /* renamed from: f  reason: collision with root package name */
    private int f11727f = 136;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11728g = true;

    /* renamed from: i  reason: collision with root package name */
    private List<k5.a> f11730i = Collections.emptyList();

    /* renamed from: j  reason: collision with root package name */
    private List<k5.a> f11731j = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    class a<T> extends w<T> {

        /* renamed from: a  reason: collision with root package name */
        private w<T> f11732a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f11733b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f11734c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k5.e f11735d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ r5.a f11736e;

        a(boolean z9, boolean z10, k5.e eVar, r5.a aVar) {
            this.f11733b = z9;
            this.f11734c = z10;
            this.f11735d = eVar;
            this.f11736e = aVar;
        }

        private w<T> e() {
            w<T> wVar = this.f11732a;
            if (wVar != null) {
                return wVar;
            }
            w<T> m10 = this.f11735d.m(d.this, this.f11736e);
            this.f11732a = m10;
            return m10;
        }

        @Override // k5.w
        public T b(s5.a aVar) {
            if (this.f11733b) {
                aVar.a0();
                return null;
            }
            return e().b(aVar);
        }

        @Override // k5.w
        public void d(s5.c cVar, T t9) {
            if (this.f11734c) {
                cVar.y();
            } else {
                e().d(cVar, t9);
            }
        }
    }

    private boolean f(Class<?> cls) {
        if (this.f11726e == -1.0d || q((l5.d) cls.getAnnotation(l5.d.class), (l5.e) cls.getAnnotation(l5.e.class))) {
            if (this.f11728g || !k(cls)) {
                return j(cls);
            }
            return true;
        }
        return true;
    }

    private boolean h(Class<?> cls, boolean z9) {
        for (k5.a aVar : z9 ? this.f11730i : this.f11731j) {
            if (aVar.b(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean j(Class<?> cls) {
        return (Enum.class.isAssignableFrom(cls) || l(cls) || (!cls.isAnonymousClass() && !cls.isLocalClass())) ? false : true;
    }

    private boolean k(Class<?> cls) {
        return cls.isMemberClass() && !l(cls);
    }

    private boolean l(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean n(l5.d dVar) {
        if (dVar != null) {
            return this.f11726e >= dVar.value();
        }
        return true;
    }

    private boolean p(l5.e eVar) {
        if (eVar != null) {
            return this.f11726e < eVar.value();
        }
        return true;
    }

    private boolean q(l5.d dVar, l5.e eVar) {
        return n(dVar) && p(eVar);
    }

    @Override // k5.x
    public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
        Class<? super T> c10 = aVar.c();
        boolean f10 = f(c10);
        boolean z9 = f10 || h(c10, true);
        boolean z10 = f10 || h(c10, false);
        if (z9 || z10) {
            return new a(z10, z9, eVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(Class<?> cls, boolean z9) {
        return f(cls) || h(cls, z9);
    }

    public boolean i(Field field, boolean z9) {
        l5.a aVar;
        if ((this.f11727f & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f11726e == -1.0d || q((l5.d) field.getAnnotation(l5.d.class), (l5.e) field.getAnnotation(l5.e.class))) && !field.isSynthetic()) {
            if (!this.f11729h || ((aVar = (l5.a) field.getAnnotation(l5.a.class)) != null && (!z9 ? !aVar.deserialize() : !aVar.serialize()))) {
                if ((this.f11728g || !k(field.getType())) && !j(field.getType())) {
                    List<k5.a> list = z9 ? this.f11730i : this.f11731j;
                    if (list.isEmpty()) {
                        return false;
                    }
                    k5.b bVar = new k5.b(field);
                    for (k5.a aVar2 : list) {
                        if (aVar2.a(bVar)) {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
