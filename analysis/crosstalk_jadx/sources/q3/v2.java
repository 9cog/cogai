package q3;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class v2 implements f5.b {

    /* renamed from: d  reason: collision with root package name */
    private static final e5.d f13749d = new e5.d() { // from class: q3.u2
        @Override // e5.d
        public final void a(Object obj, Object obj2) {
            e5.e eVar = (e5.e) obj2;
            int i10 = v2.f13750e;
            throw new e5.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f13750e = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Map f13751a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map f13752b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final e5.d f13753c = f13749d;

    @Override // f5.b
    public final /* bridge */ /* synthetic */ f5.b a(Class cls, e5.d dVar) {
        this.f13751a.put(cls, dVar);
        this.f13752b.remove(cls);
        return this;
    }

    public final w2 b() {
        return new w2(new HashMap(this.f13751a), new HashMap(this.f13752b), this.f13753c);
    }
}
