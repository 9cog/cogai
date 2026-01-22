package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: lwb  reason: default package */
/* loaded from: classes.dex */
public enum lwb implements mob {
    UNKNOWN(0),
    CREATION(1),
    WAITING_TO_RUN(2),
    CONNECTING(3),
    SELECTING_DATABASE(4),
    SELECTING_FILE(5),
    DOWNLOADING(6),
    DISCONNECTING(7),
    SUCCESS(8),
    FAILED(9);
    
    public final int k;

    lwb(int i) {
        this.k = i;
    }

    public static lwb b(int i) {
        switch (i) {
            case 0:
                return UNKNOWN;
            case 1:
                return CREATION;
            case 2:
                return WAITING_TO_RUN;
            case 3:
                return CONNECTING;
            case 4:
                return SELECTING_DATABASE;
            case Barcode.PRODUCT /* 5 */:
                return SELECTING_FILE;
            case Barcode.SMS /* 6 */:
                return DOWNLOADING;
            case Barcode.TEXT /* 7 */:
                return DISCONNECTING;
            case 8:
                return SUCCESS;
            case Barcode.WIFI /* 9 */:
                return FAILED;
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
