package q6;

import f7.j;
import f7.k;
import x6.a;
/* loaded from: classes.dex */
public class a implements x6.a {

    /* renamed from: e  reason: collision with root package name */
    private k f14053e;

    /* renamed from: q6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0198a implements k.c {
        C0198a() {
        }

        @Override // f7.k.c
        public void onMethodCall(j jVar, k.d dVar) {
            try {
                System.loadLibrary("sqlite3");
                dVar.success(null);
            } catch (Throwable th) {
                dVar.error(th.toString(), null, null);
            }
        }
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        k kVar = new k(bVar.b(), "sqlite3_flutter_libs");
        this.f14053e = kVar;
        kVar.e(new C0198a());
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        k kVar = this.f14053e;
        if (kVar != null) {
            kVar.e(null);
            this.f14053e = null;
        }
    }
}
