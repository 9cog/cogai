package o3;

import com.google.android.gms.common.api.internal.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class h implements a3.i, z {

    /* renamed from: a  reason: collision with root package name */
    private final g f12290a;

    /* renamed from: b  reason: collision with root package name */
    private com.google.android.gms.common.api.internal.c f12291b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12292c = true;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ i f12293d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(i iVar, com.google.android.gms.common.api.internal.c cVar, g gVar) {
        this.f12293d = iVar;
        this.f12291b = cVar;
        this.f12290a = gVar;
    }

    @Override // o3.z
    public final void a() {
        c.a<?> b10;
        synchronized (this) {
            this.f12292c = false;
            b10 = this.f12291b.b();
        }
        if (b10 != null) {
            this.f12293d.l(b10, 2441);
        }
    }

    @Override // a3.i
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) {
        c.a b10;
        boolean z9;
        e0 e0Var = (e0) obj;
        w3.m mVar = (w3.m) obj2;
        synchronized (this) {
            b10 = this.f12291b.b();
            z9 = this.f12292c;
            this.f12291b.a();
        }
        if (b10 == null) {
            mVar.c(Boolean.FALSE);
        } else {
            this.f12290a.a(e0Var, b10, z9, mVar);
        }
    }

    @Override // o3.z
    public final synchronized void b(com.google.android.gms.common.api.internal.c cVar) {
        com.google.android.gms.common.api.internal.c cVar2 = this.f12291b;
        if (cVar2 != cVar) {
            cVar2.a();
            this.f12291b = cVar;
        }
    }

    @Override // o3.z
    public final synchronized com.google.android.gms.common.api.internal.c zza() {
        return this.f12291b;
    }
}
