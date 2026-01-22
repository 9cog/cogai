package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public enum FeedbackParcelables$ScreenshotOp implements Parcelable {
    OP_UNKNOWN(0),
    RETRIEVE_SMART_ACTIONS(1),
    REQUEST_SMART_ACTIONS(2),
    WAIT_FOR_SMART_ACTIONS(3);
    
    public static final Parcelable.Creator CREATOR = new frg(12);
    public final int value;

    FeedbackParcelables$ScreenshotOp(int i) {
        this.value = i;
    }

    public static FeedbackParcelables$ScreenshotOp create(int i) {
        if (i == 0) {
            return OP_UNKNOWN;
        }
        if (i == 1) {
            return RETRIEVE_SMART_ACTIONS;
        }
        if (i == 2) {
            return REQUEST_SMART_ACTIONS;
        }
        if (i == 3) {
            return WAIT_FOR_SMART_ACTIONS;
        }
        throw new RuntimeException(a.ak(i, "Invalid value: "));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.value);
    }

    public static FeedbackParcelables$ScreenshotOp create(Parcel parcel) {
        return create(parcel.readInt());
    }
}
