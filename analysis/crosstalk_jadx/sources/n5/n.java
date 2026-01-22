package n5;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import k5.w;
import n5.k;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n<T> extends w<T> {

    /* renamed from: a  reason: collision with root package name */
    private final k5.e f11965a;

    /* renamed from: b  reason: collision with root package name */
    private final w<T> f11966b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f11967c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(k5.e eVar, w<T> wVar, Type type) {
        this.f11965a = eVar;
        this.f11966b = wVar;
        this.f11967c = type;
    }

    private static Type e(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    private static boolean f(w<?> wVar) {
        w<T> e10;
        while ((wVar instanceof l) && (e10 = ((l) wVar).e()) != wVar) {
            wVar = e10;
        }
        return wVar instanceof k.b;
    }

    @Override // k5.w
    public T b(s5.a aVar) {
        return this.f11966b.b(aVar);
    }

    @Override // k5.w
    public void d(s5.c cVar, T t9) {
        w<T> wVar = this.f11966b;
        Type e10 = e(this.f11967c, t9);
        if (e10 != this.f11967c) {
            wVar = this.f11965a.l(r5.a.b(e10));
            if ((wVar instanceof k.b) && !f(this.f11966b)) {
                wVar = this.f11966b;
            }
        }
        wVar.d(cVar, t9);
    }
}
