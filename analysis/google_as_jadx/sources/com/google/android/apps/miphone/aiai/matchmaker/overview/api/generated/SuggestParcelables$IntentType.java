package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public enum SuggestParcelables$IntentType implements Parcelable {
    DEFAULT(0),
    COPY_TEXT(1),
    SHARE_IMAGE(2),
    LENS(3),
    SAVE(4),
    COPY_IMAGE(5);
    
    public static final Parcelable.Creator CREATOR = new frk(12);
    public final int value;

    SuggestParcelables$IntentType(int i) {
        this.value = i;
    }

    public static SuggestParcelables$IntentType create(int i) {
        if (i == 0) {
            return DEFAULT;
        }
        if (i == 1) {
            return COPY_TEXT;
        }
        if (i == 2) {
            return SHARE_IMAGE;
        }
        if (i == 3) {
            return LENS;
        }
        if (i == 4) {
            return SAVE;
        }
        if (i == 5) {
            return COPY_IMAGE;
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

    public static SuggestParcelables$IntentType create(Parcel parcel) {
        return create(parcel.readInt());
    }
}
