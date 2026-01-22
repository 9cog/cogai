package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
/* compiled from: PG */
/* renamed from: abe  reason: default package */
/* loaded from: classes.dex */
public class abe extends Service implements abc {
    private final iru a = new iru(this);

    @Override // defpackage.abc
    public final aaz J() {
        return (aaz) this.a.a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ogo.e(intent, "intent");
        this.a.b(aax.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.a.b(aax.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        iru iruVar = this.a;
        iruVar.b(aax.ON_STOP);
        iruVar.b(aax.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        this.a.b(aax.ON_START);
        super.onStart(intent, i);
    }
}
