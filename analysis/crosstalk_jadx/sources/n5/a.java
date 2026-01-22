package n5;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class a<E> extends w<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final x f11893c = new C0184a();

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f11894a;

    /* renamed from: b  reason: collision with root package name */
    private final w<E> f11895b;

    /* renamed from: n5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0184a implements x {
        C0184a() {
        }

        @Override // k5.x
        public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
            Type d10 = aVar.d();
            if ((d10 instanceof GenericArrayType) || ((d10 instanceof Class) && ((Class) d10).isArray())) {
                Type g10 = m5.b.g(d10);
                return new a(eVar, eVar.l(r5.a.b(g10)), m5.b.k(g10));
            }
            return null;
        }
    }

    public a(k5.e eVar, w<E> wVar, Class<E> cls) {
        this.f11895b = new n(eVar, wVar, cls);
        this.f11894a = cls;
    }

    @Override // k5.w
    public Object b(s5.a aVar) {
        if (aVar.Q() == s5.b.NULL) {
            aVar.K();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.u()) {
            arrayList.add(this.f11895b.b(aVar));
        }
        aVar.i();
        int size = arrayList.size();
        if (this.f11894a.isPrimitive()) {
            Object newInstance = Array.newInstance((Class<?>) this.f11894a, size);
            for (int i10 = 0; i10 < size; i10++) {
                Array.set(newInstance, i10, arrayList.get(i10));
            }
            return newInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f11894a, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k5.w
    public void d(s5.c cVar, Object obj) {
        if (obj == null) {
            cVar.y();
            return;
        }
        cVar.c();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f11895b.d(cVar, Array.get(obj, i10));
        }
        cVar.i();
    }
}
