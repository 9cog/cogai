package e7;

import f7.k;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8517a;

    /* renamed from: b  reason: collision with root package name */
    private b f8518b;

    /* renamed from: c  reason: collision with root package name */
    public final k.c f8519c;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            if (q.this.f8518b == null) {
                r6.b.f("SpellCheckChannel", "No SpellCheckeMethodHandler registered, call not forwarded to spell check API.");
                return;
            }
            String str = jVar.f8863a;
            Object obj = jVar.f8864b;
            r6.b.f("SpellCheckChannel", "Received '" + str + "' message.");
            str.hashCode();
            if (!str.equals("SpellCheck.initiateSpellCheck")) {
                dVar.notImplemented();
                return;
            }
            try {
                ArrayList arrayList = (ArrayList) obj;
                q.this.f8518b.a((String) arrayList.get(0), (String) arrayList.get(1), dVar);
            } catch (IllegalStateException e10) {
                dVar.error("error", e10.getMessage(), null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(String str, String str2, k.d dVar);
    }

    public q(t6.a aVar) {
        a aVar2 = new a();
        this.f8519c = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/spellcheck", f7.s.f8878b);
        this.f8517a = kVar;
        kVar.e(aVar2);
    }

    public void b(b bVar) {
        this.f8518b = bVar;
    }
}
