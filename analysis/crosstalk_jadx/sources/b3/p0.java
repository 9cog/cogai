package b3;

import android.app.PendingIntent;
import android.os.Bundle;
/* loaded from: classes.dex */
abstract class p0 extends x0 {

    /* renamed from: d  reason: collision with root package name */
    public final int f5672d;

    /* renamed from: e  reason: collision with root package name */
    public final Bundle f5673e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ c f5674f;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(c cVar, int i10, Bundle bundle) {
        super(cVar, Boolean.TRUE);
        this.f5674f = cVar;
        this.f5672d = i10;
        this.f5673e = bundle;
    }

    @Override // b3.x0
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f5672d != 0) {
            this.f5674f.g0(1, null);
            Bundle bundle = this.f5673e;
            f(new y2.a(this.f5672d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else if (g()) {
        } else {
            this.f5674f.g0(1, null);
            f(new y2.a(8, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b3.x0
    public final void b() {
    }

    protected abstract void f(y2.a aVar);

    protected abstract boolean g();
}
