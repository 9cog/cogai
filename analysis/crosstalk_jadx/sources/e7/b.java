package e7;

import f7.k;
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8405a;

    /* renamed from: b  reason: collision with root package name */
    private final k.c f8406b;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            dVar.success(null);
        }
    }

    public b(t6.a aVar) {
        a aVar2 = new a();
        this.f8406b = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/backgesture", f7.s.f8878b);
        this.f8405a = kVar;
        kVar.e(aVar2);
    }
}
