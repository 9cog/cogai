package e7;

import f7.k;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8417a;

    /* renamed from: b  reason: collision with root package name */
    private b f8418b;

    /* renamed from: c  reason: collision with root package name */
    public final k.c f8419c;

    /* loaded from: classes.dex */
    class a implements k.c {

        /* renamed from: e  reason: collision with root package name */
        Map<Long, Long> f8420e = new HashMap();

        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            if (f.this.f8418b != null) {
                String str = jVar.f8863a;
                str.hashCode();
                if (!str.equals("getKeyboardState")) {
                    dVar.notImplemented();
                    return;
                }
                try {
                    this.f8420e = f.this.f8418b.b();
                } catch (IllegalStateException e10) {
                    dVar.error("error", e10.getMessage(), null);
                }
            }
            dVar.success(this.f8420e);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        Map<Long, Long> b();
    }

    public f(f7.c cVar) {
        a aVar = new a();
        this.f8419c = aVar;
        f7.k kVar = new f7.k(cVar, "flutter/keyboard", f7.s.f8878b);
        this.f8417a = kVar;
        kVar.e(aVar);
    }

    public void b(b bVar) {
        this.f8418b = bVar;
    }
}
