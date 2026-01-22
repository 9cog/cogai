package e7;

import f7.k;
import java.util.HashMap;
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8431a;

    /* renamed from: b  reason: collision with root package name */
    private b f8432b;

    /* renamed from: c  reason: collision with root package name */
    private final k.c f8433c;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
            return;
         */
        @Override // f7.k.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onMethodCall(f7.j jVar, k.d dVar) {
            if (i.this.f8432b == null) {
                return;
            }
            String str = jVar.f8863a;
            r6.b.f("MouseCursorChannel", "Received '" + str + "' message.");
            char c10 = 65535;
            try {
                if (str.hashCode() == -1307105544 && str.equals("activateSystemCursor")) {
                    c10 = 0;
                }
                try {
                    i.this.f8432b.a((String) ((HashMap) jVar.f8864b).get("kind"));
                    dVar.success(Boolean.TRUE);
                } catch (Exception e10) {
                    dVar.error("error", "Error when setting cursors: " + e10.getMessage(), null);
                }
            } catch (Exception e11) {
                dVar.error("error", "Unhandled error: " + e11.getMessage(), null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(String str);
    }

    public i(t6.a aVar) {
        a aVar2 = new a();
        this.f8433c = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/mousecursor", f7.s.f8878b);
        this.f8431a = kVar;
        kVar.e(aVar2);
    }

    public void b(b bVar) {
        this.f8432b = bVar;
    }
}
