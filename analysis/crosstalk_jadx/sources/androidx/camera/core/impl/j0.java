package androidx.camera.core.impl;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2339a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, h0> f2340b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Set<h0> f2341c = new HashSet();

    public LinkedHashSet<h0> a() {
        LinkedHashSet<h0> linkedHashSet;
        synchronized (this.f2339a) {
            linkedHashSet = new LinkedHashSet<>(this.f2340b.values());
        }
        return linkedHashSet;
    }

    public void b(d0 d0Var) {
        synchronized (this.f2339a) {
            try {
                try {
                    for (String str : d0Var.a()) {
                        x.r0.a("CameraRepository", "Added camera: " + str);
                        this.f2340b.put(str, d0Var.b(str));
                    }
                } catch (x.s e10) {
                    throw new x.q0(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
