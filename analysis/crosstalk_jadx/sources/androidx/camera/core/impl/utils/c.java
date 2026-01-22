package androidx.camera.core.impl.utils;

import x.r0;
/* loaded from: classes.dex */
public final class c {
    public static int a(int i10, int i11, boolean z9) {
        int i12 = (z9 ? (i11 - i10) + 360 : i11 + i10) % 360;
        if (r0.f("CameraOrientationUtil")) {
            r0.a("CameraOrientationUtil", String.format("getRelativeImageRotation: destRotationDegrees=%s, sourceRotationDegrees=%s, isOppositeFacing=%s, result=%s", Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z9), Integer.valueOf(i12)));
        }
        return i12;
    }

    public static int b(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return 270;
                    }
                    throw new IllegalArgumentException("Unsupported surface rotation: " + i10);
                }
                return 180;
            }
            return 90;
        }
        return 0;
    }
}
