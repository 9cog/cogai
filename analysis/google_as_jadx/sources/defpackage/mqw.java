package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mqw  reason: default package */
/* loaded from: classes.dex */
final class mqw extends mnl {
    public mqw() {
        super(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.mnl
    public final mnx b(mpk mpkVar, int i) {
        char c;
        String name = mpkVar.getClass().getName();
        switch (name.hashCode()) {
            case 97571:
                if (name.equals("bjk")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 103672:
                if (name.equals("hue")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 103679:
                if (name.equals("hul")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 106137:
                if (name.equals("kgu")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 106138:
                if (name.equals("kgv")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 107897:
                if (name.equals("mbn")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108389:
                if (name.equals("mrj")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 108613:
                if (name.equals("myq")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 108638:
                if (name.equals("mzk")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 108814:
                if (name.equals("naa")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                if (i == 246868562) {
                    return mrm.b;
                }
                return null;
            case 1:
                if (i == 172998261) {
                    return mbt.b;
                }
                return null;
            case 2:
                if (i == 462237659) {
                    return mym.b;
                }
                return null;
            case 3:
                if (i == 386458583) {
                    return mxr.b;
                }
                return null;
            case 4:
                if (i == 1000) {
                    return hus.b;
                }
                return null;
            case Barcode.PRODUCT /* 5 */:
                if (i == 1000) {
                    return huh.b;
                }
                return null;
            case Barcode.SMS /* 6 */:
                if (i == 520870272) {
                    return msp.b;
                }
                return null;
            case Barcode.TEXT /* 7 */:
                if (i == 420374974) {
                    return myg.b;
                }
                return null;
            case '\b':
                if (i == 246049257) {
                    return kgl.b;
                }
                return null;
            case Barcode.WIFI /* 9 */:
                if (i == 242746843) {
                    return khb.b;
                }
                return null;
            default:
                return null;
        }
    }
}
