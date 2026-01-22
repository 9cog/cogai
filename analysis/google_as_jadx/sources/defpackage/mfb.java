package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mfb  reason: default package */
/* loaded from: classes.dex */
public final class mfb implements mod {
    public static final mod a = new mfb();

    private mfb() {
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        if (i == 0 || i == 1) {
            return true;
        }
        switch (i) {
            case Barcode.CALENDAR_EVENT /* 11 */:
            case Barcode.DRIVER_LICENSE /* 12 */:
            case Barcode.BOARDING_PASS /* 13 */:
            case 14:
            case 15:
            case 16:
                return true;
            default:
                switch (i) {
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return true;
                    default:
                        switch (i) {
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                return true;
                            default:
                                switch (i) {
                                    case 41:
                                    case 42:
                                    case 43:
                                        return true;
                                    default:
                                        switch (i) {
                                            case 51:
                                            case 52:
                                            case 53:
                                            case 54:
                                                return true;
                                            default:
                                                switch (i) {
                                                    case 61:
                                                    case 62:
                                                    case 63:
                                                        return true;
                                                    default:
                                                        switch (i) {
                                                            case 71:
                                                            case 72:
                                                            case 73:
                                                            case 74:
                                                            case 75:
                                                                return true;
                                                            default:
                                                                switch (i) {
                                                                    case 101:
                                                                    case 102:
                                                                    case 103:
                                                                        return true;
                                                                    default:
                                                                        return false;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }
}
