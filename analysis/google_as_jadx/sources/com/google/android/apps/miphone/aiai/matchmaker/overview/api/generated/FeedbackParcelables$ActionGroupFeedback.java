package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.FeedbackParcelables$SelectionFeedback;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class FeedbackParcelables$ActionGroupFeedback implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frg(2);
    public SuggestParcelables$ActionGroup actionGroup;
    public int actionGroupPresentationMode;
    public List actionGroupShown;
    public SuggestParcelables$Entity selectedEntity;
    public FeedbackParcelables$SelectionDetail selection;
    public FeedbackParcelables$SelectionFeedback.SelectionType selectionType;
    public ActionGroupInteraction userInteraction;

    private FeedbackParcelables$ActionGroupFeedback() {
    }

    public static FeedbackParcelables$ActionGroupFeedback create() {
        return new FeedbackParcelables$ActionGroupFeedback();
    }

    private void readFromParcel(Parcel parcel) {
        SuggestParcelables$ActionGroup suggestParcelables$ActionGroup;
        if (parcel.readByte() == 0) {
            this.selectionType = null;
        } else {
            this.selectionType = (FeedbackParcelables$SelectionFeedback.SelectionType) FeedbackParcelables$SelectionFeedback.SelectionType.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readByte() == 0) {
            this.selectedEntity = null;
        } else {
            this.selectedEntity = (SuggestParcelables$Entity) SuggestParcelables$Entity.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readByte() == 0) {
            this.actionGroupShown = null;
        } else {
            int readInt = parcel.readInt();
            SuggestParcelables$ActionGroup[] suggestParcelables$ActionGroupArr = new SuggestParcelables$ActionGroup[readInt];
            for (int i = 0; i < readInt; i++) {
                if (parcel.readByte() == 0) {
                    suggestParcelables$ActionGroup = null;
                } else {
                    suggestParcelables$ActionGroup = (SuggestParcelables$ActionGroup) SuggestParcelables$ActionGroup.CREATOR.createFromParcel(parcel);
                }
                suggestParcelables$ActionGroupArr[i] = suggestParcelables$ActionGroup;
            }
            this.actionGroupShown = Arrays.asList(suggestParcelables$ActionGroupArr);
        }
        if (parcel.readByte() == 0) {
            this.actionGroup = null;
        } else {
            this.actionGroup = (SuggestParcelables$ActionGroup) SuggestParcelables$ActionGroup.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readByte() == 0) {
            this.userInteraction = null;
        } else {
            this.userInteraction = (ActionGroupInteraction) ActionGroupInteraction.CREATOR.createFromParcel(parcel);
        }
        this.actionGroupPresentationMode = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.selection = null;
        } else {
            this.selection = (FeedbackParcelables$SelectionDetail) FeedbackParcelables$SelectionDetail.CREATOR.createFromParcel(parcel);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.selectionType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.selectionType.writeToParcel(parcel, i);
        }
        if (this.selectedEntity == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.selectedEntity.writeToParcel(parcel, i);
        }
        if (this.actionGroupShown == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.actionGroupShown.size());
            for (SuggestParcelables$ActionGroup suggestParcelables$ActionGroup : this.actionGroupShown) {
                if (suggestParcelables$ActionGroup == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    suggestParcelables$ActionGroup.writeToParcel(parcel, i);
                }
            }
        }
        if (this.actionGroup == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.actionGroup.writeToParcel(parcel, i);
        }
        if (this.userInteraction == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            this.userInteraction.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.actionGroupPresentationMode);
        if (this.selection == null) {
            parcel.writeByte((byte) 0);
            return;
        }
        parcel.writeByte((byte) 1);
        this.selection.writeToParcel(parcel, i);
    }

    public FeedbackParcelables$ActionGroupFeedback(Parcel parcel) {
        readFromParcel(parcel);
    }

    /* compiled from: PG */
    /* loaded from: classes.dex */
    public enum ActionGroupInteraction implements Parcelable {
        ACTION_GROUP_ACTION_UNKNOWN(0),
        ACTION_GROUP_SHOWN(1),
        ACTION_GROUP_DISMISSED(2),
        ACTION_GROUP_EXPANDED(3);
        
        public static final Parcelable.Creator CREATOR = new frg(3);
        public final int value;

        ActionGroupInteraction(int i) {
            this.value = i;
        }

        public static ActionGroupInteraction create(int i) {
            if (i == 0) {
                return ACTION_GROUP_ACTION_UNKNOWN;
            }
            if (i == 1) {
                return ACTION_GROUP_SHOWN;
            }
            if (i == 2) {
                return ACTION_GROUP_DISMISSED;
            }
            if (i == 3) {
                return ACTION_GROUP_EXPANDED;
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

        public static ActionGroupInteraction create(Parcel parcel) {
            return create(parcel.readInt());
        }
    }
}
