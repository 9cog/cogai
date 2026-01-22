package u;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.x0;
import java.util.List;
import r.a;
import t.h0;
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f15629a;

    public t() {
        this.f15629a = t.l.a(h0.class) != null;
    }

    public q0 a(q0 q0Var) {
        q0.a aVar = new q0.a();
        aVar.r(q0Var.h());
        for (x0 x0Var : q0Var.f()) {
            aVar.f(x0Var);
        }
        aVar.e(q0Var.e());
        a.C0202a c0202a = new a.C0202a();
        c0202a.e(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c0202a.c());
        return aVar.h();
    }

    public boolean b(List<CaptureRequest> list, boolean z9) {
        if (this.f15629a && z9) {
            for (CaptureRequest captureRequest : list) {
                Integer num = (Integer) captureRequest.get(CaptureRequest.FLASH_MODE);
                if (num != null && num.intValue() == 2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
