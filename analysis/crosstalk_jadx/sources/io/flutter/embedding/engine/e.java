package io.flutter.embedding.engine;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    private static volatile e f10018b;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, d> f10019a = new HashMap();

    e() {
    }

    public static e b() {
        if (f10018b == null) {
            synchronized (e.class) {
                if (f10018b == null) {
                    f10018b = new e();
                }
            }
        }
        return f10018b;
    }

    public d a(String str) {
        return this.f10019a.get(str);
    }
}
