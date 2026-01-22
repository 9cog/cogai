package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
/* compiled from: PG */
/* renamed from: dh  reason: default package */
/* loaded from: classes.dex */
final class dh extends xa {
    final /* synthetic */ di a;

    public dh(di diVar) {
        this.a = diVar;
    }

    @Override // defpackage.xa, defpackage.wz
    public final void a() {
        this.a.a.n.setVisibility(8);
        ds dsVar = this.a.a;
        PopupWindow popupWindow = dsVar.o;
        if (popupWindow != null) {
            popupWindow.dismiss();
        } else if (dsVar.n.getParent() instanceof View) {
            int i = wt.a;
            wl.i((View) this.a.a.n.getParent());
        }
        this.a.a.n.i();
        this.a.a.I.y(null);
        ds dsVar2 = this.a.a;
        dsVar2.I = null;
        ViewGroup viewGroup = dsVar2.s;
        int i2 = wt.a;
        wl.i(viewGroup);
    }
}
