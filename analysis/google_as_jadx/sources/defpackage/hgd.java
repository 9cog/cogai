package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hgd  reason: default package */
/* loaded from: classes.dex */
final class hgd implements Function {
    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        hft hftVar = (hft) obj;
        switch (hftVar.ordinal()) {
            case 0:
                return mrz.UNKNOWN_COUNT;
            case 1:
                return mrz.PCS_HTTP_DOWNLOAD_SUCCESS;
            case 2:
                return mrz.PCS_HTTP_DOWNLOAD_FAILURE;
            case 3:
                return mrz.PCS_INPROCESS_HTTP_DOWNLOAD_SUCCESS;
            case 4:
                return mrz.PCS_INPROCESS_HTTP_DOWNLOAD_FAILURE;
            case Barcode.PRODUCT /* 5 */:
                return mrz.PCS_PIR_DOWNLOAD_SUCCESS;
            case Barcode.SMS /* 6 */:
                return mrz.PCS_PIR_DOWNLOAD_FAILURE;
            case Barcode.TEXT /* 7 */:
                return mrz.PCS_INPROCESS_PIR_DOWNLOAD_SUCCESS;
            case 8:
                return mrz.PCS_INPROCESS_PIR_DOWNLOAD_FAILURE;
            case Barcode.WIFI /* 9 */:
                return mrz.PCC_SETTINGS_OPENED;
            case Barcode.GEO /* 10 */:
                return mrz.PCS_NETWORK_USAGE_LOG_ACTIVITY_ENABLED;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return mrz.PCS_NETWORK_USAGE_LOG_OPTED_OUT;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return mrz.PCS_NETWORK_USAGE_LOG_OPTED_IN;
            case Barcode.BOARDING_PASS /* 13 */:
                return mrz.PCS_NETWORK_USAGE_LOG_OPENED;
            case 14:
                return mrz.PCS_NETWORK_USAGE_LOG_ITEM_INSPECTED;
            case 15:
                return mrz.PCS_NETWORK_USAGE_LOG_NO_ITEM_INSPECTED;
            case 16:
                return mrz.PCS_NETWORK_USAGE_LOG_POLICY_INSPECTED;
            case 17:
                return mrz.PCS_NETWORK_USAGE_LOG_UNRECOGNISED_REQUEST;
            case 18:
                return mrz.PCC_ATTESTATION_MEASUREMENT_REQUEST;
            case 19:
                return mrz.PCC_ATTESTATION_RECORD_GENERATED;
            case 20:
                return mrz.PCS_TRAINING_STATS_UNAVAILABLE_EXCEPTION;
            case 21:
                return mrz.PCS_TRAINING_STATS_QUERY_EXCEPTION;
            case 22:
                return mrz.PCS_TRAINING_STATS_QUERY_SUCCESS;
            case 23:
                return mrz.PCS_TRAINING_STATS_ATTEMPTED;
            case 24:
                return mrz.PCS_TRAINING_STATS_EXCEPTION_NO_CONFIGS_FOUND;
            case 25:
                return mrz.PCS_TRAINING_STATS_EXCEPTION_NO_MATCHING_RESTRICTED_CONFIGS;
            case 26:
                return mrz.PCS_TRAINING_STATS_EXCEPTION_AMBIGUOUS_CONFIG_KEY;
            case 27:
                return mrz.PCS_TRAINING_STATS_EXCEPTION_INCONSISTENT_ROW_SIZES;
            case 28:
                return mrz.PCS_TRAINING_STATS_EXCEPTION_UNKNOWN;
            case 29:
                return mrz.PCS_TRAINING_BINDER_DIED;
            case 30:
                return mrz.PCS_TRAINING_BINDER_NULL;
            case 31:
                return mrz.PCS_TRAINING_BINDER_SERVICE_DISCONNECTED;
            case 32:
                return mrz.PCS_TRAINING_BINDER_SERVICE_CONNECTED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(String.valueOf(hftVar))));
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }
}
