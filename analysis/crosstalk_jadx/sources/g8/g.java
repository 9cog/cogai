package g8;

import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    public static final class a<T> implements c<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterator f9006a;

        public a(Iterator it) {
            this.f9006a = it;
        }

        @Override // g8.c
        public Iterator<T> iterator() {
            return this.f9006a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes.dex */
    static final class b<T> extends l implements y7.l<T, T> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.a<T> f9007e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(y7.a<? extends T> aVar) {
            super(1);
            this.f9007e = aVar;
        }

        @Override // y7.l
        public final T invoke(T it) {
            k.e(it, "it");
            return this.f9007e.invoke();
        }
    }

    public static <T> c<T> a(Iterator<? extends T> it) {
        k.e(it, "<this>");
        return b(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> c<T> b(c<? extends T> cVar) {
        k.e(cVar, "<this>");
        return cVar instanceof g8.a ? cVar : new g8.a(cVar);
    }

    public static <T> c<T> c(y7.a<? extends T> nextFunction) {
        k.e(nextFunction, "nextFunction");
        return b(new g8.b(nextFunction, new b(nextFunction)));
    }
}
