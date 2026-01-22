package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: miu  reason: default package */
/* loaded from: classes.dex */
final class miu implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public miu(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        if (this.a != 0) {
            return new mis(parcel);
        }
        return new miw(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        if (this.a != 0) {
            return new mis[i];
        }
        return new miw[i];
    }
}
