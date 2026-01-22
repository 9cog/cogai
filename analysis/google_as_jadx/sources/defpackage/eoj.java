package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: eoj  reason: default package */
/* loaded from: classes.dex */
public final class eoj {
    public static final lph a;
    private static final Pattern e = Pattern.compile("datadownloadfile_\\d{13}$");
    public final hwb b;
    public Map c;
    public final AtomicInteger d;
    private final okd f;

    static {
        lph lphVar = fmd.a;
        ogo.d(lphVar, "storageStats(...)");
        a = lphVar;
    }

    public eoj(okd okdVar, hwb hwbVar) {
        ogo.e(hwbVar, "mdd");
        this.f = okdVar;
        this.b = hwbVar;
        this.d = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(eoj eojVar, String str, String str2, oei oeiVar) {
        eoh eohVar;
        int i;
        Map map;
        if (oeiVar instanceof eoh) {
            eohVar = (eoh) oeiVar;
            int i2 = eohVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eohVar.c = i2 - Integer.MIN_VALUE;
                Object obj = eohVar.a;
                Object obj2 = oeq.a;
                i = eohVar.c;
                if (i == 0) {
                    if (i == 1) {
                        str = eohVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    if (d(str, str2)) {
                        eohVar.d = str;
                        eohVar.c = 1;
                        obj = eojVar.b(eohVar);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        return null;
                    }
                }
                map = (Map) obj;
                if (map == null) {
                    return (String) map.get(str);
                }
                return null;
            }
        }
        eohVar = new eoh(eojVar, oeiVar);
        Object obj3 = eohVar.a;
        Object obj22 = oeq.a;
        i = eohVar.c;
        if (i == 0) {
        }
        map = (Map) obj3;
        if (map == null) {
        }
    }

    public static final String c(String str) {
        try {
            ohj o = ogl.o(34, 64);
            ogo.e(o, "range");
            String substring = str.substring(o.c().intValue(), o.b().intValue() + 1);
            ogo.d(substring, "substring(...)");
            return substring;
        } catch (IndexOutOfBoundsException e2) {
            ((lpe) a.l().i(e2)).s("Fail to extract file group directory name.");
            return null;
        }
    }

    public static final boolean d(String str, String str2) {
        ogo.e(str, "directoryName");
        ogo.e(str2, "relativePath");
        if (str.length() == 30 && ogy.Q(str2, "/files/datadownload/shared/public/")) {
            return e.matcher(str).matches();
        }
        return false;
    }

    public final Object b(oei oeiVar) {
        return ogo.u(this.f, new eoi(this, null), oeiVar);
    }
}
