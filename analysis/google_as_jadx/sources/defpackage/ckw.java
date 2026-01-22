package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: ckw  reason: default package */
/* loaded from: classes.dex */
final class ckw implements ServiceConnection {
    final /* synthetic */ mbc a;
    final /* synthetic */ Optional b;

    public ckw(mbc mbcVar, Optional optional) {
        this.a = mbcVar;
        this.b = optional;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        ckn cklVar;
        ((lpe) ((lpe) ckz.a.e()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/bind/CaptionsDownloadServiceBindingUtils$1", "onServiceConnected", 33, "CaptionsDownloadServiceBindingUtils.java")).s("onServiceConnected(): Connected to CaptionsDownload Service");
        if (iBinder == null) {
            cklVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadService");
            if (queryLocalInterface instanceof ckn) {
                cklVar = (ckn) queryLocalInterface;
            } else {
                cklVar = new ckl(iBinder);
            }
        }
        this.a.d(new cky(this, cklVar));
        this.b.ifPresent(new Consumer() { // from class: ckv
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lph lphVar = ckz.a;
                IBinder iBinder2 = iBinder;
                try {
                    iBinder2.linkToDeath(new ckx(iBinder2, (pac) obj), 0);
                } catch (RemoteException e) {
                    ((lpe) ((lpe) ((lpe) ckz.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/bind/CaptionsDownloadServiceBindingUtils", "addDeathRecipient", '[', "CaptionsDownloadServiceBindingUtils.java")).s("onServiceConnected(): Error linking death recipient.");
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((lpe) ((lpe) ckz.a.e()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/bind/CaptionsDownloadServiceBindingUtils$1", "onServiceDisconnected", 45, "CaptionsDownloadServiceBindingUtils.java")).s("onServiceConnected(): Disconnected from CaptionsDownload Service");
    }
}
