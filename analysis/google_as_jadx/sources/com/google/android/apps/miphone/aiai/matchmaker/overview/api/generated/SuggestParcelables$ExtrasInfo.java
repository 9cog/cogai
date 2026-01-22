package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SuggestParcelables$ExtrasInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frk(8);
    public boolean containsBitmaps;
    public boolean containsPendingIntents;

    private SuggestParcelables$ExtrasInfo() {
    }

    public static SuggestParcelables$ExtrasInfo create() {
        return new SuggestParcelables$ExtrasInfo();
    }

    private void readFromParcel(Parcel parcel) {
        boolean z;
        boolean z2 = false;
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.containsPendingIntents = z;
        if (parcel.readByte() == 1) {
            z2 = true;
        }
        this.containsBitmaps = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.containsPendingIntents) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.containsBitmaps) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
    }

    public SuggestParcelables$ExtrasInfo(Parcel parcel) {
        readFromParcel(parcel);
    }
}
