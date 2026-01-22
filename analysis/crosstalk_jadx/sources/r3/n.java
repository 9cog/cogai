package r3;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class n implements f5.b {

    /* renamed from: d  reason: collision with root package name */
    private static final e5.d f14575d = new e5.d() { // from class: r3.m
        @Override // e5.d
        public final void a(Object obj, Object obj2) {
            e5.e eVar = (e5.e) obj2;
            int i10 = n.f14576e;
            throw new e5.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f14576e = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Map f14577a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map f14578b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final e5.d f14579c = f14575d;

    @Override // f5.b
    public final /* bridge */ /* synthetic */ f5.b a(Class cls, e5.d dVar) {
        this.f14577a.put(cls, dVar);
        this.f14578b.remove(cls);
        return this;
    }

    public final o b() {
        return new o(new HashMap(this.f14577a), new HashMap(this.f14578b), this.f14579c);
    }
}
