package a3;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;
/* loaded from: classes.dex */
final class g0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f71e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ String f72f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ h0 f73g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g0(h0 h0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f73g = h0Var;
        this.f71e = lifecycleCallback;
        this.f72f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        h0 h0Var = this.f73g;
        i10 = h0Var.f76f;
        if (i10 > 0) {
            LifecycleCallback lifecycleCallback = this.f71e;
            bundle = h0Var.f77g;
            if (bundle != null) {
                String str = this.f72f;
                bundle3 = h0Var.f77g;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
        i11 = this.f73g.f76f;
        if (i11 >= 2) {
            this.f71e.j();
        }
        i12 = this.f73g.f76f;
        if (i12 >= 3) {
            this.f71e.h();
        }
        i13 = this.f73g.f76f;
        if (i13 >= 4) {
            this.f71e.k();
        }
        i14 = this.f73g.f76f;
        if (i14 >= 5) {
            this.f71e.g();
        }
    }
}
