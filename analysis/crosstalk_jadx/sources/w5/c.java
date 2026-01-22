package w5;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map f15891a = new HashMap();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Class f15892a;

        /* renamed from: b  reason: collision with root package name */
        private final j5.b f15893b;

        public <RemoteT extends b> a(Class<RemoteT> cls, j5.b<Object> bVar) {
            this.f15892a = cls;
            this.f15893b = bVar;
        }

        final j5.b a() {
            return this.f15893b;
        }

        final Class b() {
            return this.f15892a;
        }
    }

    public c(Set<a> set) {
        for (a aVar : set) {
            this.f15891a.put(aVar.b(), aVar.a());
        }
    }
}
