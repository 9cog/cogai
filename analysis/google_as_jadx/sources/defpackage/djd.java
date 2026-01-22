package defpackage;

import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
/* compiled from: PG */
/* renamed from: djd  reason: default package */
/* loaded from: classes.dex */
final class djd implements ky {
    final /* synthetic */ djf a;

    public djd(djf djfVar) {
        this.a = djfVar;
    }

    @Override // defpackage.ky
    public final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
        dkp dkpVar = this.a.q;
        if (dkpVar == null) {
            ((lpe) ((lpe) dit.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "handleTouchEvent", 607, "AbstractCaptionOverlayLifecycleOwner.java")).s("handleTouchEvent(): gesture listener is null, ignoring touch");
        } else {
            dkpVar.onTouch(recyclerView, motionEvent);
        }
    }

    @Override // defpackage.ky
    public final boolean k(MotionEvent motionEvent) {
        return true;
    }

    @Override // defpackage.ky
    public final void l() {
    }
}
