package q3;

import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
abstract class m0 implements w1 {

    /* renamed from: e  reason: collision with root package name */
    private transient Set f13290e;

    /* renamed from: f  reason: collision with root package name */
    private transient Map f13291f;

    @Override // q3.w1
    public final Set c() {
        Set set = this.f13290e;
        if (set == null) {
            Set f10 = f();
            this.f13290e = f10;
            return f10;
        }
        return set;
    }

    @Override // q3.w1
    public final Map d() {
        Map map = this.f13291f;
        if (map == null) {
            Map e10 = e();
            this.f13291f = e10;
            return e10;
        }
        return map;
    }

    abstract Map e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w1) {
            return d().equals(((w1) obj).d());
        }
        return false;
    }

    abstract Set f();

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return d().toString();
    }
}
