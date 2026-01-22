package defpackage;

import j$.time.format.DateTimeFormatter;
import j$.util.Optional;
import java.util.List;
/* compiled from: PG */
/* renamed from: gwx  reason: default package */
/* loaded from: classes.dex */
public final class gwx {
    public final Optional a;
    public final Optional b;

    public gwx() {
        throw null;
    }

    public static gwx a(Object obj, Object obj2) {
        return new gwx(Optional.ofNullable(obj), Optional.ofNullable(obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ lgs b(gzc gzcVar, hdy hdyVar) {
        lgr lgrVar = new lgr();
        for (mfp mfpVar : gzcVar.d()) {
            for (mfg mfgVar : mfpVar.h) {
                int C = a.C(mfgVar.c);
                boolean z = true;
                if (C == 0) {
                    C = 1;
                }
                int i = C - 1;
                if (i != 1) {
                    if (i == 2) {
                        String str = mfpVar.d;
                        if ((mfpVar.b & 256) == 0) {
                            z = false;
                        }
                        lgrVar.b(str, new gyx(z));
                    }
                } else {
                    String str2 = mfpVar.d;
                    mft b = mft.b(mfgVar.d);
                    if (b == null) {
                        b = mft.UNKNOWN_VIEW;
                    }
                    lhz G = lhz.G(new moh(mfgVar.e, mfg.a));
                    DateTimeFormatter dateTimeFormatter = gww.a;
                    lgrVar.b(str2, new gxh(b, G, mfpVar, hdyVar));
                }
            }
        }
        return lgrVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean c(List list, List list2, boolean z) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!((gvs) list.get(i)).f((gvs) list2.get(i), z)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gwx) {
            gwx gwxVar = (gwx) obj;
            if (this.a.equals(gwxVar.a) && this.b.equals(gwxVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        Optional optional = this.b;
        String obj = this.a.toString();
        String obj2 = optional.toString();
        return "AlignedPair{left=" + obj + ", right=" + obj2 + "}";
    }

    public gwx(Optional optional, Optional optional2) {
        if (optional == null) {
            throw new NullPointerException("Null left");
        }
        this.a = optional;
        if (optional2 != null) {
            this.b = optional2;
            return;
        }
        throw new NullPointerException("Null right");
    }
}
