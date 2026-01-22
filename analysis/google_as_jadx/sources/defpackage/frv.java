package defpackage;

import android.os.Bundle;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: frv  reason: default package */
/* loaded from: classes.dex */
public final class frv {
    public boolean a;
    public Object b;
    public boolean c;
    public String d;
    public long e;
    public boolean f;
    public boolean g;
    public fsf h;
    public int i;

    public frv() {
    }

    public final void a(Object obj) {
        this.b = obj;
        this.a = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dc, code lost:
        if (r0 == 0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public frv(Bundle bundle) {
        if (bundle.containsKey("feedback")) {
            this.a = true;
            switch (bundle.getInt("feedback#tag")) {
                case Barcode.SMS /* 6 */:
                    Bundle bundle2 = bundle.getBundle("feedback");
                    if (bundle2 != null) {
                        this.b = new frx(bundle2);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                case Barcode.TEXT /* 7 */:
                    Bundle bundle3 = bundle.getBundle("feedback");
                    if (bundle3 != null) {
                        this.b = new fsd(bundle3);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                case 8:
                    Bundle bundle4 = bundle.getBundle("feedback");
                    if (bundle4 != null) {
                        this.b = new frq(bundle4);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                case Barcode.WIFI /* 9 */:
                    Bundle bundle5 = bundle.getBundle("feedback");
                    if (bundle5 != null) {
                        this.b = new frr(bundle5);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                case Barcode.GEO /* 10 */:
                    Bundle bundle6 = bundle.getBundle("feedback");
                    if (bundle6 != null) {
                        this.b = new fse(bundle6);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                case Barcode.CALENDAR_EVENT /* 11 */:
                    Bundle bundle7 = bundle.getBundle("feedback");
                    if (bundle7 != null) {
                        this.b = new fsa(bundle7);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                case Barcode.DRIVER_LICENSE /* 12 */:
                    Bundle bundle8 = bundle.getBundle("feedback");
                    if (bundle8 != null) {
                        this.b = new fru(bundle8);
                        break;
                    } else {
                        this.b = null;
                        break;
                    }
                default:
                    this.a = false;
                    break;
            }
        } else {
            this.a = false;
        }
        if (bundle.containsKey("id")) {
            this.c = true;
            this.d = bundle.getString("id");
        } else {
            this.c = false;
        }
        if (bundle.containsKey("timestampMs")) {
            this.e = bundle.getLong("timestampMs");
        }
        if (bundle.containsKey("suggestionAction")) {
            this.f = true;
            Bundle bundle9 = bundle.getBundle("suggestionAction");
            if (bundle9 == null) {
                this.i = 0;
            } else {
                int b = fss.b(bundle9.getInt("value"));
                this.i = b;
            }
            this.f = false;
        } else {
            this.f = false;
        }
        if (!bundle.containsKey("interactionContext")) {
            this.g = false;
            return;
        }
        this.g = true;
        Bundle bundle10 = bundle.getBundle("interactionContext");
        if (bundle10 == null) {
            this.h = null;
        } else {
            this.h = new fsf(bundle10);
        }
    }
}
