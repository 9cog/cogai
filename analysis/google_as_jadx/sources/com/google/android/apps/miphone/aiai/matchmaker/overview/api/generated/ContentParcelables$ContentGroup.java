package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ContentParcelables$ContentGroup implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fre(1);
    public List contentRects;
    public List selections;

    private ContentParcelables$ContentGroup() {
    }

    public static ContentParcelables$ContentGroup create() {
        return new ContentParcelables$ContentGroup();
    }

    private void readFromParcel(Parcel parcel) {
        SuggestParcelables$ContentRect suggestParcelables$ContentRect;
        ContentParcelables$Selection contentParcelables$Selection;
        if (parcel.readByte() == 0) {
            this.contentRects = null;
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
            this.contentRects = Arrays.asList(suggestParcelables$ContentRectArr);
        }
        if (parcel.readByte() == 0) {
            this.selections = null;
            return;
        }
        int readInt2 = parcel.readInt();
        ContentParcelables$Selection[] contentParcelables$SelectionArr = new ContentParcelables$Selection[readInt2];
        for (int i2 = 0; i2 < readInt2; i2++) {
            if (parcel.readByte() == 0) {
                contentParcelables$Selection = null;
            } else {
                contentParcelables$Selection = (ContentParcelables$Selection) ContentParcelables$Selection.CREATOR.createFromParcel(parcel);
            }
            contentParcelables$SelectionArr[i2] = contentParcelables$Selection;
        }
        this.selections = Arrays.asList(contentParcelables$SelectionArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.contentRects == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.contentRects.size());
            for (SuggestParcelables$ContentRect suggestParcelables$ContentRect : this.contentRects) {
                if (suggestParcelables$ContentRect == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    suggestParcelables$ContentRect.writeToParcel(parcel, i);
                }
            }
        }
        if (this.selections == null) {
            parcel.writeByte((byte) 0);
            return;
        }
        parcel.writeByte((byte) 1);
        parcel.writeInt(this.selections.size());
        for (ContentParcelables$Selection contentParcelables$Selection : this.selections) {
            if (contentParcelables$Selection == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                contentParcelables$Selection.writeToParcel(parcel, i);
            }
        }
    }

    public ContentParcelables$ContentGroup(Parcel parcel) {
        readFromParcel(parcel);
    }
}
