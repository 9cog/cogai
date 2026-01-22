package e6;

import android.media.Image;
/* loaded from: classes.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Image f8399a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Image image) {
        this.f8399a = image;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Image a() {
        return this.f8399a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Image.Plane[] b() {
        return this.f8399a.getPlanes();
    }
}
