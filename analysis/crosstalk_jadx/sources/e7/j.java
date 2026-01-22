package e7;

import f7.k;
import java.util.HashMap;
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8435a;

    /* renamed from: b  reason: collision with root package name */
    private final k.c f8436b;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            dVar.success(null);
        }
    }

    public j(t6.a aVar) {
        a aVar2 = new a();
        this.f8436b = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/navigation", f7.g.f8862a);
        this.f8435a = kVar;
        kVar.e(aVar2);
    }

    public void a() {
        r6.b.f("NavigationChannel", "Sending message to pop route.");
        this.f8435a.c("popRoute", null);
    }

    public void b(String str) {
        r6.b.f("NavigationChannel", "Sending message to push route information '" + str + "'");
        HashMap hashMap = new HashMap();
        hashMap.put("location", str);
        this.f8435a.c("pushRouteInformation", hashMap);
    }

    public void c(String str) {
        r6.b.f("NavigationChannel", "Sending message to set initial route to '" + str + "'");
        this.f8435a.c("setInitialRoute", str);
    }
}
