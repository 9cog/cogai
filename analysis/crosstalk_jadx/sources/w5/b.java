package w5;

import b3.q;
import java.util.EnumMap;
import java.util.Map;
import p3.d1;
import x5.l;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: d  reason: collision with root package name */
    private static final Map f15886d = new EnumMap(y5.a.class);

    /* renamed from: e  reason: collision with root package name */
    public static final Map f15887e = new EnumMap(y5.a.class);

    /* renamed from: a  reason: collision with root package name */
    private final String f15888a;

    /* renamed from: b  reason: collision with root package name */
    private final y5.a f15889b;

    /* renamed from: c  reason: collision with root package name */
    private final l f15890c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return q.a(this.f15888a, bVar.f15888a) && q.a(this.f15889b, bVar.f15889b) && q.a(this.f15890c, bVar.f15890c);
        }
        return false;
    }

    public int hashCode() {
        return q.b(this.f15888a, this.f15889b, this.f15890c);
    }

    public String toString() {
        d1 a10 = p3.b.a("RemoteModel");
        a10.a("modelName", this.f15888a);
        a10.a("baseModel", this.f15889b);
        a10.a("modelType", this.f15890c);
        return a10.toString();
    }
}
