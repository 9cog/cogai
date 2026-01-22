package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: ejr  reason: default package */
/* loaded from: classes.dex */
final class ejr extends kyv {
    @Override // defpackage.kyv
    protected final /* bridge */ /* synthetic */ Object b(Object obj) {
        lwb lwbVar = (lwb) obj;
        switch (lwbVar.ordinal()) {
            case 0:
                return mss.STATE_UNKNOWN;
            case 1:
                return mss.STATE_CREATION;
            case 2:
                return mss.STATE_WAITING_TO_RUN;
            case 3:
                return mss.STATE_CONNECTING;
            case 4:
                return mss.STATE_SELECTING_DATABASE;
            case Barcode.PRODUCT /* 5 */:
                return mss.STATE_SELECTING_FILE;
            case Barcode.SMS /* 6 */:
                return mss.STATE_DOWNLOADING;
            case Barcode.TEXT /* 7 */:
                return mss.STATE_DISCONNECTING;
            case 8:
                return mss.STATE_SUCCESS;
            case Barcode.WIFI /* 9 */:
                return mss.STATE_FAILED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(lwbVar.toString()));
        }
    }
}
