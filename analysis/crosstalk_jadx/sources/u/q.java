package u;

import android.hardware.camera2.CaptureRequest;
import java.util.List;
import t.f0;
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15625a;

    public q() {
        this.f15625a = ((f0) t.l.a(f0.class)) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(List<CaptureRequest> list, boolean z9) {
        if (this.f15625a && z9) {
            for (CaptureRequest captureRequest : list) {
                int intValue = ((Integer) captureRequest.get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (intValue == 2 || intValue == 3) {
                    return true;
                }
                while (r3.hasNext()) {
                }
            }
        }
        return false;
    }
}
