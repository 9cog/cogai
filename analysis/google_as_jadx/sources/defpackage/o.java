package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: o  reason: default package */
/* loaded from: classes.dex */
public final class o extends ca {
    public final m a;
    private AnimatorSet d;

    public o(m mVar) {
        ogo.e(mVar, "animatorInfo");
        this.a = mVar;
    }

    @Override // defpackage.ca
    public final void a(ViewGroup viewGroup) {
        ogo.e(viewGroup, "container");
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            this.a.a.f(this);
            return;
        }
        ce ceVar = this.a.a;
        if (ceVar.f) {
            animatorSet.reverse();
        } else {
            animatorSet.end();
        }
        if (bd.V(2)) {
            Objects.toString(ceVar);
            boolean z = ceVar.f;
        }
    }

    @Override // defpackage.ca
    public final void b(ViewGroup viewGroup) {
        ogo.e(viewGroup, "container");
        ce ceVar = this.a.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            ceVar.f(this);
            return;
        }
        animatorSet.start();
        if (bd.V(2)) {
            Objects.toString(ceVar);
        }
    }

    @Override // defpackage.ca
    public final void c(mx mxVar, ViewGroup viewGroup) {
        ogo.e(mxVar, "backEvent");
        ogo.e(viewGroup, "container");
        ce ceVar = this.a.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            ceVar.f(this);
        } else if (ceVar.c.s) {
            if (bd.V(2)) {
                Objects.toString(ceVar);
            }
            long totalDuration = animatorSet.getTotalDuration();
            long j = mxVar.a * ((float) totalDuration);
            if (j == 0) {
                j = 1;
            }
            if (j == totalDuration) {
                j = (-1) + totalDuration;
            }
            if (bd.V(2)) {
                Objects.toString(animatorSet);
                Objects.toString(ceVar);
            }
            animatorSet.setCurrentPlayTime(j);
        }
    }

    @Override // defpackage.ca
    public final void d(ViewGroup viewGroup) {
        Object obj;
        boolean z;
        ogo.e(viewGroup, "container");
        if (!this.a.b()) {
            Context context = viewGroup.getContext();
            m mVar = this.a;
            ogo.d(context, "context");
            csx a = mVar.a(context);
            if (a != null) {
                obj = a.a;
            } else {
                obj = null;
            }
            this.d = (AnimatorSet) obj;
            ce ceVar = this.a.a;
            ac acVar = ceVar.c;
            if (ceVar.a == cd.GONE) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            View view = acVar.P;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.d;
            if (animatorSet != null) {
                animatorSet.addListener(new n(viewGroup, view, z2, ceVar, this));
            }
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }
    }

    @Override // defpackage.ca
    public final boolean e() {
        return true;
    }
}
