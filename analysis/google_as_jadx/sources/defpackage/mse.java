package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mse  reason: default package */
/* loaded from: classes.dex */
public enum mse implements mob {
    FILE_DELETION_REASON_UNSPECIFIED(0),
    EXPLICIT_GC(1),
    CHILL_GC(2),
    DELETE_PACKS(3),
    RELEASE_SUPERPACK(4),
    INVALID_PACK(5),
    DELETE_FETCHED(6),
    INVALID_UNSTAGED_FILE(7),
    AGGRESSIVE_GC(8),
    MANIFEST_GC(9),
    POST_SYNC_GC(10),
    DATA_CLEAR_REQUEST(11);
    
    public final int m;

    mse(int i) {
        this.m = i;
    }

    public static mse b(int i) {
        switch (i) {
            case 0:
                return FILE_DELETION_REASON_UNSPECIFIED;
            case 1:
                return EXPLICIT_GC;
            case 2:
                return CHILL_GC;
            case 3:
                return DELETE_PACKS;
            case 4:
                return RELEASE_SUPERPACK;
            case Barcode.PRODUCT /* 5 */:
                return INVALID_PACK;
            case Barcode.SMS /* 6 */:
                return DELETE_FETCHED;
            case Barcode.TEXT /* 7 */:
                return INVALID_UNSTAGED_FILE;
            case 8:
                return AGGRESSIVE_GC;
            case Barcode.WIFI /* 9 */:
                return MANIFEST_GC;
            case Barcode.GEO /* 10 */:
                return POST_SYNC_GC;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return DATA_CLEAR_REQUEST;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.m;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.m);
    }
}
