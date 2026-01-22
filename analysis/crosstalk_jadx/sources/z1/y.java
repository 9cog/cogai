package z1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
/* loaded from: classes.dex */
class y implements z {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f16765a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(View view) {
        this.f16765a = view.getOverlay();
    }

    @Override // z1.z
    public void a(Drawable drawable) {
        this.f16765a.add(drawable);
    }

    @Override // z1.z
    public void b(Drawable drawable) {
        this.f16765a.remove(drawable);
    }
}
