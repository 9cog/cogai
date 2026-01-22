package u;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.camera.core.impl.b2;
import r.a;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Range<Integer> f15606a;

    public a(b2 b2Var) {
        t.a aVar = (t.a) b2Var.b(t.a.class);
        this.f15606a = aVar == null ? null : aVar.b();
    }

    public void a(a.C0202a c0202a) {
        Range<Integer> range = this.f15606a;
        if (range != null) {
            c0202a.e(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
    }
}
