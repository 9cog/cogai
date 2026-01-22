package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public enum FeedbackParcelables$SuggestionAction implements Parcelable {
    SUGGESTION_ACTION_UNKNOWN(0),
    SUGGESTION_ACTION_CLICKED(1),
    SUGGESTION_ACTION_DISMISSED(2),
    SUGGESTION_ACTION_SHOWN(3),
    SUGGESTION_ACTION_EXPANDED(4);
    
    public static final Parcelable.Creator CREATOR = new frg(19);
    public final int value;

    FeedbackParcelables$SuggestionAction(int i) {
        this.value = i;
    }

    public static FeedbackParcelables$SuggestionAction create(int i) {
        if (i == 0) {
            return SUGGESTION_ACTION_UNKNOWN;
        }
        if (i == 1) {
            return SUGGESTION_ACTION_CLICKED;
        }
        if (i == 2) {
            return SUGGESTION_ACTION_DISMISSED;
        }
        if (i == 3) {
            return SUGGESTION_ACTION_SHOWN;
        }
        if (i == 4) {
            return SUGGESTION_ACTION_EXPANDED;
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

    public static FeedbackParcelables$SuggestionAction create(Parcel parcel) {
        return create(parcel.readInt());
    }
}
