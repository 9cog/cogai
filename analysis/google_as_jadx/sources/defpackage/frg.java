package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionGroupFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ActionMenuItem;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$Feedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$FeedbackBatch;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$OverviewFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotActionFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotOp;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotOpFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$ScreenshotOpStatus;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SelectionDetail;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SelectionFeedback;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SuggestionAction;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$TaskSnapshotFeedback;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: frg  reason: default package */
/* loaded from: classes.dex */
public final class frg implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public frg(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return FeedbackParcelables$ActionFeedback.ActionInteraction.create(parcel);
            case 1:
                return new FeedbackParcelables$ActionFeedback(parcel);
            case 2:
                return new FeedbackParcelables$ActionGroupFeedback(parcel);
            case 3:
                return FeedbackParcelables$ActionGroupFeedback.ActionGroupInteraction.create(parcel);
            case 4:
                return new FeedbackParcelables$ActionMenuItem(parcel);
            case Barcode.PRODUCT /* 5 */:
                return FeedbackParcelables$ActionMenuItem.ActionMenuItemDisplayMode.create(parcel);
            case Barcode.SMS /* 6 */:
                return new FeedbackParcelables$Feedback(parcel);
            case Barcode.TEXT /* 7 */:
                return new FeedbackParcelables$FeedbackBatch(parcel);
            case 8:
                return new FeedbackParcelables$OverviewFeedback(parcel);
            case Barcode.WIFI /* 9 */:
                return FeedbackParcelables$OverviewFeedback.OverviewInteraction.create(parcel);
            case Barcode.GEO /* 10 */:
                return new FeedbackParcelables$ScreenshotActionFeedback(parcel);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return new FeedbackParcelables$ScreenshotFeedback(parcel);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return FeedbackParcelables$ScreenshotOp.create(parcel);
            case Barcode.BOARDING_PASS /* 13 */:
                return new FeedbackParcelables$ScreenshotOpFeedback(parcel);
            case 14:
                return FeedbackParcelables$ScreenshotOpStatus.create(parcel);
            case 15:
                return new FeedbackParcelables$SelectionDetail(parcel);
            case 16:
                return new FeedbackParcelables$SelectionFeedback(parcel);
            case 17:
                return FeedbackParcelables$SelectionFeedback.SelectionInteraction.create(parcel);
            case 18:
                return FeedbackParcelables$SelectionFeedback.SelectionType.create(parcel);
            case 19:
                return FeedbackParcelables$SuggestionAction.create(parcel);
            default:
                return new FeedbackParcelables$TaskSnapshotFeedback(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new FeedbackParcelables$ActionFeedback.ActionInteraction[i];
            case 1:
                return new FeedbackParcelables$ActionFeedback[i];
            case 2:
                return new FeedbackParcelables$ActionGroupFeedback[i];
            case 3:
                return new FeedbackParcelables$ActionGroupFeedback.ActionGroupInteraction[i];
            case 4:
                return new FeedbackParcelables$ActionMenuItem[i];
            case Barcode.PRODUCT /* 5 */:
                return new FeedbackParcelables$ActionMenuItem.ActionMenuItemDisplayMode[i];
            case Barcode.SMS /* 6 */:
                return new FeedbackParcelables$Feedback[i];
            case Barcode.TEXT /* 7 */:
                return new FeedbackParcelables$FeedbackBatch[i];
            case 8:
                return new FeedbackParcelables$OverviewFeedback[i];
            case Barcode.WIFI /* 9 */:
                return new FeedbackParcelables$OverviewFeedback.OverviewInteraction[i];
            case Barcode.GEO /* 10 */:
                return new FeedbackParcelables$ScreenshotActionFeedback[i];
            case Barcode.CALENDAR_EVENT /* 11 */:
                return new FeedbackParcelables$ScreenshotFeedback[i];
            case Barcode.DRIVER_LICENSE /* 12 */:
                return new FeedbackParcelables$ScreenshotOp[i];
            case Barcode.BOARDING_PASS /* 13 */:
                return new FeedbackParcelables$ScreenshotOpFeedback[i];
            case 14:
                return new FeedbackParcelables$ScreenshotOpStatus[i];
            case 15:
                return new FeedbackParcelables$SelectionDetail[i];
            case 16:
                return new FeedbackParcelables$SelectionFeedback[i];
            case 17:
                return new FeedbackParcelables$SelectionFeedback.SelectionInteraction[i];
            case 18:
                return new FeedbackParcelables$SelectionFeedback.SelectionType[i];
            case 19:
                return new FeedbackParcelables$SuggestionAction[i];
            default:
                return new FeedbackParcelables$TaskSnapshotFeedback[i];
        }
    }
}
