package defpackage;

import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.text.TextUtils;
import android.util.JsonWriter;
import android.util.Pair;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: hfc  reason: default package */
/* loaded from: classes.dex */
public class hfc {
    public static volatile njc d;
    public static pac e;

    public hfc() {
    }

    public static void A(kau kauVar, HashMap hashMap) {
        String a = kauVar.a(jze.a);
        hgz.af(!hashMap.containsKey(a), "There is already a factory registered for the ID %s", a);
        hashMap.put(a, kauVar);
    }

    public static void B(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static File C(Uri uri) {
        if (uri.getScheme().equals("file")) {
            if (TextUtils.isEmpty(uri.getQuery())) {
                if (TextUtils.isEmpty(uri.getAuthority())) {
                    return new File(uri.getPath());
                }
                throw new jxw("Did not expect uri to have authority");
            }
            throw new jxw("Did not expect uri to have query");
        }
        throw new jxw("Scheme must be 'file'");
    }

    public static Uri D(Uri.Builder builder, lgl lglVar) {
        return builder.encodedFragment(jyf.a(lglVar.f())).build();
    }

    public static Pair E(final ParcelFileDescriptor parcelFileDescriptor) {
        return Pair.create(new Uri.Builder().scheme("fd").opaquePart(String.valueOf(parcelFileDescriptor.getFd())).build(), new Closeable() { // from class: jxn
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                parcelFileDescriptor.close();
            }
        });
    }

    public static Uri F(String str, String str2, long j) {
        Uri.Builder path = new Uri.Builder().scheme("blobstore").authority(str2).path(str);
        if (jxm.a(str)) {
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            if (!TextUtils.equals(str, "*.lease")) {
                path.appendQueryParameter("expiryDateSecs", String.valueOf(j));
            }
        }
        Uri build = path.build();
        List<String> pathSegments = build.getPathSegments();
        if (pathSegments.size() == 1) {
            String str3 = pathSegments.get(0);
            if (jxm.a.c(str3).size() == 1 || (jxm.a(str3) && !TextUtils.equals(str3, ".lease"))) {
                if (TextUtils.isEmpty(build.getQuery()) || (build.getQueryParameterNames().size() == 1 && build.getQueryParameter("expiryDateSecs") != null)) {
                    return build;
                }
                throw new jxw(String.format("The uri query is malformed, expected %s but found query %s", "expiryDateSecs=<expiryDateSecs>", build.getQuery()));
            }
        }
        throw new jxw(String.format("The uri is malformed, expected %s or %s but found %s", "<non_empty_checksum>", "<non_empty_checksum>.lease", build.getPath()));
    }

