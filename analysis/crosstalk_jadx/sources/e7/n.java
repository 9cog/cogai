package e7;

import android.content.pm.PackageManager;
import f7.k;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8489a;

    /* renamed from: b  reason: collision with root package name */
    public final PackageManager f8490b;

    /* renamed from: c  reason: collision with root package name */
    private b f8491c;

    /* renamed from: d  reason: collision with root package name */
    public final k.c f8492d;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            if (n.this.f8491c == null) {
                return;
            }
            String str = jVar.f8863a;
            Object obj = jVar.f8864b;
            str.hashCode();
            try {
                if (str.equals("ProcessText.processTextAction")) {
                    ArrayList arrayList = (ArrayList) obj;
                    boolean booleanValue = ((Boolean) arrayList.get(2)).booleanValue();
                    n.this.f8491c.a((String) arrayList.get(0), (String) arrayList.get(1), booleanValue, dVar);
                } else if (!str.equals("ProcessText.queryTextActions")) {
                    dVar.notImplemented();
                } else {
                    dVar.success(n.this.f8491c.b());
                }
            } catch (IllegalStateException e10) {
                dVar.error("error", e10.getMessage(), null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(String str, String str2, boolean z9, k.d dVar);

        Map<String, String> b();
    }

    public n(t6.a aVar, PackageManager packageManager) {
        a aVar2 = new a();
        this.f8492d = aVar2;
        this.f8490b = packageManager;
        f7.k kVar = new f7.k(aVar, "flutter/processtext", f7.s.f8878b);
        this.f8489a = kVar;
        kVar.e(aVar2);
    }

    public void b(b bVar) {
        this.f8491c = bVar;
    }
}
