package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.as.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
/* compiled from: PG */
/* renamed from: jro  reason: default package */
/* loaded from: classes.dex */
public final class jro {
    public static String a;
    private static volatile njc b;
    private static volatile njc c;
    private static volatile njz d;
    private static Method e;

    public jro() {
    }

    public static njc a() {
        njc njcVar = b;
        if (njcVar == null) {
            synchronized (jro.class) {
                njcVar = b;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.ActivityStarter", "ShowDownloadDialog");
                    a2.b();
                    jrs jrsVar = jrs.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(jrsVar);
                    a2.b = new oal(jrt.a);
                    njcVar = a2.a();
                    b = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static njc b() {
        njc njcVar = c;
        if (njcVar == null) {
            synchronized (jro.class) {
                njcVar = c;
                if (njcVar == null) {
                    niz a2 = njc.a();
                    a2.c = njb.UNARY;
                    a2.d = njc.c("java.com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.ActivityStarter", "UpdateDownloadConfirmation");
                    a2.b();
                    jru jruVar = jru.a;
                    mnl mnlVar = oam.a;
                    a2.a = new oal(jruVar);
                    a2.b = new oal(jrv.a);
                    njcVar = a2.a();
                    c = njcVar;
                }
            }
        }
        return njcVar;
    }

    public static final jrx c() {
        mns createBuilder = jrx.a.createBuilder();
        String uuid = UUID.randomUUID().toString();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        jrx jrxVar = (jrx) createBuilder.b;
        uuid.getClass();
        jrxVar.b |= 1;
        jrxVar.c = uuid;
        return (jrx) createBuilder.m();
    }

    public static String d(int i) {
        return Integer.toString(a.z(i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        if (r3.equals("directboot-files") != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final File e(Uri uri, Context context) {
        File filesDir;
        if (uri.getScheme().equals("android")) {
            if (!uri.getPathSegments().isEmpty()) {
                if (TextUtils.isEmpty(uri.getQuery())) {
                    ArrayList arrayList = new ArrayList(uri.getPathSegments());
                    char c2 = 0;
                    String str = (String) arrayList.get(0);
                    switch (str.hashCode()) {
                        case -1820761141:
                            if (str.equals("external")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 94416770:
                            if (str.equals("cache")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 97434231:
                            if (str.equals("files")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 835260319:
                            if (str.equals("managed")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 988548496:
                            if (str.equals("directboot-cache")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 991565957:
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            if (c2 != 2) {
                                if (c2 != 3) {
                                    if (c2 != 4) {
                                        if (c2 == 5) {
                                            filesDir = context.getExternalFilesDir(null);
                                        } else {
                                            throw new jxw(String.format("Path must start with a valid logical location: %s", uri));
                                        }
                                    } else {
                                        File file = new File(g(context), "managed");
                                        if (arrayList.size() >= 3) {
                                            try {
                                                if (!jxi.c(jxi.a((String) arrayList.get(2)))) {
                                                    throw new jxw("AccountManager cannot be null");
                                                }
                                            } catch (IllegalArgumentException e2) {
                                                throw new jxw(e2);
                                            }
                                        }
                                        filesDir = file;
                                    }
                                } else {
                                    filesDir = context.getCacheDir();
                                }
                            } else {
                                filesDir = g(context);
                            }
                        } else {
                            filesDir = context.createDeviceProtectedStorageContext().getCacheDir();
                        }
                    } else {
                        filesDir = context.createDeviceProtectedStorageContext().getFilesDir();
                    }
                    return new File(filesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
                }
                throw new jxw("Did not expect uri to have query");
            }
            throw new jxw(String.format("Path must start with a valid logical location: %s", uri));
        }
        throw new jxw("Scheme must be 'android'");
    }

    public static File f(Context context) {
        return g(context.createDeviceProtectedStorageContext()).getParentFile();
    }

    public static File g(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            SystemClock.sleep(100L);
            filesDir = context.getFilesDir();
            if (filesDir == null) {
                throw new IllegalStateException("getFilesDir returned null twice.");
            }
        }
        return filesDir;
    }

    public static void h(bd bdVar) {
        if (e == null) {
            try {
                Method declaredMethod = bd.class.getDeclaredMethod("noteStateNotSaved", null);
                e = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e2) {
                s(e2);
            }
        }
        try {
            Method method = e;
            jxc.a(method);
            method.invoke(bdVar, null);
        } catch (IllegalAccessException e3) {
            s(e3);
        } catch (InvocationTargetException e4) {
            s(e4);
        }
    }

    public static String i(int i) {
        return Integer.toString(a.z(i));
    }

    public static final kzi j(String str, int i, lgq lgqVar) {
        ogo.e(str, "locale");
        ArrayList arrayList = new ArrayList();
        for (Object obj : lgqVar) {
            if (ogo.i(((jkw) obj).a.toLanguageTag(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((jkw) obj2).b == i) {
                arrayList2.add(obj2);
            }
        }
        ((lpe) jlp.a.b()).K("LanguagePacks matching given constraints of %s %d: %s", str, Integer.valueOf(i), arrayList2);
        if (arrayList2.isEmpty()) {
            return kyi.a;
        }
        if (arrayList2.size() > 1) {
            ((lpe) jlp.a.b()).E("Multiple LanguagePacks matching constraints of %s %d. Arbitrary pack will be selected.", str, i);
        }
        return kzi.g(arrayList2.get(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [odf, jlh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [jkw] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public static final lhz k(lgh lghVar) {
        ogo.e(lghVar, "packs");
        ?? jlhVar = new jlh(lghVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator b2 = jlhVar.b();
        while (b2.hasNext()) {
            ?? next = b2.next();
            Object a2 = jlhVar.a(next);
            Object obj = linkedHashMap.get(a2);
            if (obj != null || linkedHashMap.containsKey(a2)) {
                next = (jkw) next;
                jkw jkwVar = (jkw) obj;
                if (jkwVar.b > next.b) {
                    next = jkwVar;
                }
            }
            linkedHashMap.put(a2, next);
        }
        return hgz.D(linkedHashMap.values());
    }

    public static final lhz l(lgh lghVar, jno jnoVar) {
        kzi kziVar;
        ogo.e(lghVar, "packs");
        ogo.e(jnoVar, "request");
        ArrayList arrayList = new ArrayList();
        for (Object obj : lghVar) {
            jkw jkwVar = (jkw) obj;
            if ((1 & jnoVar.c) == 0 || ogo.i(jkwVar.a.toLanguageTag(), jnoVar.d)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            jkw jkwVar2 = (jkw) obj2;
            if ((jnoVar.c & 2) == 0 || jkwVar2.b == jnoVar.e) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            jkw jkwVar3 = (jkw) obj3;
            if ((jnoVar.c & 4) != 0) {
                lhz lhzVar = jkwVar3.c;
                mxu b2 = mxu.b(jnoVar.f);
                if (b2 == null) {
                    b2 = mxu.UNKNOWN;
                }
                if (lhzVar.contains(b2)) {
                }
            }
            arrayList3.add(obj3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : arrayList3) {
            jkw jkwVar4 = (jkw) obj4;
            if (jnoVar.g.size() != 0) {
                lph lphVar = jlp.a;
                ogo.b(jkwVar4);
                lgq<msv> C = hgz.C(new moh(jnoVar.g, jno.a));
                if ((jnoVar.c & 4) != 0) {
                    mxu b3 = mxu.b(jnoVar.f);
                    if (b3 == null) {
                        b3 = mxu.UNKNOWN;
                    }
                    kziVar = kzi.g(b3);
                } else {
                    kziVar = kyi.a;
                }
                ogo.e(jkwVar4, "pack");
                ogo.e(C, "requestedFeatures");
                lgy lgyVar = jkwVar4.d;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : lgyVar.entrySet()) {
                    if (((Boolean) kziVar.a(new jld(new jlj((mxu) entry.getKey(), 1), 3)).c(true)).booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        lhz lhzVar2 = (lhz) entry2.getValue();
                        if (!(C instanceof Collection) || !C.isEmpty()) {
                            for (msv msvVar : C) {
                                if (!lhzVar2.contains(msvVar)) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            arrayList4.add(obj4);
        }
        lhz D = hgz.D(arrayList4);
        ((lpe) jlp.a.b()).v("LanguagePacks matching given LanguagePackRequest: %s", D);
        return D;
    }

    public static String m(Context context, String str, long j, int i) {
        Resources resources = context.getApplicationContext().getResources();
        InputStream openRawResource = resources.openRawResource(resources.getIdentifier(str, "raw", resources.getResourcePackageName(R.id.dummy_placeholder)));
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            openRawResource.skip(j);
            if (i <= 0) {
                i = Integer.MAX_VALUE;
            }
            while (i > 0) {
                int read = openRawResource.read(bArr, 0, Math.min(i, 1024));
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                i -= read;
            }
            openRawResource.close();
            try {
                return byteArrayOutputStream.toString("UTF-8");
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException("Unsupported encoding UTF8. This should always be supported.", e2);
            }
        } catch (IOException e3) {
            throw new RuntimeException("Failed to read license or metadata text.", e3);
        }
    }

    public static String n(ZipEntry zipEntry) {
        String name = zipEntry.getName();
        if (name.contains("..")) {
            for (File file = new File(name); file != null; file = file.getParentFile()) {
                if (file.getName().equals("..")) {
                    throw new ZipException("Illegal name: ".concat(String.valueOf(name)));
                }
            }
        }
        return name;
    }

    public static final jiq o(StringBuilder sb, List list) {
        return new jiq(sb.toString(), list);
    }

    public static final void p(String str, String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                if (i > 0) {
                    sb.append(str);
                }
                sb.append(strArr[i]);
            }
        }
    }

    public static final par q(jrm jrmVar) {
        njz njzVar = d;
        if (njzVar == null) {
            synchronized (jro.class) {
                njzVar = d;
                if (njzVar == null) {
                    par parVar = new par("java.com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.ActivityStarter");
                    parVar.j(a());
                    parVar.j(b());
                    njzVar = new njz(parVar);
                    d = njzVar;
                }
            }
        }
        HashMap hashMap = new HashMap();
        njc a2 = a();
        obd obdVar = new obd(new jrn(jrmVar, 0));
        String str = njzVar.a;
        nxl.s(a2, obdVar, str, hashMap);
        nxl.s(b(), new obd(new jrn(jrmVar, 1)), str, hashMap);
        return nxl.S(str, njzVar, hashMap);
    }

    public static final /* synthetic */ bdy r(mns mnsVar) {
        ogo.e(mnsVar, "builder");
        return new bdy(mnsVar, (byte[]) null);
    }

    private static void s(Throwable th) {
        throw new IllegalStateException("Could not access method FragmentManager#noteStateNotSaved", th);
    }

    public jro(kzi kziVar) {
        Boolean bool = false;
        kziVar.c(bool);
        bool.getClass();
        new Random(hnd.K().toEpochMilli());
    }
}
