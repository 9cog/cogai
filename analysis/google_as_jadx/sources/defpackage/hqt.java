package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hqt  reason: default package */
/* loaded from: classes.dex */
public final class hqt implements Parcelable.Creator {
    private final /* synthetic */ int a;

    public hqt(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new Barcode.Address(parcel);
            case 1:
                return new Barcode(parcel);
            case 2:
                return new Barcode.BoardingPass(parcel);
            case 3:
                return new Barcode.CalendarDateTime(parcel);
            case 4:
                return new Barcode.CalendarEvent(parcel);
            case Barcode.PRODUCT /* 5 */:
                return new Barcode.ContactInfo(parcel);
            case Barcode.SMS /* 6 */:
                return new Barcode.DriverLicense(parcel);
            case Barcode.TEXT /* 7 */:
                return new Barcode.Email(parcel);
            case 8:
                return new Barcode.FlightSegment(parcel);
            case Barcode.WIFI /* 9 */:
                return new Barcode.GeoPoint(parcel);
            case Barcode.GEO /* 10 */:
                return new Barcode.PersonName(parcel);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return new Barcode.Phone(parcel);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return new Barcode.Sms(parcel);
            case Barcode.BOARDING_PASS /* 13 */:
                return new Barcode.UrlBookmark(parcel);
            default:
                return new Barcode.WiFi(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new Barcode.Address[i];
            case 1:
                return new Barcode[i];
            case 2:
                return new Barcode.BoardingPass[i];
            case 3:
                return new Barcode.CalendarDateTime[i];
            case 4:
                return new Barcode.CalendarEvent[i];
            case Barcode.PRODUCT /* 5 */:
                return new Barcode.ContactInfo[i];
            case Barcode.SMS /* 6 */:
                return new Barcode.DriverLicense[i];
            case Barcode.TEXT /* 7 */:
                return new Barcode.Email[i];
            case 8:
                return new Barcode.FlightSegment[i];
            case Barcode.WIFI /* 9 */:
                return new Barcode.GeoPoint[i];
            case Barcode.GEO /* 10 */:
                return new Barcode.PersonName[i];
            case Barcode.CALENDAR_EVENT /* 11 */:
                return new Barcode.Phone[i];
            case Barcode.DRIVER_LICENSE /* 12 */:
                return new Barcode.Sms[i];
            case Barcode.BOARDING_PASS /* 13 */:
                return new Barcode.UrlBookmark[i];
            default:
                return new Barcode.WiFi[i];
        }
    }
}
