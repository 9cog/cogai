package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class FeedbackParcelables$SelectionDetail implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frg(15);
    public boolean selectionModified;
    public int smartSelectionRangeEnd;
    public int smartSelectionRangeStart;
    public boolean smartSelectionSingleWord;
    public int userSelectionRangeEnd;
    public int userSelectionRangeStart;
    public boolean userSelectionSingleWord;

    private FeedbackParcelables$SelectionDetail() {
    }

    public static FeedbackParcelables$SelectionDetail create() {
        return new FeedbackParcelables$SelectionDetail();
    }

    private void readFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.smartSelectionSingleWord = z;
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.userSelectionSingleWord = z2;
        if (parcel.readByte() == 1) {
            z3 = true;
        }
        this.selectionModified = z3;
        this.smartSelectionRangeStart = parcel.readInt();
        this.smartSelectionRangeEnd = parcel.readInt();
        this.userSelectionRangeStart = parcel.readInt();
        this.userSelectionRangeEnd = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.smartSelectionSingleWord) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.userSelectionSingleWord) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.selectionModified) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeInt(this.smartSelectionRangeStart);
        parcel.writeInt(this.smartSelectionRangeEnd);
        parcel.writeInt(this.userSelectionRangeStart);
        parcel.writeInt(this.userSelectionRangeEnd);
    }

    public FeedbackParcelables$SelectionDetail(Parcel parcel) {
        readFromParcel(parcel);
    }
}
