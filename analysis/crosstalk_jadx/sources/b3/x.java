package b3;

import android.os.Bundle;
import z2.a;
/* loaded from: classes.dex */
public class x implements a.d {

    /* renamed from: c  reason: collision with root package name */
    public static final x f5693c = c().a();

    /* renamed from: b  reason: collision with root package name */
    private final String f5694b;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f5695a;

        /* synthetic */ a(a0 a0Var) {
        }

        public x a() {
            return new x(this.f5695a, null);
        }

        public a b(String str) {
            this.f5695a = str;
            return this;
        }
    }

    /* synthetic */ x(String str, b0 b0Var) {
        this.f5694b = str;
    }

    public static a c() {
        return new a(null);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        String str = this.f5694b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            return q.a(this.f5694b, ((x) obj).f5694b);
        }
        return false;
    }

    public final int hashCode() {
        return q.b(this.f5694b);
    }
}
