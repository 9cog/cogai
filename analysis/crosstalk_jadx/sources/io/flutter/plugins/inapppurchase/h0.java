package io.flutter.plugins.inapppurchase;

import com.android.billingclient.api.Purchase;
import io.flutter.plugins.inapppurchase.e;
import java.util.List;
/* loaded from: classes.dex */
class h0 implements c2.o {

    /* renamed from: a  reason: collision with root package name */
    private final e.d f10507a;

    /* loaded from: classes.dex */
    class a implements e.b0 {
        a() {
        }

        @Override // io.flutter.plugins.inapppurchase.e.b0
        public void a(Throwable th) {
            r6.b.b("IN_APP_PURCHASE", "onPurchaseUpdated handler error: " + th);
        }

        @Override // io.flutter.plugins.inapppurchase.e.b0
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(e.d dVar) {
        this.f10507a = dVar;
    }

    @Override // c2.o
    public void a(com.android.billingclient.api.h hVar, List<Purchase> list) {
        this.f10507a.i(new e.u.a().b(i0.c(hVar)).c(i0.l(list)).a(), new a());
    }
}
