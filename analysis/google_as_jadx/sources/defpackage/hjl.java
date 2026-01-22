package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import j$.time.Instant;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hjl  reason: default package */
/* loaded from: classes.dex */
public class hjl {
    public static hjl a;

    public hjl() {
    }

    private static hmi A(PackageInfo packageInfo, hmi... hmiVarArr) {
        if (packageInfo.signatures != null) {
            if (packageInfo.signatures.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            hjg hjgVar = new hjg(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < hmiVarArr.length; i++) {
                if (hmiVarArr[i].equals(hjgVar)) {
                    return hmiVarArr[i];
                }
            }
        }
        return null;
    }

    private final izd B(hie hieVar, izd izdVar) {
        Object obj = null;
        if (!(hieVar instanceof izf)) {
            if (hieVar instanceof izq) {
                return B(((izq) hieVar).c, izdVar);
            }
            if (hieVar instanceof izs) {
                Iterator it = izdVar.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (ogo.i(((izd) next).a, ((izs) hieVar).c)) {
                        obj = next;
                        break;
                    }
                }
                return (izd) obj;
            } else if (hieVar instanceof izt) {
                return B(((izt) hieVar).c, izdVar);
            } else {
                if (ogo.i(hieVar, izg.c) || ogo.i(hieVar, izh.c) || ogo.i(hieVar, izi.c) || ogo.i(hieVar, izj.c) || ogo.i(hieVar, izk.c) || ogo.i(hieVar, izl.c) || ogo.i(hieVar, izn.c) || ogo.i(hieVar, izo.c) || ogo.i(hieVar, izp.c) || ogo.i(hieVar, izr.c) || ogo.i(hieVar, izw.c) || ogo.i(hieVar, izx.c) || (hieVar instanceof izm) || (hieVar instanceof izu) || (hieVar instanceof izv) || (hieVar instanceof izy)) {
                    return null;
                }
                throw new obz();
            }
        }
        izf izfVar = (izf) hieVar;
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
        r6 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f A[Catch: IllegalArgumentException -> 0x00a5, TryCatch #0 {IllegalArgumentException -> 0x00a5, blocks: (B:17:0x002a, B:19:0x002f, B:21:0x0038, B:23:0x003e, B:26:0x0045, B:28:0x0054, B:29:0x0060, B:31:0x0069, B:33:0x006f, B:35:0x007a, B:36:0x0084, B:38:0x008c, B:43:0x009d, B:44:0x00a4, B:30:0x0065, B:18:0x002d), top: B:52:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d A[Catch: IllegalArgumentException -> 0x00a5, TryCatch #0 {IllegalArgumentException -> 0x00a5, blocks: (B:17:0x002a, B:19:0x002f, B:21:0x0038, B:23:0x003e, B:26:0x0045, B:28:0x0054, B:29:0x0060, B:31:0x0069, B:33:0x006f, B:35:0x007a, B:36:0x0084, B:38:0x008c, B:43:0x009d, B:44:0x00a4, B:30:0x0065, B:18:0x002d), top: B:52:0x0028 }] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(PackageInfo packageInfo) {
        boolean z;
        hmi A;
        lgq lgqVar;
        lgq lgqVar2;
        ApplicationInfo applicationInfo;
        if (packageInfo != null && (("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) && ((applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 129) == 0))) {
            z = false;
        } else {
            z = true;
        }
        if (packageInfo == null) {
            return false;
        }
        try {
            if (z) {
                lgqVar = hji.b;
            } else {
                lgqVar = hji.a;
            }
            int i = hna.a;
            hgz.am(true);
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo != null && !signingInfo.hasMultipleSigners() && signingInfo.getSigningCertificateHistory() != null) {
                int i2 = lgq.d;
                lgl lglVar = new lgl();
                for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                    lglVar.h(signature.toByteArray());
                }
                lgqVar2 = lglVar.f();
                if (lgqVar2.isEmpty()) {
                    lgq bv = lgqVar2.bv();
                    int size = bv.size();
                    int i3 = 0;
                    while (i3 < size) {
                        byte[] bArr = (byte[]) bv.get(i3);
                        lnr listIterator = lgqVar.listIterator();
                        while (true) {
                            int i4 = i3 + 1;
                            if (listIterator.hasNext()) {
                                if (Arrays.equals(bArr, (byte[]) listIterator.next())) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            int i5 = lgq.d;
            lgqVar2 = lmc.a;
            if (lgqVar2.isEmpty()) {
            }
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            if (z) {
                A = A(packageInfo, hji.c);
            } else {
                A = A(packageInfo, hji.c[0]);
            }
            if (A == null) {
                return false;
            }
            return true;
        }
    }

    public static hvl b(huq huqVar) {
        byte[] byteArray = huqVar.toByteArray();
        mnl mnlVar = mnl.a;
        mpt mptVar = mpt.a;
        return (hvl) mnz.parseFrom(hvl.a, byteArray, mnl.a);
    }

    public static kac c(Context context, maq maqVar, iet ietVar, ico icoVar, kzi kziVar) {
        kaa a2 = kac.a(context, maqVar);
        a2.c = gsc.u("gms_icing_mdd_groups", kziVar);
        a2.b();
        a2.d = new igl(icoVar);
        a2.c(new igm(ietVar, 1));
        return a2.a();
    }

    public static kac d(Context context, maq maqVar, iet ietVar, ico icoVar, kzi kziVar) {
        kaa a2 = kac.a(context, maqVar);
        a2.c = gsc.u("gms_icing_mdd_shared_files", kziVar);
        a2.b();
        a2.d = new igl(icoVar);
        a2.c(new igm(ietVar, 0));
        return a2.a();
    }

    public static hvs e(String str) {
        try {
            return (hvs) gsc.s(str, hvs.a.getParserForType());
        } catch (NullPointerException | mor e) {
            throw new igj("Failed to deserialize key:".concat(String.valueOf(str)), e);
        }
    }

    public static File f(Context context, kzi kziVar) {
        String str = "gms_icing_mdd_garbage_file";
        if (kziVar != null && kziVar.e()) {
            str = "gms_icing_mdd_garbage_file".concat((String) kziVar.b());
        }
        return new File(context.getFilesDir(), str);
    }

    public static String g(hvs hvsVar) {
        return Base64.encodeToString(hvsVar.toByteArray(), 3);
    }

    public static long h(hvj hvjVar) {
        if (hvjVar.l == 0) {
            return Long.MAX_VALUE;
        }
        return TimeUnit.SECONDS.toMillis(hvjVar.l);
    }

    public static Uri i(Uri uri, hvh hvhVar) {
        String[] split;
        Uri.Builder buildUpon = uri.buildUpon();
        if (hvhVar.p.isEmpty()) {
            String str = hvhVar.d;
            buildUpon.appendPath(str.substring(str.lastIndexOf("/") + 1));
        } else {
            for (String str2 : hvhVar.p.split("/", -1)) {
                if (!str2.isEmpty()) {
                    buildUpon.appendPath(str2);
                }
            }
        }
        return buildUpon.build();
    }

    public static Uri j(Context context, kzi kziVar, hvj hvjVar) {
        String str;
        if (!hvjVar.w.isEmpty()) {
            str = hvjVar.w;
        } else {
            str = hvjVar.d;
        }
        int C = a.C(hvjVar.j);
        if (C == 0) {
            C = 1;
        }
        return hie.c(context, kziVar).buildUpon().appendPath("links").build().buildUpon().appendPath(hie.f(C)).build().buildUpon().appendPath(str).build();
    }

    public static hvj k(hvj hvjVar, long j) {
        hvi hviVar = hvjVar.c;
        if (hviVar == null) {
            hviVar = hvi.a;
        }
        mns builder = hviVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        hvi hviVar2 = (hvi) builder.b;
        hviVar2.b |= 1;
        hviVar2.c = j;
        hvi hviVar3 = (hvi) builder.m();
        mns builder2 = hvjVar.toBuilder();
        if (!builder2.b.isMutable()) {
            builder2.o();
        }
        hvj hvjVar2 = (hvj) builder2.b;
        hviVar3.getClass();
        hvjVar2.c = hviVar3;
        hvjVar2.b |= 1;
        return (hvj) builder2.m();
    }

    public static String l(hvh hvhVar) {
        if (m(hvhVar)) {
            return hvhVar.i;
        }
        return hvhVar.g;
    }

    public static boolean m(hvh hvhVar) {
        if ((hvhVar.b & 32) != 0) {
            ncm ncmVar = hvhVar.h;
            if (ncmVar == null) {
                ncmVar = ncm.a;
            }
            for (ncl nclVar : ncmVar.b) {
                if (nclVar.b == 4) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean n(String str, lhz lhzVar) {
        boolean z;
        if (str.isEmpty()) {
            return false;
        }
        int indexOf = str.indexOf(58);
        if (indexOf >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aq(z, "Invalid url: %s", str);
        String substring = str.substring(0, indexOf);
        lnq it = lhzVar.iterator();
        while (it.hasNext()) {
            if (knj.u(substring, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean o(hvh hvhVar) {
        return n(hvhVar.d, new lmy("inlinefile"));
    }

    public static boolean p(hvj hvjVar) {
        if (!hvjVar.n) {
            return false;
        }
        for (hvh hvhVar : hvjVar.o) {
            int A = a.A(hvhVar.m);
            if (A != 0 && A == 2) {
                return false;
            }
        }
        return true;
    }

    public static boolean q(hvh hvhVar) {
        return n(hvhVar.d, lhz.J("file", "asset"));
    }

    public static boolean r(long j) {
        if (j <= hfc.j()) {
            return true;
        }
        return false;
    }

    public static mqg s(Instant instant) {
        ogo.e(instant, "<this>");
        mns createBuilder = mqg.a.createBuilder();
        long epochSecond = instant.getEpochSecond();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((mqg) createBuilder.b).b = epochSecond;
        int nano = instant.getNano();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((mqg) createBuilder.b).c = nano;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return (mqg) m;
    }

    public static /* synthetic */ jbm t(String str, Instant instant) {
        ogo.e(str, "associatedPackageName");
        ogo.e(instant, "created");
        ogo.e(instant, "updated");
        List N = obr.N(str);
        ogo.e(N, "associatedPackageNames");
        ogo.e(instant, "created");
        ogo.e(instant, "updated");
        mns createBuilder = jbm.a.createBuilder();
        mqg s = s(instant);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        jbm jbmVar = (jbm) createBuilder.b;
        s.getClass();
        jbmVar.c = s;
        jbmVar.b |= 1;
        mqg s2 = s(instant);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        jbm jbmVar2 = (jbm) mnzVar;
        s2.getClass();
        jbmVar2.d = s2;
        jbmVar2.b |= 2;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        jbm jbmVar3 = (jbm) createBuilder.b;
        moo mooVar = jbmVar3.e;
        if (!mooVar.c()) {
            jbmVar3.e = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(N, jbmVar3.e);
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return (jbm) m;
    }

    public static void u(mpk mpkVar) {
        ogo.e(mpkVar, "defaultInstance");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(Set set) {
        if (set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            jbd jbdVar = (jbd) it.next();
            if (jbdVar == jbd.a || jbdVar == jbd.b) {
                return true;
            }
            while (it.hasNext()) {
            }
        }
        return false;
    }

    public static Set x(jad jadVar) {
        Set<Class> d = jadVar.d();
        ArrayList arrayList = new ArrayList(obr.aC(d));
        for (Class cls : d) {
            arrayList.add(hie.p(cls));
        }
        return obr.ax(arrayList);
    }

    public static void y(Context context, kzi kziVar, hvj hvjVar, nzn nznVar) {
        Uri j = j(context, kziVar, hvjVar);
        if (nznVar.o(j)) {
            jys jysVar = new jys();
            jysVar.a = true;
            Void r0 = (Void) nznVar.j(j, jysVar);
        }
    }

    public static hjl z(List list) {
        if (list.isEmpty()) {
            return jbj.b;
        }
        return new jbi(list);
    }

    public final izd v(String str, izd izdVar) {
        ogo.e(izdVar, "dataTypeDescriptor");
        Object obj = izdVar.b.get(str);
        if (obj != null) {
            return B((hie) obj, izdVar);
        }
        String str2 = izdVar.a;
        throw new IllegalArgumentException("Field '" + str + "' not found in '" + str2 + "'.");
    }

    public hjl(byte[] bArr) {
    }

    public hjl(Context context) {
        context.getApplicationContext();
    }
}
