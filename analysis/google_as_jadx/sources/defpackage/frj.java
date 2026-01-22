package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$ParsedViewHierarchy;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$ViewNode;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.ParserParcelables$WindowNode;
/* compiled from: PG */
/* renamed from: frj  reason: default package */
/* loaded from: classes.dex */
public final class frj implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public frj(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                return new ParserParcelables$WindowNode(parcel);
            }
            return new ParserParcelables$ParsedViewHierarchy(parcel);
        }
        return new ParserParcelables$ViewNode(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return new ParserParcelables$WindowNode[i];
            }
            return new ParserParcelables$ParsedViewHierarchy[i];
        }
        return new ParserParcelables$ViewNode[i];
    }
}
