package defpackage;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
/* compiled from: PG */
/* renamed from: kim  reason: default package */
/* loaded from: classes.dex */
public final class kim implements yb {
    final /* synthetic */ SwipeDismissBehavior a;

    public kim(SwipeDismissBehavior swipeDismissBehavior) {
        this.a = swipeDismissBehavior;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (r0 == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    @Override // defpackage.yb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(View view) {
        boolean z;
        int width;
        pac pacVar;
        boolean z2 = false;
        if (!this.a.ae(view)) {
            return false;
        }
        if (view.getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        int i = this.a.c;
        if (i != 0) {
            z2 = z;
        }
        if (i != 1 || z2) {
            width = view.getWidth();
            int i2 = wt.a;
            view.offsetLeftAndRight(width);
            view.setAlpha(0.0f);
            pacVar = this.a.f;
            if (pacVar != null) {
                pacVar.d(view);
            }
            return true;
        }
        width = -view.getWidth();
        int i22 = wt.a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        pacVar = this.a.f;
        if (pacVar != null) {
        }
        return true;
    }
}
