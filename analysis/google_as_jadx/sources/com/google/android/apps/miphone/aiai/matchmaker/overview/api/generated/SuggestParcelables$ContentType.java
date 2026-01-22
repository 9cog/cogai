package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public enum SuggestParcelables$ContentType implements Parcelable {
    CONTENT_TYPE_UNKNOWN(0),
    CONTENT_TYPE_TEXT(1),
    CONTENT_TYPE_IMAGE(2);
    
    public static final Parcelable.Creator CREATOR = new frk(3);
    public final int value;

    SuggestParcelables$ContentType(int i) {
        this.value = i;
    }

    public static SuggestParcelables$ContentType create(int i) {
        if (i == 0) {
            return CONTENT_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return CONTENT_TYPE_TEXT;
        }
        if (i == 2) {
            return CONTENT_TYPE_IMAGE;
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

    public static SuggestParcelables$ContentType create(Parcel parcel) {
        return create(parcel.readInt());
    }
}