    public static IOException G(nzn nznVar, Uri uri, IOException iOException, String str) {
        try {
            jyq jyqVar = new jyq();
            jyqVar.b();
            File file = (File) nznVar.j(uri, jyqVar);
            if (file.exists()) {
                if (file.isFile()) {
                    if (file.canRead()) {
                        if (file.canWrite()) {
                            return J(file, iOException, str);
                        }
                        return J(file, iOException, str);
                    } else if (file.canWrite()) {
                        return J(file, iOException, str);
                    } else {
                        return J(file, iOException, str);
                    }
                } else if (file.canRead()) {
                    if (file.canWrite()) {
                        return J(file, iOException, str);
                    }
                    return J(file, iOException, str);
                } else if (file.canWrite()) {
                    return J(file, iOException, str);
                } else {
                    return J(file, iOException, str);
                }
            }
            return J(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    private final Object H(mcx mcxVar, int i) {
        if (i < 5) {
            int r = mcxVar.r();
            int i2 = r - 1;
            if (i2 != 0) {
                if (i2 != 5) {
                    if (i2 != 6) {
                        if (i2 == 7) {
                            return Boolean.valueOf(mcxVar.q());
                        }
                        throw new iiv("Unsupported extra type found: " + a.n(r) + ": " + mcxVar.f());
                    }
                    return Integer.valueOf(mcxVar.b());
                }
                return mcxVar.j();
            }
            mcxVar.l();
            ArrayList arrayList = new ArrayList();
            while (mcxVar.p()) {
                arrayList.add(H(mcxVar, i + 1));
            }
            mcxVar.n();
            return arrayList;
        }
        throw new iiv("Array has a depth greater than max of 5: ".concat(mcxVar.f()));
    }

    private static IOException I(File file, IOException iOException, String str) {
        String concat;
        try {
            String str2 = "Inoperable file:" + String.format(Locale.US, " canonical[%s] freeSpace[%d] protoName[%s]", file.getCanonicalPath(), Long.valueOf(file.getFreeSpace()), str);
            try {
                concat = str2 + String.format(Locale.US, " mode[%d]", Integer.valueOf(Os.stat(file.getCanonicalPath()).st_mode));
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            concat = "Inoperable file:".concat(" failed");
        }
        return new IOException(concat, iOException);
    }

    private static IOException J(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return I(file, iOException, str);
        }
        if (parentFile.exists()) {
            if (parentFile.isDirectory()) {
                if (parentFile.canRead()) {
                    if (parentFile.canWrite()) {
                        return I(file, iOException, str);
                    }
                    return I(file, iOException, str);
                } else if (parentFile.canWrite()) {
                    return I(file, iOException, str);
                } else {
                    return I(file, iOException, str);
                }
            } else if (parentFile.canRead()) {
                if (parentFile.canWrite()) {
                    return I(file, iOException, str);
                }
                return I(file, iOException, str);
            } else if (parentFile.canWrite()) {
                return I(file, iOException, str);
            } else {
                return I(file, iOException, str);
            }
        }
        return I(file, iOException, str);
    }

    public static oap a(nfx nfxVar) {
        return oap.c(new hfb(), nfxVar);
    }

    public static lgq b(hei heiVar, heh hehVar) {
        return heiVar.b(hehVar, hehVar.b);
    }

    public static Boolean c(hei heiVar, heb hebVar) {
        return heiVar.d(hebVar, hebVar.b);
    }

    public static Float d(hei heiVar, hed hedVar) {
        return heiVar.h(hedVar, hedVar.b);
    }

    public static Integer e(hei heiVar, hee heeVar) {
        return heiVar.j(heeVar, heeVar.b);
    }

    public static Long f(hei heiVar, hef hefVar) {
        return heiVar.l(hefVar, hefVar.b);
    }

    public static String g(hei heiVar, heg hegVar) {
        return heiVar.n(hegVar, hegVar.b);
    }

    public static boolean h(Collection collection, final String str) {
        return Collection.EL.stream(collection).anyMatch(new Predicate() { // from class: hdz
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((String) obj).startsWith(str);
            }
        });
    }

    public static boolean i(ncm ncmVar) {
        try {
            jzc.a(ncmVar);
            return true;
        } catch (IllegalArgumentException e2) {
            iey.k(e2, "Invalid transform specification");
            return false;
        }
    }

    public static long j() {
        return hnd.K().toEpochMilli();
    }

    public static to k(Context context) {
        to l = l(context);
        l.f(context.getResources().getString(R.string.mdd_foreground_service_notification_title));
        l.i(17301629);
        return l;
    }

    public static to l(Context context) {
        to toVar = new to(context, "download-notification-channel-id");
        toVar.n = "service";
        toVar.d(8, true);
        return toVar;
    }

    public static String m(Context context) {
        return context.getResources().getString(R.string.mdd_notification_download_failed);
    }

    public static void n(Context context, Class cls, String str) {
        Intent intent = new Intent(context, cls);
        intent.putExtra("key", str);
        context.startForegroundService(intent);
    }

    public static void o(Context context, Class cls, String str) {
        Intent intent = new Intent(context, cls);
        intent.putExtra("stop-service", true);
        intent.putExtra("key", str);
        context.startForegroundService(intent);
    }

    public static String p(Object obj) {
        String simpleName;
        if (obj == null) {
            return "-";
        }
        if (obj instanceof ilo) {
            simpleName = ((ilo) obj).a();
        } else {
            simpleName = obj.getClass().getSimpleName();
        }
        int hashCode = obj.hashCode();
        return simpleName + ":" + hashCode;
    }

    static int q(String str, int i) {
        int length = str.length();
        if (i >= length) {
            return -1;
        }
        int indexOf = str.indexOf(10, i);
        if (indexOf == -1) {
            return length - 1;
        }
        return indexOf;
    }

    public static ild r(String str, int i) {
        int i2;
        int q = q(str, i);
        ild ildVar = null;
        while (q > 0) {
            if (q >= str.length()) {
                i2 = str.length() - 1;
            } else {
                i2 = q;
            }
            int i3 = i;
            while (i3 <= i2 && Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            if (i3 > i && i3 <= i2 - 2 && str.charAt(i3) == 'a' && str.charAt(i3 + 1) == 't' && Character.isWhitespace(str.charAt(i3 + 2))) {
                if (ildVar == null) {
                    ildVar = new ild();
                    ildVar.a = i;
                    ildVar.c = str;
                }
                ildVar.b = q;
            } else if (ildVar != null) {
                break;
            }
            i = q + 1;
            q = q(str, i);
        }
        return ildVar;
    }

    public static String s(Throwable th, int i) {
        String str = th.getClass().getName() + ": " + th.getMessage();
        Throwable cause = th.getCause();
        if (cause != null) {
            if (i >= 5) {
                return str.concat("\n(...)");
            }
            return str + "\nCaused by: " + s(cause, i + 1);
        }
        return str;
    }

    public static Throwable t(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            Class<?> cls = th.getClass();
            if (cls.equals(ExecutionException.class) || cls.equals(luu.class)) {
                return t(cause);
            }
        }
        return th;
    }

    public static void u(AssetManager assetManager, String str, File file) {
        lub lubVar = new lub();
        try {
            InputStream open = assetManager.open(str);
            lubVar.c(open);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            lubVar.c(bufferedOutputStream);
            ltz.a(open, bufferedOutputStream);
        } finally {
        }
    }

    public static void v(JsonWriter jsonWriter, ilx ilxVar) {
        for (String str : ilxVar.c()) {
            Object a = ilxVar.a(str);
            if (a != null) {
                jsonWriter.name(str).value(a.toString());
            }
        }
    }

    public static boolean x(Future future) {
        if (future != null && future.isDone()) {
            try {
                mgb.P(future);
                return true;
            } catch (CancellationException | ExecutionException unused) {
            }
        }
        return false;
    }

    public static Uri y(Uri uri, String str) {
        return uri.buildUpon().path(String.valueOf(uri.getPath()).concat(str)).build();
    }

    public static man z(man manVar) {
        return lys.g(manVar, new kzb(), lzj.a);
    }

    public final Object w(mcx mcxVar) {
        return H(mcxVar, 0);
    }

    public hfc(byte[] bArr) {
    }

    public hfc(Context context) {
        context.getPackageName();
        AccountManager.get(context);
    }
}
