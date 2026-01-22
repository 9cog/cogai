package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$ContentGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$Contents;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ContentParcelables$Selection;
/* compiled from: PG */
/* renamed from: fre  reason: default package */
/* loaded from: classes.dex */
public final class fre implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public fre(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return new ContentParcelables$Selection(parcel);
            }
            return new ContentParcelables$ContentGroup(parcel);
        }
        return new ContentParcelables$Contents(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return new ContentParcelables$Selection[i];
            }
            return new ContentParcelables$ContentGroup[i];
        }
        return new ContentParcelables$Contents[i];
    }
}
