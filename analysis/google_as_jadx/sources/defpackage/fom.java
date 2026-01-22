package defpackage;

import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: fom  reason: default package */
/* loaded from: classes.dex */
final class fom implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        if (createByteArray != null) {
            try {
                return new fon((foo) mnz.parseFrom(foo.a, createByteArray));
            } catch (mor e) {
                throw new ParcelFormatException("Invalid attempt to read InteractionContext proto".concat(e.toString()));
            }
        }
        throw new ParcelFormatException("Invalid attempt to read InteractionContext proto");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new fon[i];
    }
}
