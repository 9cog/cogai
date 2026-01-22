package z1;

import android.view.ViewGroup;
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f16689a;

    /* renamed from: b  reason: collision with root package name */
    private Runnable f16690b;

    public static k b(ViewGroup viewGroup) {
        return (k) viewGroup.getTag(i.transition_current_scene);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(ViewGroup viewGroup, k kVar) {
        viewGroup.setTag(i.transition_current_scene, kVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f16689a) != this || (runnable = this.f16690b) == null) {
            return;
        }
        runnable.run();
    }
}
