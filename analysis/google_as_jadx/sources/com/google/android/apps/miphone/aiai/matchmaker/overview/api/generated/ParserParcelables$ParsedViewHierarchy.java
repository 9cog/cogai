package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ParserParcelables$ParsedViewHierarchy implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frj(1);
    public long acquisitionEndTime;
    public long acquisitionStartTime;
    public String activityClassName;
    public boolean hasKnownIssues;
    public boolean isHomeActivity;
    public String packageName;
    public List windows;

    private ParserParcelables$ParsedViewHierarchy() {
    }

    public static ParserParcelables$ParsedViewHierarchy create() {
        return new ParserParcelables$ParsedViewHierarchy();
    }

    private void readFromParcel(Parcel parcel) {
        boolean z;
        ParserParcelables$WindowNode parserParcelables$WindowNode;
        this.acquisitionStartTime = parcel.readLong();
        this.acquisitionEndTime = parcel.readLong();
        boolean z2 = false;
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.isHomeActivity = z;
        if (parcel.readByte() == 0) {
            this.windows = null;
        } else {
            int readInt = parcel.readInt();
            ParserParcelables$WindowNode[] parserParcelables$WindowNodeArr = new ParserParcelables$WindowNode[readInt];
            for (int i = 0; i < readInt; i++) {
                if (parcel.readByte() == 0) {
                    parserParcelables$WindowNode = null;
                } else {
                    parserParcelables$WindowNode = (ParserParcelables$WindowNode) ParserParcelables$WindowNode.CREATOR.createFromParcel(parcel);
                }
                parserParcelables$WindowNodeArr[i] = parserParcelables$WindowNode;
            }
            this.windows = Arrays.asList(parserParcelables$WindowNodeArr);
        }
        if (parcel.readByte() == 1) {
            z2 = true;
        }
        this.hasKnownIssues = z2;
        if (parcel.readByte() == 0) {
            this.packageName = null;
        } else {
            this.packageName = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.activityClassName = null;
        } else {
            this.activityClassName = parcel.readString();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.acquisitionStartTime);
        parcel.writeLong(this.acquisitionEndTime);
        if (this.isHomeActivity) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.windows == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.windows.size());
            for (ParserParcelables$WindowNode parserParcelables$WindowNode : this.windows) {
                if (parserParcelables$WindowNode == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parserParcelables$WindowNode.writeToParcel(parcel, i);
                }
            }
        }
        if (this.hasKnownIssues) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.packageName == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.packageName);
        }
        if (this.activityClassName == null) {
            parcel.writeByte((byte) 0);
            return;
        }
        parcel.writeByte((byte) 1);
        parcel.writeString(this.activityClassName);
    }

    public ParserParcelables$ParsedViewHierarchy(Parcel parcel) {
        readFromParcel(parcel);
    }
}
