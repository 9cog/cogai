package defpackage;

import j$.util.Optional;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dln  reason: default package */
/* loaded from: classes.dex */
public final class dln implements dkq {
    final /* synthetic */ dlo a;
    private final div b;

    public dln(dlo dloVar, div divVar) {
        this.a = dloVar;
        this.b = divVar;
    }

    @Override // defpackage.dkq
    public final void ad(chu chuVar) {
        if (!this.a.k.equals(Optional.of(this.b))) {
            ((lpe) ((lpe) ((lpe) dlo.a.f()).g(30, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityHistoryObserver", "lastCaptionUpdated", 681, "CaptionsUserInterfaceManagerImpl.java")).s("lastCaptionUpdated(): ignoring since active overlay changed");
        } else {
            this.b.i(2);
        }
    }

    @Override // defpackage.dkq
    public final void ae(chu chuVar) {
        if (!this.a.k.equals(Optional.of(this.b))) {
            ((lpe) ((lpe) ((lpe) dlo.a.f()).g(30, TimeUnit.SECONDS)).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityHistoryObserver", "newCaptionAdded", 669, "CaptionsUserInterfaceManagerImpl.java")).s("newCaptionAdded(): ignoring since active overlay changed");
        } else {
            this.b.i(1);
        }
    }
}
