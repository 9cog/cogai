package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ckf  reason: default package */
/* loaded from: classes.dex */
public final class ckf extends bjo implements ckh {
    public ckf(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadFinishedListener");
    }

    @Override // defpackage.ckh
    public final void e(String str) {
        Parcel a = a();
        a.writeString(str);
        z(1, a);
    }
}
