package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: dip  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dip implements View.OnClickListener {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dip(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.b != 0) {
            din dinVar = ((dit) this.a).j;
            int i = dinVar.d;
            if (i == -1) {
                ((lpe) ((lpe) dit.a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner", "updateDisplayId", 1102, "AbstractCaptionOverlayLifecycleOwner.java")).s("updateDisplayId(): only default display is available");
                return;
            } else {
                dinVar.b.j(i);
                return;
            }
        }
        ((dis) this.a).d(true);
    }
}
