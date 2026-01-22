package defpackage;

import android.view.View;
import android.view.Window;
/* compiled from: PG */
/* renamed from: nm  reason: default package */
/* loaded from: classes.dex */
class nm extends a {
    public nm() {
        super(null, null);
    }

    @Override // defpackage.a
    public void ah(oa oaVar, oa oaVar2, Window window, View view, boolean z, boolean z2) {
        ogo.e(oaVar, "statusBarStyle");
        ogo.e(oaVar2, "navigationBarStyle");
        ogo.e(window, "window");
        ogo.e(view, "view");
        wo.c(window);
        window.setStatusBarColor(oaVar.a(z));
        window.setNavigationBarColor(oaVar2.a(z2));
        bdx bdxVar = new bdx(window);
        bdxVar.u(!z);
        bdxVar.t(!z2);
    }
}
