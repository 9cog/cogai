package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.g;
import java.util.Map;
/* loaded from: classes.dex */
class FragmentManager$6 implements androidx.lifecycle.j {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ String f4258e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ k0 f4259f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ androidx.lifecycle.g f4260g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ f0 f4261h;

    @Override // androidx.lifecycle.j
    public void g(androidx.lifecycle.l lVar, g.a aVar) {
        Map map;
        Map map2;
        if (aVar == g.a.ON_START) {
            map2 = this.f4261h.f4307k;
            Bundle bundle = (Bundle) map2.get(this.f4258e);
            if (bundle != null) {
                this.f4259f.a(this.f4258e, bundle);
                this.f4261h.t(this.f4258e);
            }
        }
        if (aVar == g.a.ON_DESTROY) {
            this.f4260g.c(this);
            map = this.f4261h.f4308l;
            map.remove(this.f4258e);
        }
    }
}
