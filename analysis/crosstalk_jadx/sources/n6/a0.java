package n6;

import n6.z;
/* loaded from: classes.dex */
public final class a0 implements f7.p {

    /* renamed from: e  reason: collision with root package name */
    private final z.b f12012e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12013f;

    public a0(z.b resultCallback) {
        kotlin.jvm.internal.k.e(resultCallback, "resultCallback");
        this.f12012e = resultCallback;
    }

    @Override // f7.p
    public boolean onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.k.e(permissions, "permissions");
        kotlin.jvm.internal.k.e(grantResults, "grantResults");
        if (this.f12013f || i10 != 1926) {
            return false;
        }
        this.f12013f = true;
        if ((grantResults.length == 0) || grantResults[0] != 0) {
            this.f12012e.a("CameraAccessDenied", "Camera access permission was denied.");
        } else {
            this.f12012e.a(null, null);
        }
        return true;
    }
}
