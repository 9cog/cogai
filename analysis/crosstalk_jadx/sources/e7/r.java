package e7;

import java.util.HashMap;
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    public final f7.a<Object> f8521a;

    public r(t6.a aVar) {
        this.f8521a = new f7.a<>(aVar, "flutter/system", f7.f.f8861a);
    }

    public void a() {
        r6.b.f("SystemChannel", "Sending memory pressure warning to Flutter.");
        HashMap hashMap = new HashMap(1);
        hashMap.put("type", "memoryPressure");
        this.f8521a.c(hashMap);
    }
}
