package z1;

import android.view.View;
import android.view.WindowId;
/* loaded from: classes.dex */
class o0 implements p0 {

    /* renamed from: a  reason: collision with root package name */
    private final WindowId f16749a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o0(View view) {
        this.f16749a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof o0) && ((o0) obj).f16749a.equals(this.f16749a);
    }

    public int hashCode() {
        return this.f16749a.hashCode();
    }
}
