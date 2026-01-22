package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mxu  reason: default package */
/* loaded from: classes.dex */
public enum mxu implements mob {
    UNKNOWN(0),
    DEFAULT_ONESHOT(1),
    DEFAULT_CONTINUOUS(2),
    AMBIENT_ONESHOT(3),
    AMBIENT_CONTINUOUS(4),
    AMBIENT_TELEPHONY(7),
    FARFIELD_ONESHOT(5),
    FARFIELD_CONTINUOUS(6),
    NATCON_ONESHOT(9),
    HIGH_QUALITY_CONTINUOUS(10),
    BALANCED_CONTINUOUS(11);
    
    public static final moc l = new moc() { // from class: mxs
        @Override // defpackage.moc
        public final /* synthetic */ mob a(int i) {
            return mxu.b(i);
        }
    };
    public final int m;

    mxu(int i) {
        this.m = i;
    }

    public static mxu b(int i) {
        switch (i) {
            case 0:
                return UNKNOWN;
            case 1:
                return DEFAULT_ONESHOT;
            case 2:
                return DEFAULT_CONTINUOUS;
            case 3:
                return AMBIENT_ONESHOT;
            case 4:
                return AMBIENT_CONTINUOUS;
            case Barcode.PRODUCT /* 5 */:
                return FARFIELD_ONESHOT;
            case Barcode.SMS /* 6 */:
                return FARFIELD_CONTINUOUS;
            case Barcode.TEXT /* 7 */:
                return AMBIENT_TELEPHONY;
            case 8:
            default:
                return null;
            case Barcode.WIFI /* 9 */:
                return NATCON_ONESHOT;
            case Barcode.GEO /* 10 */:
                return HIGH_QUALITY_CONTINUOUS;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return BALANCED_CONTINUOUS;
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
