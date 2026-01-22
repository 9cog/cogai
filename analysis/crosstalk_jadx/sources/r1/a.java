package r1;

import android.media.session.MediaSessionManager$RemoteUserInfo;
import android.os.Build;
import android.text.TextUtils;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    b f14103a;

    public a(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        String a10 = c.a(mediaSessionManager$RemoteUserInfo);
        if (a10 == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(a10)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        this.f14103a = new c(mediaSessionManager$RemoteUserInfo);
    }

    public a(String str, int i10, int i11) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        this.f14103a = Build.VERSION.SDK_INT >= 28 ? new c(str, i10, i11) : new d(str, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f14103a.equals(((a) obj).f14103a);
        }
        return false;
    }

    public int hashCode() {
        return this.f14103a.hashCode();
    }
}
