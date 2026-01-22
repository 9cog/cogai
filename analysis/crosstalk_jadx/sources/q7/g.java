package q7;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import q7.e;
import y7.p;
/* loaded from: classes.dex */
public interface g {

    /* loaded from: classes.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: q7.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0199a extends l implements p<g, b, g> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0199a f14063e = new C0199a();

            C0199a() {
                super(2);
            }

            @Override // y7.p
            /* renamed from: a */
            public final g invoke(g acc, b element) {
                q7.c cVar;
                k.e(acc, "acc");
                k.e(element, "element");
                g i10 = acc.i(element.getKey());
                h hVar = h.f14064e;
                if (i10 == hVar) {
                    return element;
                }
                e.b bVar = e.f14061d;
                e eVar = (e) i10.b(bVar);
                if (eVar == null) {
                    cVar = new q7.c(i10, element);
                } else {
                    g i11 = i10.i(bVar);
                    if (i11 == hVar) {
                        return new q7.c(element, eVar);
                    }
                    cVar = new q7.c(new q7.c(i11, element), eVar);
                }
                return cVar;
            }
        }

        public static g a(g gVar, g context) {
            k.e(context, "context");
            return context == h.f14064e ? gVar : (g) context.u(gVar, C0199a.f14063e);
        }
    }

    /* loaded from: classes.dex */
    public interface b extends g {

        /* loaded from: classes.dex */
        public static final class a {
            public static <R> R a(b bVar, R r9, p<? super R, ? super b, ? extends R> operation) {
                k.e(operation, "operation");
                return operation.invoke(r9, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> key) {
                k.e(key, "key");
                if (k.a(bVar.getKey(), key)) {
                    k.c(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                    return bVar;
                }
                return null;
            }

            public static g c(b bVar, c<?> key) {
                k.e(key, "key");
                return k.a(bVar.getKey(), key) ? h.f14064e : bVar;
            }

            public static g d(b bVar, g context) {
                k.e(context, "context");
                return a.a(bVar, context);
            }
        }

        @Override // q7.g
        <E extends b> E b(c<E> cVar);

        c<?> getKey();
    }

    /* loaded from: classes.dex */
    public interface c<E extends b> {
    }

    <E extends b> E b(c<E> cVar);

    g i(c<?> cVar);

    g l(g gVar);

    <R> R u(R r9, p<? super R, ? super b, ? extends R> pVar);
}
