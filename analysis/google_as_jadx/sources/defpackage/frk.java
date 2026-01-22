package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Action;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ActionGroup;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ContentRect;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ContentType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$DebugInfo;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Entities;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Entity;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$EntitySpan;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$ExtrasInfo;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentInfo;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentParam;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentParamType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$IntentType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$InteractionType;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$OnScreenRect;
import com.google.android.apps.miphone.aiai.matchmaker.overview.api.generated.SuggestParcelables$Stats;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: frk  reason: default package */
/* loaded from: classes.dex */
public final class frk implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public frk(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new SuggestParcelables$ActionGroup(parcel);
            case 1:
                return new SuggestParcelables$Action(parcel);
            case 2:
                return new SuggestParcelables$ContentRect(parcel);
            case 3:
                return SuggestParcelables$ContentType.create(parcel);
            case 4:
                return new SuggestParcelables$DebugInfo(parcel);
            case Barcode.PRODUCT /* 5 */:
                return new SuggestParcelables$Entities(parcel);
            case Barcode.SMS /* 6 */:
                return new SuggestParcelables$Entity(parcel);
            case Barcode.TEXT /* 7 */:
                return new SuggestParcelables$EntitySpan(parcel);
            case 8:
                return new SuggestParcelables$ExtrasInfo(parcel);
            case Barcode.WIFI /* 9 */:
                return new SuggestParcelables$IntentInfo(parcel);
            case Barcode.GEO /* 10 */:
                return new SuggestParcelables$IntentParam(parcel);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return SuggestParcelables$IntentParamType.create(parcel);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return SuggestParcelables$IntentType.create(parcel);
            case Barcode.BOARDING_PASS /* 13 */:
                return SuggestParcelables$InteractionType.create(parcel);
            case 14:
                return new SuggestParcelables$OnScreenRect(parcel);
            default:
                return new SuggestParcelables$Stats(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new SuggestParcelables$ActionGroup[i];
            case 1:
                return new SuggestParcelables$Action[i];
            case 2:
                return new SuggestParcelables$ContentRect[i];
            case 3:
                return new SuggestParcelables$ContentType[i];
            case 4:
                return new SuggestParcelables$DebugInfo[i];
            case Barcode.PRODUCT /* 5 */:
                return new SuggestParcelables$Entities[i];
            case Barcode.SMS /* 6 */:
                return new SuggestParcelables$Entity[i];
            case Barcode.TEXT /* 7 */:
                return new SuggestParcelables$EntitySpan[i];
            case 8:
                return new SuggestParcelables$ExtrasInfo[i];
            case Barcode.WIFI /* 9 */:
                return new SuggestParcelables$IntentInfo[i];
            case Barcode.GEO /* 10 */:
                return new SuggestParcelables$IntentParam[i];
            case Barcode.CALENDAR_EVENT /* 11 */:
                return new SuggestParcelables$IntentParamType[i];
            case Barcode.DRIVER_LICENSE /* 12 */:
                return new SuggestParcelables$IntentType[i];
            case Barcode.BOARDING_PASS /* 13 */:
                return new SuggestParcelables$InteractionType[i];
            case 14:
                return new SuggestParcelables$OnScreenRect[i];
            default:
                return new SuggestParcelables$Stats[i];
        }
    }
}
