package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class InteractionContextParcelables$InteractionContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = new fri(1);
    public boolean disallowCopyPaste;
    public boolean expandFocusRect;
    public SuggestParcelables$OnScreenRect focusRect;
    public int focusRectExpandPx;
    public List interactionEvents;
    public SuggestParcelables$InteractionType interactionType;
    public boolean isPrimaryTask;
    public boolean isRtlContent;
    public ContentParcelables$Contents previousContents;
    public boolean requestDebugInfo;
    public boolean requestStats;
    public long screenSessionId;
    public int versionCode;

    private InteractionContextParcelables$InteractionContext() {
    }

    public static InteractionContextParcelables$InteractionContext create() {
        return new InteractionContextParcelables$InteractionContext();
    }

    private void readFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        InteractionContextParcelables$InteractionEvent interactionContextParcelables$InteractionEvent;
        this.screenSessionId = parcel.readLong();
        if (parcel.readByte() == 0) {
            this.focusRect = null;
        } else {
            this.focusRect = (SuggestParcelables$OnScreenRect) SuggestParcelables$OnScreenRect.CREATOR.createFromParcel(parcel);
        }
        boolean z6 = false;
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.expandFocusRect = z;
        this.focusRectExpandPx = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.previousContents = null;
        } else {
            this.previousContents = (ContentParcelables$Contents) ContentParcelables$Contents.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.requestStats = z2;
        if (parcel.readByte() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.requestDebugInfo = z3;
        if (parcel.readByte() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isRtlContent = z4;
        if (parcel.readByte() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.disallowCopyPaste = z5;
        this.versionCode = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.interactionEvents = null;
        } else {
            int readInt = parcel.readInt();
            InteractionContextParcelables$InteractionEvent[] interactionContextParcelables$InteractionEventArr = new InteractionContextParcelables$InteractionEvent[readInt];
            for (int i = 0; i < readInt; i++) {
                if (parcel.readByte() == 0) {
                    interactionContextParcelables$InteractionEvent = null;
                } else {
                    interactionContextParcelables$InteractionEvent = (InteractionContextParcelables$InteractionEvent) InteractionContextParcelables$InteractionEvent.CREATOR.createFromParcel(parcel);
                }
                interactionContextParcelables$InteractionEventArr[i] = interactionContextParcelables$InteractionEvent;
            }
            this.interactionEvents = Arrays.asList(interactionContextParcelables$InteractionEventArr);
        }
        if (parcel.readByte() == 0) {
            this.interactionType = null;
        } else {
            this.interactionType = (SuggestParcelables$InteractionType) SuggestParcelables$InteractionType.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readByte() == 1) {
            z6 = true;
        }
        this.isPrimaryTask = z6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.screenSessionId);
        if (this.focusRect == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.focusRect.writeToParcel(parcel, i);
        }
        if (this.expandFocusRect) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeInt(this.focusRectExpandPx);
        if (this.previousContents == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.previousContents.writeToParcel(parcel, i);
        }
        if (this.requestStats) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.requestDebugInfo) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.isRtlContent) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        if (this.disallowCopyPaste) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeInt(this.versionCode);
        if (this.interactionEvents == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.interactionEvents.size());
            for (InteractionContextParcelables$InteractionEvent interactionContextParcelables$InteractionEvent : this.interactionEvents) {
                if (interactionContextParcelables$InteractionEvent == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    interactionContextParcelables$InteractionEvent.writeToParcel(parcel, i);
                }
            }
        }
        if (this.interactionType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.interactionType.writeToParcel(parcel, i);
        }
        if (this.isPrimaryTask) {
            parcel.writeByte((byte) 1);
        } else {
            parcel.writeByte((byte) 0);
        }
    }

    public InteractionContextParcelables$InteractionContext(Parcel parcel) {
        readFromParcel(parcel);
    }
}
