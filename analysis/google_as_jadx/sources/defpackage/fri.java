package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.InteractionContextParcelables$InteractionContext;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.InteractionContextParcelables$InteractionEvent;
/* compiled from: PG */
/* renamed from: fri  reason: default package */
/* loaded from: classes.dex */
public final class fri implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public fri(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        if (this.a != 0) {
            return new InteractionContextParcelables$InteractionContext(parcel);
        }
        return new InteractionContextParcelables$InteractionEvent(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        if (this.a != 0) {
            return new InteractionContextParcelables$InteractionContext[i];
        }
        return new InteractionContextParcelables$InteractionEvent[i];
    }
}
