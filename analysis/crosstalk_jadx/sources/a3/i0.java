package a3;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;
/* loaded from: classes.dex */
final class i0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f78e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ String f79f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ j0 f80g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(j0 j0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f80g = j0Var;
        this.f78e = lifecycleCallback;
        this.f79f = str;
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
        j0 j0Var = this.f80g;
        i10 = j0Var.f83i0;
        if (i10 > 0) {
            LifecycleCallback lifecycleCallback = this.f78e;
            bundle = j0Var.f84j0;
            if (bundle != null) {
                String str = this.f79f;
                bundle3 = j0Var.f84j0;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
        i11 = this.f80g.f83i0;
        if (i11 >= 2) {
            this.f78e.j();
        }
        i12 = this.f80g.f83i0;
        if (i12 >= 3) {
            this.f78e.h();
        }
        i13 = this.f80g.f83i0;
        if (i13 >= 4) {
            this.f78e.k();
        }
        i14 = this.f80g.f83i0;
        if (i14 >= 5) {
            this.f78e.g();
        }
    }
}
