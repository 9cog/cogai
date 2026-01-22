package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dlm  reason: default package */
/* loaded from: classes.dex */
public final class dlm implements diu {
    final /* synthetic */ dlo a;
    private final /* synthetic */ int b;

    public dlm(dlo dloVar, int i) {
        this.b = i;
        this.a = dloVar;
    }

    @Override // defpackage.diu
    public final void a() {
        if (this.b != 0) {
            ((lpe) ((lpe) dlo.a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1", "onForcedHide", 325, "CaptionsUserInterfaceManagerImpl.java")).s("ConfirmationDialogVisibilityManager::onForcedHide() (unexpected event, ignoring)");
            return;
        }
        ((lpe) ((lpe) dlo.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityCallback", "onForcedHide", 634, "CaptionsUserInterfaceManagerImpl.java")).s("VisibilityCallback::onForcedHide()");
        this.a.m();
        dlo dloVar = this.a;
        if (dloVar.g == 1) {
            return;
        }
        dloVar.d.c(false);
    }

    @Override // defpackage.diu
    public final void b() {
        if (this.b != 0) {
            ((lpe) ((lpe) dlo.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1", "onHide", 311, "CaptionsUserInterfaceManagerImpl.java")).s("ConfirmationDialogVisibilityManager::onHide()");
            dor.a(new Runnable() { // from class: dlk
                @Override // java.lang.Runnable
                public final void run() {
                    dlm dlmVar = dlm.this;
                    dlmVar.a.o.c(2);
                    dlmVar.a.d.c(false);
                }
            });
            return;
        }
        ((lpe) ((lpe) dlo.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityCallback", "onHide", 627, "CaptionsUserInterfaceManagerImpl.java")).s("VisibilityCallback::onHide()");
        this.a.m();
        this.a.d.c(false);
    }

    @Override // defpackage.diu
    public final void c() {
        if (this.b != 0) {
            ((lpe) ((lpe) dlo.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1", "onShow", 296, "CaptionsUserInterfaceManagerImpl.java")).s("ConfirmationDialogVisibilityManager::onShow()");
            if (!this.a.m) {
                ((lpe) ((lpe) dlo.a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1", "onShow", 299, "CaptionsUserInterfaceManagerImpl.java")).s("ConfirmationDialogVisibilityManager::onShow(): Illegal state. Cannot show CallConfirmationDialog when the stream is closed.");
                return;
            } else {
                this.a.d.c(true);
                return;
            }
        }
        ((lpe) ((lpe) dlo.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityCallback", "onShow", 620, "CaptionsUserInterfaceManagerImpl.java")).s("VisibilityCallback::onShow()");
        this.a.b.e(dkc.ACTIVE_VISIBLE);
        this.a.d.c(true);
    }
}
