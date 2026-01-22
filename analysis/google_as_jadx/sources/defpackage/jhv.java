package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.HashMap;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: jhv  reason: default package */
/* loaded from: classes.dex */
public final class jhv {
    public static final /* synthetic */ int a = 0;
    private static final Object b;
    private static volatile jzm c;
    private static final bdy d;

    static {
        new ConcurrentHashMap();
        d = new bdy(jhq.a, (byte[]) null);
        b = new Object();
        c = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0023, code lost:
        if (r4 != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(File file) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            boolean z = true;
            for (File file2 : listFiles) {
                if (z && a(file2)) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (file.delete()) {
            return true;
        }
        return false;
    }

    public static kas b(jgz jgzVar) {
        jzj a2 = jzk.a();
        Pattern pattern = jxl.a;
        jxk jxkVar = new jxk(jgzVar.b);
        jxkVar.c("phenotype");
        jxkVar.d("all_accounts.pb");
        a2.e(jxkVar.a());
        a2.d(jhq.a);
        a2.a = kzi.h(d);
        a2.c();
        jzk a3 = a2.a();
        jzm jzmVar = c;
        if (jzmVar == null) {
            synchronized (b) {
                jzmVar = c;
                if (jzmVar == null) {
                    kaw kawVar = kaw.a;
                    HashMap hashMap = new HashMap();
                    mar b2 = jgzVar.b();
                    nzn e = jgzVar.e();
                    hfc.A(kaj.a, hashMap);
                    jzm jzmVar2 = new jzm(b2, e, kawVar, hashMap);
                    c = jzmVar2;
                    jzmVar = jzmVar2;
                }
            }
        }
        return jzmVar.a(a3);
    }
}
