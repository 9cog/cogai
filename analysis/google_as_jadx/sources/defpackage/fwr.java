package defpackage;

import android.content.pm.PackageManager;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fwr  reason: default package */
/* loaded from: classes.dex */
public final class fwr {
    private static final lph a;
    private static final String b;
    private final PackageManager c;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        b = "fwr";
    }

    public fwr(PackageManager packageManager) {
        ogo.e(packageManager, "packageManager");
        this.c = packageManager;
    }

    public final String a(fww fwwVar) {
        List<fxj> list = fwwVar.c;
        ArrayList arrayList = new ArrayList(obr.aC(list));
        for (fxj fxjVar : list) {
            arrayList.add(fxjVar.b());
        }
        return b(obr.aE(obr.ao(arrayList), null, null, null, 0, null, null, 63), fwwVar.b.a);
    }

    public final String b(String str, String str2) {
        try {
            PackageManager packageManager = this.c;
            lta ltaVar = eiy.a;
            Charset charset = StandardCharsets.UTF_8;
            ogo.e(str2, "packageName");
            ogo.e(packageManager, "packageManager");
            ogo.e(str, "stringPayload");
            ogo.e(charset, "hashCharSet");
            long j = packageManager.getPackageInfo(str2, 0).firstInstallTime;
            lta ltaVar2 = eiy.a;
            return ltaVar2.a(str2 + j + str, charset).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            ((lpe) a.h()).G("[%s] Package %s could not be found.", b, str2);
            return null;
        } catch (UnsupportedCharsetException unused2) {
            ((lpe) a.h()).v("[%s] Failed to compute secure hash because unsupported characters", b);
            return null;
        }
    }
}
