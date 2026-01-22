package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mrw  reason: default package */
/* loaded from: classes.dex */
public enum mrw implements mob {
    DOWNLOAD_STATE_UNKNOWN(0),
    CANCELLED(1),
    COMPLETED_BACKGROUND(2),
    COMPLETED_FOREGROUND(3),
    FAILED_BACKGROUND(4),
    FAILED_FORGROUND(5),
    COMPLETED(6),
    FAILED(7);
    
    public final int i;

    mrw(int i) {
        this.i = i;
    }

    public static mrw b(int i) {
        switch (i) {
            case 0:
                return DOWNLOAD_STATE_UNKNOWN;
            case 1:
                return CANCELLED;
            case 2:
                return COMPLETED_BACKGROUND;
            case 3:
                return COMPLETED_FOREGROUND;
            case 4:
                return FAILED_BACKGROUND;
            case Barcode.PRODUCT /* 5 */:
                return FAILED_FORGROUND;
            case Barcode.SMS /* 6 */:
                return COMPLETED;
            case Barcode.TEXT /* 7 */:
                return FAILED;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.i);
    }
}
