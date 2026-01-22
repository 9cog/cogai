package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class p {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3935b = true;

    /* renamed from: d  reason: collision with root package name */
    private static volatile p f3937d;

    /* renamed from: a  reason: collision with root package name */
    private final Map<a, y.e<?, ?>> f3939a;

    /* renamed from: c  reason: collision with root package name */
    private static final Class<?> f3936c = c();

    /* renamed from: e  reason: collision with root package name */
    static final p f3938e = new p(true);

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Object f3940a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3941b;

        a(Object obj, int i10) {
            this.f3940a = obj;
            this.f3941b = i10;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.f3940a == aVar.f3940a && this.f3941b == aVar.f3941b;
            }
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f3940a) * 65535) + this.f3941b;
        }
    }

    p() {
        this.f3939a = new HashMap();
    }

    p(boolean z9) {
        this.f3939a = Collections.emptyMap();
    }

    public static p b() {
        p pVar = f3937d;
        if (pVar == null) {
            synchronized (p.class) {
                pVar = f3937d;
                if (pVar == null) {
                    pVar = f3935b ? o.a() : f3938e;
                    f3937d = pVar;
                }
            }
        }
        return pVar;
    }

    static Class<?> c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public <ContainingType extends r0> y.e<ContainingType, ?> a(ContainingType containingtype, int i10) {
        return (y.e<ContainingType, ?>) this.f3939a.get(new a(containingtype, i10));
    }
}
