package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
final class s1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static CameraCaptureSession.CaptureCallback a(androidx.camera.core.impl.k kVar) {
        if (kVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(kVar, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : m0.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(androidx.camera.core.impl.k kVar, List<CameraCaptureSession.CaptureCallback> list) {
        if (kVar instanceof androidx.camera.core.impl.l) {
            for (androidx.camera.core.impl.k kVar2 : ((androidx.camera.core.impl.l) kVar).d()) {
                b(kVar2, list);
            }
        } else if (kVar instanceof r1) {
            list.add(((r1) kVar).e());
        } else {
            list.add(new q1(kVar));
        }
    }
}
