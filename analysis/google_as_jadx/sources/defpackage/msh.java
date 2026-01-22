package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msh  reason: default package */
/* loaded from: classes.dex */
public enum msh implements mob {
    REQUEST_STATUS_UNKNOWN(0),
    REQUESTED(1),
    VALIDATED(2),
    COMMITTED_TEXT_EMPTY(3),
    DISPLAYED_TO_USER(4),
    REJECTED_BY_USER(5),
    ACCEPTED_BY_USER(6);
    
    public final int h;

    msh(int i2) {
        this.h = i2;
    }

    public static msh b(int i2) {
        switch (i2) {
            case 0:
                return REQUEST_STATUS_UNKNOWN;
            case 1:
                return REQUESTED;
            case 2:
                return VALIDATED;
            case 3:
                return COMMITTED_TEXT_EMPTY;
            case 4:
                return DISPLAYED_TO_USER;
            case Barcode.PRODUCT /* 5 */:
                return REJECTED_BY_USER;
            case Barcode.SMS /* 6 */:
                return ACCEPTED_BY_USER;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.h;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.h);
    }
}
