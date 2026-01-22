package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* renamed from: lu  reason: default package */
/* loaded from: classes.dex */
final class lu implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public lu(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        if (this.a != 0) {
            return new lt(parcel);
        }
        return new lv(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        if (this.a != 0) {
            return new lt[i];
        }
        return new lv[i];
    }
}
