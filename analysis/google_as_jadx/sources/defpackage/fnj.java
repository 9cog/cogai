package defpackage;

import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: fnj  reason: default package */
/* loaded from: classes.dex */
final class fnj implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        if (createByteArray != null) {
            try {
                return new fnk((fnq) mnz.parseFrom(fnq.a, createByteArray));
            } catch (mor e) {
                throw new ParcelFormatException("Invalid attempt to read Contents proto".concat(e.toString()));
            }
        }
        throw new ParcelFormatException("Invalid attempt to read Contents proto");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new fnk[i];
    }
}
