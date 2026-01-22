package e7;

import f7.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final f7.k f8408a;

    /* renamed from: b  reason: collision with root package name */
    private u6.a f8409b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, List<k.d>> f8410c;

    /* renamed from: d  reason: collision with root package name */
    final k.c f8411d;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            String str;
            if (c.this.f8409b == null) {
                return;
            }
            String str2 = jVar.f8863a;
            Map map = (Map) jVar.b();
            r6.b.f("DeferredComponentChannel", "Received '" + str2 + "' message.");
            int intValue = ((Integer) map.get("loadingUnitId")).intValue();
            String str3 = (String) map.get("componentName");
            str2.hashCode();
            char c10 = 65535;
            switch (str2.hashCode()) {
                case -1004447972:
                    if (str2.equals("uninstallDeferredComponent")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 399701758:
                    if (str2.equals("getDeferredComponentInstallState")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 520962947:
                    if (str2.equals("installDeferredComponent")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    c.this.f8409b.c(intValue, str3);
                    str = null;
                    break;
                case 1:
                    str = c.this.f8409b.b(intValue, str3);
                    break;
                case 2:
                    c.this.f8409b.a(intValue, str3);
                    if (!c.this.f8410c.containsKey(str3)) {
                        c.this.f8410c.put(str3, new ArrayList());
                    }
                    ((List) c.this.f8410c.get(str3)).add(dVar);
                    return;
                default:
                    dVar.notImplemented();
                    return;
            }
            dVar.success(str);
        }
    }

    public c(t6.a aVar) {
        a aVar2 = new a();
        this.f8411d = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/deferredcomponent", f7.s.f8878b);
        this.f8408a = kVar;
        kVar.e(aVar2);
        this.f8409b = r6.a.e().a();
        this.f8410c = new HashMap();
    }

    public void c(u6.a aVar) {
        this.f8409b = aVar;
    }
}
