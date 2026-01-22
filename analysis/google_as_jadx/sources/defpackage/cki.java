package defpackage;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: PG */
/* renamed from: cki  reason: default package */
/* loaded from: classes.dex */
public final class cki extends bjo implements ckk {
    public cki(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadProgressListener");
    }

    @Override // defpackage.ckk
    public final void e(long j, long j2) {
        Parcel a = a();
        a.writeLong(j);
        a.writeLong(j2);
        z(1, a);
    }
}
