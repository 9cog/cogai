package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SuggestParcelables$OnScreenRect implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frk(14);
    public float height;
    public float left;
    public float top;
    public float width;

    private SuggestParcelables$OnScreenRect() {
    }

    public static SuggestParcelables$OnScreenRect create() {
        return new SuggestParcelables$OnScreenRect();
    }

    private void readFromParcel(Parcel parcel) {
        this.left = parcel.readFloat();
        this.top = parcel.readFloat();
        this.width = parcel.readFloat();
        this.height = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.left);
        parcel.writeFloat(this.top);
        parcel.writeFloat(this.width);
        parcel.writeFloat(this.height);
    }

    public SuggestParcelables$OnScreenRect(Parcel parcel) {
        readFromParcel(parcel);
    }
}
