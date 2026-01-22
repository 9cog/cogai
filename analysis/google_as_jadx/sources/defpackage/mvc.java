package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mvc  reason: default package */
/* loaded from: classes.dex */
public enum mvc implements mob {
    ACTION_UNSPECIFIED(0),
    OPEN_APP(1),
    OPEN_WEBSITE(2),
    CALL_ON_PHONE_NUMBER(3),
    NAVIGATE_TO_ADDRESS(4),
    CHECK_MENU(5),
    CHECK_RATING(6),
    CHECK_REVIEWS(7),
    RESERVE(8),
    LISTEN(9),
    WATCH(10),
    FIND_MOVIE_SHOWTIMES(11),
    WATCH_TRAILER(12),
    DELIVERY(13);
    
    public final int o;

    mvc(int i) {
        this.o = i;
    }

    public static mvc b(int i) {
        switch (i) {
            case 0:
                return ACTION_UNSPECIFIED;
            case 1:
                return OPEN_APP;
            case 2:
                return OPEN_WEBSITE;
            case 3:
                return CALL_ON_PHONE_NUMBER;
            case 4:
                return NAVIGATE_TO_ADDRESS;
            case Barcode.PRODUCT /* 5 */:
                return CHECK_MENU;
            case Barcode.SMS /* 6 */:
                return CHECK_RATING;
            case Barcode.TEXT /* 7 */:
                return CHECK_REVIEWS;
            case 8:
                return RESERVE;
            case Barcode.WIFI /* 9 */:
                return LISTEN;
            case Barcode.GEO /* 10 */:
                return WATCH;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return FIND_MOVIE_SHOWTIMES;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return WATCH_TRAILER;
            case Barcode.BOARDING_PASS /* 13 */:
                return DELIVERY;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.o;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.o);
    }
}
