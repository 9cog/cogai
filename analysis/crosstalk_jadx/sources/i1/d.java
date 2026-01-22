package i1;

import java.util.Map;
import kotlin.jvm.internal.k;
import p7.e0;
/* loaded from: classes.dex */
public abstract class d {

    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f9674a;

        public a(String name) {
            k.e(name, "name");
            this.f9674a = name;
        }

        public final String a() {
            return this.f9674a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return k.a(this.f9674a, ((a) obj).f9674a);
            }
            return false;
        }

        public int hashCode() {
            return this.f9674a.hashCode();
        }

        public String toString() {
            return this.f9674a;
        }
    }

    /* loaded from: classes.dex */
    public static final class b<T> {

        /* renamed from: a  reason: collision with root package name */
        private final a<T> f9675a;

        /* renamed from: b  reason: collision with root package name */
        private final T f9676b;

        public final a<T> a() {
            return this.f9675a;
        }

        public final T b() {
            return this.f9676b;
        }
    }

    public abstract Map<a<?>, Object> a();

    public abstract <T> T b(a<T> aVar);

    public final i1.a c() {
        Map n10;
        n10 = e0.n(a());
        return new i1.a(n10, false);
    }

    public final d d() {
        Map n10;
        n10 = e0.n(a());
        return new i1.a(n10, true);
    }
}
