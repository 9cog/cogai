package r1;

import android.media.session.MediaSessionManager$RemoteUserInfo;
/* loaded from: classes.dex */
final class c extends d {

    /* renamed from: d  reason: collision with root package name */
    final MediaSessionManager$RemoteUserInfo f14104d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        super(mediaSessionManager$RemoteUserInfo.getPackageName(), mediaSessionManager$RemoteUserInfo.getPid(), mediaSessionManager$RemoteUserInfo.getUid());
        this.f14104d = mediaSessionManager$RemoteUserInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str, int i10, int i11) {
        super(str, i10, i11);
        this.f14104d = new MediaSessionManager$RemoteUserInfo(str, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(MediaSessionManager$RemoteUserInfo mediaSessionManager$RemoteUserInfo) {
        return mediaSessionManager$RemoteUserInfo.getPackageName();
    }
}
