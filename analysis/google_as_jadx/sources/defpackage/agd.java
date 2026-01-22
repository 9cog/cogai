package defpackage;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
/* compiled from: PG */
/* renamed from: agd  reason: default package */
/* loaded from: classes.dex */
public final class agd extends RemoteCallbackList {
    final /* synthetic */ MultiInstanceInvalidationService a;

    public agd(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final /* bridge */ /* synthetic */ void onCallbackDied(IInterface iInterface, Object obj) {
        ogo.e((afv) iInterface, "callback");
        ogo.e(obj, "cookie");
        this.a.b.remove((Integer) obj);
    }
}
