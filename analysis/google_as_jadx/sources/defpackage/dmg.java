package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
/* compiled from: PG */
/* renamed from: dmg  reason: default package */
/* loaded from: classes.dex */
public final class dmg {
    private static final lph c = flc.a;
    public final WindowManager a;
    public final dkk b;

    public dmg(WindowManager windowManager, dkk dkkVar) {
        this.a = windowManager;
        this.b = dkkVar;
    }

    public static WindowManager.LayoutParams b(Context context, int i, int i2, int i3, int i4) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i3, -2, 2038, i4 | 256, -3);
        layoutParams.gravity = 51;
        layoutParams.x = i;
        layoutParams.y = i2;
        layoutParams.layoutInDisplayCutoutMode = 2;
        int i5 = us.a;
        if (context.checkSelfPermission("android.permission.SYSTEM_APPLICATION_OVERLAY") == 0) {
            layoutParams.setSystemApplicationOverlay(true);
        }
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(View view) {
        if (view.getParent() == null) {
            ((lpe) ((lpe) c.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/WindowViewController", "removeView", 100, "WindowViewController.java")).s("removeView(): View was not in WindowManager");
            return;
        }
        this.a.removeView(view);
        dkk dkkVar = this.b;
        View view2 = dkkVar.e;
        if (view2 != null && view2.getParent() != null) {
            dkkVar.d.removeView(dkkVar.e);
            dkkVar.e = null;
            return;
        }
        ((lpe) dkk.a.l().j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsDismissViewController", "tryToRemoveDismissView", 147, "CaptionsDismissViewController.java")).s("tryToRemoveDismissView() dismiss already removed.");
    }
}
