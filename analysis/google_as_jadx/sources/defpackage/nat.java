package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: nat  reason: default package */
/* loaded from: classes.dex */
public enum nat implements mob {
    NO_ERROR(0),
    UNKNOWN_FAILURE(1),
    DOUBLE_INIT(2),
    INVALID_CONFIG(3),
    UNSUPPORTED_LOCALE(4),
    INVALID_LANGUAGE_PACK(5),
    UNDEFINED_BEHAVIOR(6),
    MISSING_HOTWORD(7),
    UNSUPPORTED_LANGUAGE_PACK(8),
    INVALID_LANGUAGE_PACK_FOR_LANGID(9),
    INVALID_LANGUAGE_PACK_FOR_DIARIZATION(10),
    INCOMPATIBLE_SPEAKERID_AND_HOTWORD_MODEL(11),
    THREAD_SCHEDULING_FAILURE(12),
    CONCURRENCY_LIMIT_REACHED(13);
    
    public final int o;

    nat(int i) {
        this.o = i;
    }

    public static nat b(int i) {
        switch (i) {
            case 0:
                return NO_ERROR;
            case 1:
                return UNKNOWN_FAILURE;
            case 2:
                return DOUBLE_INIT;
            case 3:
                return INVALID_CONFIG;
            case 4:
                return UNSUPPORTED_LOCALE;
            case Barcode.PRODUCT /* 5 */:
                return INVALID_LANGUAGE_PACK;
            case Barcode.SMS /* 6 */:
                return UNDEFINED_BEHAVIOR;
            case Barcode.TEXT /* 7 */:
                return MISSING_HOTWORD;
            case 8:
                return UNSUPPORTED_LANGUAGE_PACK;
            case Barcode.WIFI /* 9 */:
                return INVALID_LANGUAGE_PACK_FOR_LANGID;
            case Barcode.GEO /* 10 */:
                return INVALID_LANGUAGE_PACK_FOR_DIARIZATION;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return INCOMPATIBLE_SPEAKERID_AND_HOTWORD_MODEL;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return THREAD_SCHEDULING_FAILURE;
            case Barcode.BOARDING_PASS /* 13 */:
                return CONCURRENCY_LIMIT_REACHED;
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
