package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int a;
    public final Map b = new LinkedHashMap();
    public final RemoteCallbackList c = new agd(this);
    private final afw d = new afw(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ogo.e(intent, "intent");
        return this.d;
    }
}
