package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: bgc  reason: default package */
/* loaded from: classes.dex */
public enum bgc implements mob {
    UNKNOWN_CONTAINER(0),
    WORKSPACE(1),
    HOTSEAT_CONTAINER(2),
    FOLDER(3),
    ALL_APPS(4),
    WIDGETS(5),
    OVERVIEW_CONTAINER(6),
    PREDICTION(7),
    SEARCH_RESULT(8),
    DEEP_SHORTCUTS(9),
    PIN_ITEM(10),
    NAVBAR(11),
    TASK_SWITCHER(12),
    APP(13),
    TIP(14),
    SIDELOADED_LAUNCHER(15),
    NOTIFICATION(16),
    HOTSEAT_PREDICTED(17);
    
    public final int s;

    bgc(int i) {
        this.s = i;
    }

    public static bgc b(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_CONTAINER;
            case 1:
                return WORKSPACE;
            case 2:
                return HOTSEAT_CONTAINER;
            case 3:
                return FOLDER;
            case 4:
                return ALL_APPS;
            case Barcode.PRODUCT /* 5 */:
                return WIDGETS;
            case Barcode.SMS /* 6 */:
                return OVERVIEW_CONTAINER;
            case Barcode.TEXT /* 7 */:
                return PREDICTION;
            case 8:
                return SEARCH_RESULT;
            case Barcode.WIFI /* 9 */:
                return DEEP_SHORTCUTS;
            case Barcode.GEO /* 10 */:
                return PIN_ITEM;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return NAVBAR;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return TASK_SWITCHER;
            case Barcode.BOARDING_PASS /* 13 */:
                return APP;
            case 14:
                return TIP;
            case 15:
                return SIDELOADED_LAUNCHER;
            case 16:
                return NOTIFICATION;
            case 17:
                return HOTSEAT_PREDICTED;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.s;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.s);
    }
}
