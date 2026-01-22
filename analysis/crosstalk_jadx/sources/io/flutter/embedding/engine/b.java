package io.flutter.embedding.engine;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static b f9984b;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f9985a = new HashMap();

    b() {
    }

    public static b b() {
        if (f9984b == null) {
            f9984b = new b();
        }
        return f9984b;
    }

    public a a(String str) {
        return this.f9985a.get(str);
    }

    public void c(String str, a aVar) {
        if (aVar != null) {
            this.f9985a.put(str, aVar);
        } else {
            this.f9985a.remove(str);
        }
    }

    public void d(String str) {
        c(str, null);
    }
}
