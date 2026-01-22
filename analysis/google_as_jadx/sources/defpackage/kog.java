package defpackage;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
/* compiled from: PG */
/* renamed from: kog  reason: default package */
/* loaded from: classes.dex */
final class kog implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            kon konVar = (kon) message.obj;
            int i2 = message.arg1;
            if (konVar.i() && konVar.j.getVisibility() == 0) {
                if (konVar.j.c == 1) {
                    ValueAnimator c = konVar.c(1.0f, 0.0f);
                    c.setDuration(konVar.d);
                    c.addListener(new koc(konVar));
                    c.start();
                } else {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setIntValues(0, konVar.b());
                    valueAnimator.setInterpolator(konVar.f);
                    valueAnimator.setDuration(konVar.e);
                    valueAnimator.addListener(new kof(konVar));
                    valueAnimator.addUpdateListener(new kod(konVar, 3));
                    valueAnimator.start();
                }
            } else {
                konVar.j();
            }
            return true;
        }
        kon konVar2 = (kon) message.obj;
        if (konVar2.j.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = konVar2.j.getLayoutParams();
            if (layoutParams instanceof td) {
                td tdVar = (td) layoutParams;
                BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                baseTransientBottomBar$Behavior.g.a = konVar2.s;
                baseTransientBottomBar$Behavior.f = new pac(konVar2, null);
                tdVar.b(baseTransientBottomBar$Behavior);
                tdVar.g = 80;
            }
            kom komVar = konVar2.j;
            ViewGroup viewGroup = konVar2.h;
            komVar.g = true;
            viewGroup.addView(komVar);
            komVar.g = false;
            konVar2.h();
            konVar2.j.setVisibility(4);
        }
        if (konVar2.j.isLaidOut()) {
            konVar2.g();
        } else {
            konVar2.q = true;
        }
        return true;
    }
}
