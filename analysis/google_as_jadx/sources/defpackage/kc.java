package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kc  reason: default package */
/* loaded from: classes.dex */
public final class kc implements View.OnTouchListener {
    final /* synthetic */ ke a;

    public kc(ke keVar) {
        this.a = keVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0) {
            PopupWindow popupWindow = this.a.r;
            if (popupWindow != null && popupWindow.isShowing() && x >= 0 && x < this.a.r.getWidth() && y >= 0 && y < this.a.r.getHeight()) {
                ke keVar = this.a;
                keVar.p.postDelayed(keVar.o, 250L);
                return false;
            }
            return false;
        } else if (action == 1) {
            ke keVar2 = this.a;
            keVar2.p.removeCallbacks(keVar2.o);
            return false;
        } else {
            return false;
        }
    }
}
