package defpackage;
/* compiled from: PG */
/* renamed from: djq  reason: default package */
/* loaded from: classes.dex */
public final class djq extends div {
    private static final lph b = flc.a;
    private boolean c;

    public djq(diu diuVar) {
        super(diuVar);
        this.c = true;
    }

    @Override // defpackage.div
    public final synchronized void e() {
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsVisibilityManager", "recordStreamStart", 35, "CallCaptionsVisibilityManager.java")).J("CallCaptionsVisibilityManager::recordStreamStart(). Active: %s. Visible: %s", this.c, this.a);
        this.c = true;
    }

    @Override // defpackage.div
    public final synchronized void f() {
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsVisibilityManager", "recordStreamStop", 44, "CallCaptionsVisibilityManager.java")).J("CallCaptionsVisibilityManager::recordStreamStop(). Active: %s. Visible: %s", this.c, this.a);
        b();
        this.c = false;
    }

    @Override // defpackage.div
    public final void h() {
        synchronized (this) {
            if (!this.c) {
                return;
            }
            super.h();
        }
    }

    @Override // defpackage.div
    public final synchronized void i(int i) {
        if (!this.c) {
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallCaptionsVisibilityManager", "recordCaptionUpdate", 56, "CallCaptionsVisibilityManager.java")).s("CallCaptionsVisibilityManager::recordCaptionUpdate(): Ignoring caption update, call not active.");
        } else if (i == 1) {
            g();
        }
    }

    @Override // defpackage.div
    public final void c() {
    }

    @Override // defpackage.div
    public final void d() {
    }
}
