package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ParserParcelables$WindowNode implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frj(2);
    public int displayId;
    public int height;
    public int left;
    public ParserParcelables$ViewNode rootViewNode;
    public int top;
    public int width;

    private ParserParcelables$WindowNode() {
    }

    public static ParserParcelables$WindowNode create() {
        return new ParserParcelables$WindowNode();
    }

    private void readFromParcel(Parcel parcel) {
        this.displayId = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.rootViewNode = null;
        } else {
            this.rootViewNode = (ParserParcelables$ViewNode) ParserParcelables$ViewNode.CREATOR.createFromParcel(parcel);
        }
        this.left = parcel.readInt();
        this.top = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.displayId);
        if (this.rootViewNode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.rootViewNode.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.left);
        parcel.writeInt(this.top);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }

    public ParserParcelables$WindowNode(Parcel parcel) {
        readFromParcel(parcel);
    }
}
