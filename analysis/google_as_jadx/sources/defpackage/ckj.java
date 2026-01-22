package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: ckj  reason: default package */
/* loaded from: classes.dex */
public final class ckj extends bjp implements ckk {
    final /* synthetic */ cln a;

    public ckj() {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadProgressListener");
    }

    @Override // defpackage.ckk
    public final void e(long j, long j2) {
        this.a.a(j, j2);
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            bjq.b(parcel);
            e(readLong, readLong2);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckj(cln clnVar) {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadProgressListener");
        this.a = clnVar;
    }
}
