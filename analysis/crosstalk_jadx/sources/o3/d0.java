package o3;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d0 extends t3.y {

    /* renamed from: f  reason: collision with root package name */
    private final z f12277f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(z zVar) {
        this.f12277f = zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void G1() {
        this.f12277f.zza().a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ z H1() {
        return this.f12277f;
    }

    @Override // t3.z
    public final void d0(LocationAvailability locationAvailability) {
        this.f12277f.zza().c(new b0(this, locationAvailability));
    }

    @Override // t3.z
    public final void e() {
        this.f12277f.zza().c(new c0(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final d0 l(com.google.android.gms.common.api.internal.c cVar) {
        this.f12277f.b(cVar);
        return this;
    }

    @Override // t3.z
    public final void z(LocationResult locationResult) {
        this.f12277f.zza().c(new a0(this, locationResult));
    }
}
