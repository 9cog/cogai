package z1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
/* loaded from: classes.dex */
class u implements v {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroupOverlay f16763a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(ViewGroup viewGroup) {
        this.f16763a = viewGroup.getOverlay();
    }

    @Override // z1.z
    public void a(Drawable drawable) {
        this.f16763a.add(drawable);
    }

    @Override // z1.z
    public void b(Drawable drawable) {
        this.f16763a.remove(drawable);
    }

    @Override // z1.v
    public void c(View view) {
        this.f16763a.add(view);
    }

    @Override // z1.v
    public void d(View view) {
        this.f16763a.remove(view);
    }
}
