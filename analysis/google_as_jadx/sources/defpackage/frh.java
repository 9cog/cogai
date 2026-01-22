package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$TaskSnapshotFeedback;
/* compiled from: PG */
/* renamed from: frh  reason: default package */
/* loaded from: classes.dex */
public final class frh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return FeedbackParcelables$TaskSnapshotFeedback.TaskSnapshotInteraction.create(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new FeedbackParcelables$TaskSnapshotFeedback.TaskSnapshotInteraction[i];
    }
}
