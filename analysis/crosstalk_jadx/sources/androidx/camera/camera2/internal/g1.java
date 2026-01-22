package androidx.camera.camera2.internal;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class g1 implements androidx.camera.core.impl.d1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f1802a;

    /* renamed from: b  reason: collision with root package name */
    private final String f1803b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1804c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, Object> f1805d = new HashMap();

    public g1(String str) {
        boolean z9;
        int i10;
        this.f1803b = str;
        try {
            i10 = Integer.parseInt(str);
            z9 = true;
        } catch (NumberFormatException unused) {
            x.r0.k("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z9 = false;
            i10 = -1;
        }
        this.f1802a = z9;
        this.f1804c = i10;
    }
}
