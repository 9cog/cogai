package androidx.lifecycle;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, f0> f4621a = new LinkedHashMap();

    public final void a() {
        for (f0 f0Var : this.f4621a.values()) {
            f0Var.a();
        }
        this.f4621a.clear();
    }

    public final f0 b(String key) {
        kotlin.jvm.internal.k.e(key, "key");
        return this.f4621a.get(key);
    }

    public final Set<String> c() {
        return new HashSet(this.f4621a.keySet());
    }

    public final void d(String key, f0 viewModel) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(viewModel, "viewModel");
        f0 put = this.f4621a.put(key, viewModel);
        if (put != null) {
            put.d();
        }
    }
}
