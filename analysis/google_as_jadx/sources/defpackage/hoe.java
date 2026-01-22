package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
/* compiled from: PG */
/* renamed from: hoe  reason: default package */
/* loaded from: classes.dex */
public final class hoe extends bjp implements IInterface {
    final /* synthetic */ ico a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hoe(ico icoVar) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.a = icoVar;
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 2) {
            Status status = (Status) bjq.a(parcel, Status.CREATOR);
            byte[] createByteArray = parcel.createByteArray();
            bjq.b(parcel);
            if (status.b()) {
                try {
                    grx.s(status, (jhk) mnz.parseFrom(jhk.a, createByteArray, mnl.a()), this.a);
                    return true;
                } catch (mor e) {
                    this.a.d(e);
                    return true;
                }
            }
            grx.s(status, null, this.a);
            return true;
        }
        return false;
    }

    public hoe() {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
    }
}
