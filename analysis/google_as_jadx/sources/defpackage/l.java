package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: l  reason: default package */
/* loaded from: classes.dex */
public final class l extends ca {
    public final m a;

    public l(m mVar) {
        ogo.e(mVar, "animationInfo");
        this.a = mVar;
    }

    @Override // defpackage.ca
    public final void a(ViewGroup viewGroup) {
        ogo.e(viewGroup, "container");
        ce ceVar = this.a.a;
        View view = ceVar.c.P;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        this.a.a.f(this);
        if (bd.V(2)) {
            Objects.toString(ceVar);
        }
    }

    @Override // defpackage.ca
    public final void b(ViewGroup viewGroup) {
        Object obj;
        ogo.e(viewGroup, "container");
        if (this.a.b()) {
            this.a.a.f(this);
            return;
        }
        Context context = viewGroup.getContext();
        m mVar = this.a;
        ce ceVar = mVar.a;
        View view = ceVar.c.P;
        ogo.d(context, "context");
        csx a = mVar.a(context);
        if (a != null && (obj = a.b) != null) {
            if (ceVar.a != cd.REMOVED) {
                view.startAnimation((Animation) obj);
                this.a.a.f(this);
                return;
            }
            viewGroup.startViewTransition(view);
            ai aiVar = new ai((Animation) obj, viewGroup, view);
            aiVar.setAnimationListener(new k(ceVar, viewGroup, view, this));
            view.startAnimation(aiVar);
            if (bd.V(2)) {
                Objects.toString(ceVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
