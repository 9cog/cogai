package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.g;
import androidx.lifecycle.j;
import androidx.lifecycle.l;
/* loaded from: classes.dex */
class FragmentStateAdapter$5 implements j {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ Handler f5339e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ Runnable f5340f;

    @Override // androidx.lifecycle.j
    public void g(l lVar, g.a aVar) {
        if (aVar == g.a.ON_DESTROY) {
            this.f5339e.removeCallbacks(this.f5340f);
            lVar.getLifecycle().c(this);
        }
    }
}
