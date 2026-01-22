package u;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import r.a;
/* loaded from: classes.dex */
public class j {
    @SuppressLint({"NewApi"})
    public void a(int i10, a.C0202a c0202a) {
        CaptureRequest.Key key;
        Boolean bool;
        if (((t.v) t.l.a(t.v.class)) == null) {
            return;
        }
        if (i10 == 0) {
            key = CaptureRequest.CONTROL_ENABLE_ZSL;
            bool = Boolean.TRUE;
        } else if (i10 != 1) {
            return;
        } else {
            key = CaptureRequest.CONTROL_ENABLE_ZSL;
            bool = Boolean.FALSE;
        }
        c0202a.e(key, bool);
    }
}
