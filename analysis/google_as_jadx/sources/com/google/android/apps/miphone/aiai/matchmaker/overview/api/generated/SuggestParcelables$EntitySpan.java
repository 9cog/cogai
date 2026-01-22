package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SuggestParcelables$EntitySpan implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frk(7);
    public List rectIndices;
    public List rects;
    public String selectionId;

    private SuggestParcelables$EntitySpan() {
    }

    public static SuggestParcelables$EntitySpan create() {
        return new SuggestParcelables$EntitySpan();
    }

    private void readFromParcel(Parcel parcel) {
        SuggestParcelables$ContentRect suggestParcelables$ContentRect;
        Integer valueOf;
        if (parcel.readByte() == 0) {
            this.rects = null;
        } else {
            int readInt = parcel.readInt();
            SuggestParcelables$ContentRect[] suggestParcelables$ContentRectArr = new SuggestParcelables$ContentRect[readInt];
            for (int i = 0; i < readInt; i++) {
                if (parcel.readByte() == 0) {
                    suggestParcelables$ContentRect = null;
                } else {
                    suggestParcelables$ContentRect = (SuggestParcelables$ContentRect) SuggestParcelables$ContentRect.CREATOR.createFromParcel(parcel);
                }
                suggestParcelables$ContentRectArr[i] = suggestParcelables$ContentRect;
            }
            this.rects = Arrays.asList(suggestParcelables$ContentRectArr);
        }
        if (parcel.readByte() == 0) {
            this.selectionId = null;
        } else {
            this.selectionId = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.rectIndices = null;
            return;
        }
        int readInt2 = parcel.readInt();
        Integer[] numArr = new Integer[readInt2];
        for (int i2 = 0; i2 < readInt2; i2++) {
            if (parcel.readByte() == 0) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(parcel.readInt());
            }
            numArr[i2] = valueOf;
        }
        this.rectIndices = Arrays.asList(numArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.rects == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.rects.size());
            for (SuggestParcelables$ContentRect suggestParcelables$ContentRect : this.rects) {
                if (suggestParcelables$ContentRect == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    suggestParcelables$ContentRect.writeToParcel(parcel, i);
                }
            }
        }
        if (this.selectionId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.selectionId);
        }
        if (this.rectIndices == null) {
            parcel.writeByte((byte) 0);
            return;
        }
        parcel.writeByte((byte) 1);
        parcel.writeInt(this.rectIndices.size());
        for (Integer num : this.rectIndices) {
            if (num == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(num.intValue());
            }
        }
    }

    public SuggestParcelables$EntitySpan(Parcel parcel) {
        readFromParcel(parcel);
    }
}
