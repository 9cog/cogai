package n5;

import k5.q;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class e implements x {

    /* renamed from: e  reason: collision with root package name */
    private final m5.c f11903e;

    public e(m5.c cVar) {
        this.f11903e = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w<?> a(m5.c cVar, k5.e eVar, r5.a<?> aVar, l5.b bVar) {
        w<?> mVar;
        Object a10 = cVar.b(r5.a.a(bVar.value())).a();
        boolean nullSafe = bVar.nullSafe();
        if (a10 instanceof w) {
            mVar = (w) a10;
        } else if (a10 instanceof x) {
            mVar = ((x) a10).c(eVar, aVar);
        } else {
            boolean z9 = a10 instanceof q;
            if (!z9 && !(a10 instanceof k5.i)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a10.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            mVar = new m<>(z9 ? (q) a10 : null, a10 instanceof k5.i ? (k5.i) a10 : null, eVar, aVar, null, nullSafe);
            nullSafe = false;
        }
        return (mVar == null || !nullSafe) ? mVar : mVar.a();
    }

    @Override // k5.x
    public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
        l5.b bVar = (l5.b) aVar.c().getAnnotation(l5.b.class);
        if (bVar == null) {
            return null;
        }
        return (w<T>) a(this.f11903e, eVar, aVar, bVar);
    }
}
