package defpackage;

import android.view.View;
import android.view.Window;
/* compiled from: PG */
/* renamed from: no  reason: default package */
/* loaded from: classes.dex */
class no extends nn {
    @Override // defpackage.nm, defpackage.a
    public void ah(oa oaVar, oa oaVar2, Window window, View view, boolean z, boolean z2) {
        ogo.e(oaVar, "statusBarStyle");
        ogo.e(oaVar2, "navigationBarStyle");
        ogo.e(window, "window");
        ogo.e(view, "view");
        wo.c(window);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        bdx bdxVar = new bdx(window);
        bdxVar.u(!z);
        bdxVar.t(true ^ z2);
    }
}
