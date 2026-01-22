package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f3090a = (IconCompat) aVar.v(remoteActionCompat.f3090a, 1);
        remoteActionCompat.f3091b = aVar.l(remoteActionCompat.f3091b, 2);
        remoteActionCompat.f3092c = aVar.l(remoteActionCompat.f3092c, 3);
        remoteActionCompat.f3093d = (PendingIntent) aVar.r(remoteActionCompat.f3093d, 4);
        remoteActionCompat.f3094e = aVar.h(remoteActionCompat.f3094e, 5);
        remoteActionCompat.f3095f = aVar.h(remoteActionCompat.f3095f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f3090a, 1);
        aVar.D(remoteActionCompat.f3091b, 2);
        aVar.D(remoteActionCompat.f3092c, 3);
        aVar.H(remoteActionCompat.f3093d, 4);
        aVar.z(remoteActionCompat.f3094e, 5);
        aVar.z(remoteActionCompat.f3095f, 6);
    }
}
