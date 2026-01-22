package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mrt  reason: default package */
/* loaded from: classes.dex */
public enum mrt implements mob {
    CANDIDATE_UNKNOWN(0),
    FINAL_RANKER(1),
    CLIPBOARD(2),
    NOTIFICATION(3),
    VISUAL_CORTEX(4),
    ARCS(5),
    PHOTOGRAPHY(6),
    TC_SMART_REPLY(7),
    AICORE_SMART_REPLY(8),
    SCREEMSHOT_MEMORY(9);
    
    public final int k;

    mrt(int i) {
        this.k = i;
    }

    public static mrt b(int i) {
        switch (i) {
            case 0:
                return CANDIDATE_UNKNOWN;
            case 1:
                return FINAL_RANKER;
            case 2:
                return CLIPBOARD;
            case 3:
                return NOTIFICATION;
            case 4:
                return VISUAL_CORTEX;
            case Barcode.PRODUCT /* 5 */:
                return ARCS;
            case Barcode.SMS /* 6 */:
                return PHOTOGRAPHY;
            case Barcode.TEXT /* 7 */:
                return TC_SMART_REPLY;
            case 8:
                return AICORE_SMART_REPLY;
            case Barcode.WIFI /* 9 */:
                return SCREEMSHOT_MEMORY;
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
