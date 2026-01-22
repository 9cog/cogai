package f3;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
final class t extends b {

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ AtomicReference f8823f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ w3.m f8824g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ e3.a f8825h;

    /* renamed from: i  reason: collision with root package name */
    final /* synthetic */ v f8826i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(v vVar, AtomicReference atomicReference, w3.m mVar, e3.a aVar) {
        this.f8826i = vVar;
        this.f8823f = atomicReference;
        this.f8824g = mVar;
        this.f8825h = aVar;
    }

    @Override // f3.b, f3.h
    public final void S(Status status, e3.g gVar) {
        if (gVar != null) {
            this.f8823f.set(gVar);
        }
        a3.k.c(status, null, this.f8824g);
        if (!status.f() || (gVar != null && gVar.c())) {
            this.f8826i.l(com.google.android.gms.common.api.internal.d.c(this.f8825h, e3.a.class.getSimpleName()), 27306);
        }
    }
}
