package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mss  reason: default package */
/* loaded from: classes.dex */
public enum mss implements mob {
    STATE_UNKNOWN(0),
    STATE_CREATION(1),
    STATE_WAITING_TO_RUN(2),
    STATE_CONNECTING(3),
    STATE_SELECTING_DATABASE(4),
    STATE_SELECTING_FILE(5),
    STATE_DOWNLOADING(6),
    STATE_DISCONNECTING(7),
    STATE_SUCCESS(8),
    STATE_FAILED(9);
    
    public final int k;

    mss(int i) {
        this.k = i;
    }

    public static mss b(int i) {
        switch (i) {
            case 0:
                return STATE_UNKNOWN;
            case 1:
                return STATE_CREATION;
            case 2:
                return STATE_WAITING_TO_RUN;
            case 3:
                return STATE_CONNECTING;
            case 4:
                return STATE_SELECTING_DATABASE;
            case Barcode.PRODUCT /* 5 */:
                return STATE_SELECTING_FILE;
            case Barcode.SMS /* 6 */:
                return STATE_DOWNLOADING;
            case Barcode.TEXT /* 7 */:
                return STATE_DISCONNECTING;
            case 8:
                return STATE_SUCCESS;
            case Barcode.WIFI /* 9 */:
                return STATE_FAILED;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.k;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.k);
    }
}
