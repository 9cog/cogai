package defpackage;

import j$.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: gqg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gqg {
    static {
        int i = gqi.a;
    }

    public static int a(gqh gqhVar, gnm gnmVar) {
        int ordinal = gqhVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return 0;
                }
                return gnmVar.B;
            }
            return gnmVar.z;
        }
        return gnmVar.x;
    }

    public static String b(gqh gqhVar, int i, gnm gnmVar, String str) {
        int ordinal = gqhVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return "";
                }
                return d(gnmVar.C, i, str);
            }
            return d(gnmVar.A, i, str);
        }
        return d(gnmVar.y, i, str);
    }

    public static String c(String str, gqh gqhVar, efw efwVar) {
        String str2;
        if (!str.contains("universal") && !str.contains("default")) {
            String str3 = efwVar.b().a;
            int ordinal = gqhVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        return "";
                    }
                    return "model.smfb";
                }
                str2 = ".model";
            } else {
                str2 = ".fb";
            }
            return str3.concat(str2);
        }
        int ordinal2 = gqhVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                return "";
            }
            return "default.model";
        }
        return "universal.fb";
    }

    public static String d(String str, int i, String str2) {
        return str.replace("%{VERSION}", String.valueOf(i)).replace("%{LOCALE}", str2);
    }

    public static String e(gqh gqhVar) {
        int ordinal = gqhVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return "";
                }
                return "text-classifier-langid";
            }
            return "text-classifier-actions";
        }
        return "text-classifier-annotator";
    }

    public static AtomicReference f(gqh gqhVar, grk grkVar) {
        int ordinal = gqhVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return new AtomicReference(Optional.empty());
                }
                return ((grj) grkVar).c;
            }
            return ((grj) grkVar).b;
        }
        return ((grj) grkVar).a;
    }
}
