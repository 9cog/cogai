package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f2281a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Object, z> f2282b = new HashMap();

    public static z a(Object obj) {
        z zVar;
        synchronized (f2281a) {
            zVar = f2282b.get(obj);
        }
        return zVar == null ? z.f2509a : zVar;
    }
}
