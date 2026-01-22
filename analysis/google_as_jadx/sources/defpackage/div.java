package defpackage;
/* compiled from: PG */
/* renamed from: div  reason: default package */
/* loaded from: classes.dex */
public abstract class div {
    private static final lph b = flc.a;
    private final diu c;
    protected volatile boolean a = false;
    private volatile boolean d = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public div(diu diuVar) {
        this.c = diuVar;
    }

    public void a() {
        synchronized (this) {
            if (!this.a) {
                ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/BaseCaptionsVisibilityManager", "forceHide", 88, "BaseCaptionsVisibilityManager.java")).s("forceHide(): Called when not visible, this scenario isn't supported and is ignored.");
                return;
            }
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/BaseCaptionsVisibilityManager", "forceHide", 93, "BaseCaptionsVisibilityManager.java")).s("forceHide(): Hiding the captions box and blocking until unforced");
            this.d = true;
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b() {
        synchronized (this) {
            if (!this.a) {
                return;
            }
            this.a = false;
            boolean z = this.d;
            if (z) {
                this.c.a();
            } else {
                this.c.b();
            }
        }
    }

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract void f();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void g() {
        synchronized (this) {
            if (this.d) {
                ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/BaseCaptionsVisibilityManager", "show", 121, "BaseCaptionsVisibilityManager.java")).s("show(): called after forceHide, not showing");
            } else if (this.a) {
            } else {
                this.a = true;
                this.c.c();
            }
        }
    }

    public void h() {
        synchronized (this) {
            if (!this.d) {
                ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/BaseCaptionsVisibilityManager", "unforceHide", 103, "BaseCaptionsVisibilityManager.java")).s("unforceHide(): forceHide is false, ignoring.");
                return;
            }
            ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/BaseCaptionsVisibilityManager", "unforceHide", 107, "BaseCaptionsVisibilityManager.java")).s("unforceHide(): Unforcing hide of the captions box");
            this.d = false;
            g();
        }
    }

    public abstract void i(int i);
}
