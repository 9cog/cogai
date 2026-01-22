package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: bgf  reason: default package */
/* loaded from: classes.dex */
public enum bgf implements mob {
    UNKNOWN_SOURCE(0),
    MULTI_TASK(1),
    RECENCY(2),
    CONTEXT_WIFI(3),
    GLOBAL_EXPERIMENTAL(4),
    CONTEXT_AUDIO_DEVICE(5),
    ECHO_APP_PREDICTION_DEFAULT_MODEL(6),
    PROMOTER_HEADSET(7),
    PROMOTER_APP_INSTALL(8),
    PROMOTER_CLIPBOARD_COPY(9),
    PROMOTER_LOCATION_AT_A_STORE(10),
    PROMOTER_HEADSET_AGSA(11);
    
    public final int m;

    bgf(int i) {
        this.m = i;
    }

    public static bgf b(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_SOURCE;
            case 1:
                return MULTI_TASK;
            case 2:
                return RECENCY;
            case 3:
                return CONTEXT_WIFI;
            case 4:
                return GLOBAL_EXPERIMENTAL;
            case Barcode.PRODUCT /* 5 */:
                return CONTEXT_AUDIO_DEVICE;
            case Barcode.SMS /* 6 */:
                return ECHO_APP_PREDICTION_DEFAULT_MODEL;
            case Barcode.TEXT /* 7 */:
                return PROMOTER_HEADSET;
            case 8:
                return PROMOTER_APP_INSTALL;
            case Barcode.WIFI /* 9 */:
                return PROMOTER_CLIPBOARD_COPY;
            case Barcode.GEO /* 10 */:
                return PROMOTER_LOCATION_AT_A_STORE;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return PROMOTER_HEADSET_AGSA;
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
