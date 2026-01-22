package com.google.mlkit.vision.common.internal;

import b3.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map f8223a = new HashMap();

    /* renamed from: com.google.mlkit.vision.common.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0098a {

        /* renamed from: a  reason: collision with root package name */
        private final Class f8224a;

        /* renamed from: b  reason: collision with root package name */
        private final j5.b f8225b;

        /* renamed from: c  reason: collision with root package name */
        private final int f8226c;

        final int a() {
            return this.f8226c;
        }

        final j5.b b() {
            return this.f8225b;
        }

        final Class c() {
            return this.f8224a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0098a c0098a = (C0098a) it.next();
            Class c10 = c0098a.c();
            if (!this.f8223a.containsKey(c10) || c0098a.a() >= ((Integer) r.k((Integer) hashMap.get(c10))).intValue()) {
                this.f8223a.put(c10, c0098a.b());
                hashMap.put(c10, Integer.valueOf(c0098a.a()));
            }
        }
    }
}
