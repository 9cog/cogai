package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Pair;
import com.google.android.libraries.barhopper.Barcode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* compiled from: PG */
/* renamed from: azp  reason: default package */
/* loaded from: classes.dex */
public final class azp {
    public static final Map a = new HashMap();
    private static final Set b = new HashSet();
    private static final byte[] c = {80, 75, 3, 4};

    public static bab a(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return b(context.getAssets().open(str), str2);
            }
            return d(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new bab((Throwable) e);
        }
    }

    public static bab b(InputStream inputStream, String str) {
        try {
            ozc ozcVar = new ozc(oyt.c(inputStream));
            String[] strArr = bfl.a;
            return j(new bfm(ozcVar), str, true);
        } finally {
            bfx.e(inputStream);
        }
    }

    public static bab c(Context context, int i, String str) {
        try {
            ozc ozcVar = new ozc(oyt.c(context.getResources().openRawResource(i)));
            if (l(ozcVar).booleanValue()) {
                return d(context, new ZipInputStream(new ozb(ozcVar)), str);
            }
            return b(new ozb(ozcVar), str);
        } catch (Resources.NotFoundException e) {
            return new bab((Throwable) e);
        }
    }

    public static bab d(Context context, ZipInputStream zipInputStream, String str) {
        bab babVar;
        erc ercVar;
        String[] split;
        String[] split2;
        try {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                babVar = null;
                Object obj = null;
                while (nextEntry != null) {
                    String name = nextEntry.getName();
                    if (name.contains("__MACOSX")) {
                        zipInputStream.closeEntry();
                    } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                        zipInputStream.closeEntry();
                    } else if (nextEntry.getName().contains(".json")) {
                        ozc ozcVar = new ozc(oyt.c(zipInputStream));
                        String[] strArr = bfl.a;
                        obj = j(new bfm(ozcVar), null, false).a;
                    } else {
                        if (!name.contains(".png") && !name.contains(".webp") && !name.contains(".jpg") && !name.contains(".jpeg")) {
                            if (!name.contains(".ttf") && !name.contains(".otf")) {
                                zipInputStream.closeEntry();
                            }
                            String str2 = name.split("/")[split2.length - 1];
                            String str3 = str2.split("\\.")[0];
                            File file = new File(context.getCacheDir(), str2);
                            new FileOutputStream(file);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                bfq.b("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                            }
                            Typeface createFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                bfq.a("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            hashMap2.put(str3, createFromFile);
                        }
                        hashMap.put(name.split("/")[split.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
                if (obj == null) {
                    babVar = new bab((Throwable) new IllegalArgumentException("Unable to parse composition"));
                } else {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str4 = (String) entry.getKey();
                        Iterator it = ((azj) obj).b.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ercVar = (erc) it.next();
                                if (ercVar.a.equals(str4)) {
                                    break;
                                }
                            } else {
                                ercVar = null;
                                break;
                            }
                        }
                        if (ercVar != null) {
                            ercVar.e = bfx.c((Bitmap) entry.getValue(), ercVar.b, ercVar.c);
                        }
                    }
                    for (Map.Entry entry2 : hashMap2.entrySet()) {
                        boolean z = false;
                        for (bcc bccVar : ((azj) obj).c.values()) {
                            if (((String) bccVar.a).equals(entry2.getKey())) {
                                bccVar.d = (Typeface) entry2.getValue();
                                z = true;
                            }
                        }
                        if (!z) {
                            bfq.a("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                        }
                    }
                    if (hashMap.isEmpty()) {
                        for (Map.Entry entry3 : ((azj) obj).b.entrySet()) {
                            erc ercVar2 = (erc) entry3.getValue();
                            if (ercVar2 == null) {
                                break;
                            }
                            String str5 = ercVar2.a;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                                try {
                                    byte[] decode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                                    ercVar2.e = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                                } catch (IllegalArgumentException e) {
                                    bfq.b("data URL did not have correct base64 format.", e);
                                }
                            }
                        }
                    }
                    Iterator it2 = ((azj) obj).b.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Map.Entry entry4 = (Map.Entry) it2.next();
                            if (((erc) entry4.getValue()).e == null) {
                                babVar = new bab((Throwable) new IllegalStateException("There is no image for ".concat(((erc) entry4.getValue()).a)));
                                break;
                            }
                        } else {
                            if (str != null) {
                                bcg.a.a(str, (azj) obj);
                            }
                            babVar = new bab(obj);
                        }
                    }
                }
            } catch (IOException e2) {
                babVar = new bab((Throwable) e2);
            }
            return babVar;
        } finally {
            bfx.e(zipInputStream);
        }
    }

    public static bae e(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return k(str2, new Callable() { // from class: azm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return azp.a(applicationContext, str, str2);
            }
        });
    }

    public static bae f(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return k(str, new Callable() { // from class: azl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Map map = azp.a;
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return azp.c(context2, i, str);
            }
        });
    }

    public static bae g(final Context context, final String str, final String str2) {
        return k(str2, new Callable() { // from class: azk
            /* JADX WARN: Can't wrap try/catch for region: R(12:55|(1:57)|58|(7:67|(1:69)(1:83)|(2:73|(1:75))|76|77|78|79)|84|(1:86)(1:88)|87|(3:71|73|(0))|76|77|78|79) */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x00be, code lost:
                if (r6 == null) goto L154;
             */
            /* JADX WARN: Code restructure failed: missing block: B:90:0x01c5, code lost:
                r10 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:91:0x01c6, code lost:
                defpackage.bfq.b("LottieFetchResult close failed ", r10);
             */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x019b A[Catch: all -> 0x0256, Exception -> 0x0259, TryCatch #10 {all -> 0x0256, blocks: (B:58:0x00e4, B:60:0x00ea, B:63:0x00fb, B:65:0x0103, B:67:0x010b, B:69:0x0113, B:72:0x0124, B:74:0x0128, B:82:0x016b, B:84:0x016f, B:86:0x019b, B:87:0x01bf, B:75:0x013e, B:76:0x0143, B:78:0x0147, B:79:0x015e, B:93:0x01ce, B:94:0x01d2, B:110:0x0245, B:97:0x01d9, B:102:0x020d, B:103:0x0210, B:106:0x0237, B:107:0x023a, B:109:0x023c), top: B:161:0x00e4 }] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() {
                Object obj;
                bab babVar;
                bdv bdvVar;
                bab d;
                bab babVar2;
                bdw bdwVar;
                boolean renameTo;
                Object obj2;
                Pair pair;
                bab b2;
                File file;
                bdw bdwVar2;
                bdx bdxVar;
                Map map = azp.a;
                bdy bdyVar = ayz.a;
                Context context2 = context;
                bdv bdvVar2 = null;
                String message = null;
                bdvVar2 = null;
                if (bdyVar == null) {
                    synchronized (bdy.class) {
                        bdyVar = ayz.a;
                        if (bdyVar == null) {
                            Context applicationContext = context2.getApplicationContext();
                            bdx bdxVar2 = ayz.b;
                            if (bdxVar2 == null) {
                                synchronized (bdx.class) {
                                    bdxVar = ayz.b;
                                    if (bdxVar == null) {
                                        bdxVar = new bdx(new pac(applicationContext, null), (byte[]) null);
                                        ayz.b = bdxVar;
                                    }
                                }
                                bdxVar2 = bdxVar;
                            }
                            bdyVar = new bdy(bdxVar2);
                            ayz.a = bdyVar;
                        }
                    }
                }
                String str3 = str2;
                String str4 = str;
                if (str3 != null) {
                    Object obj3 = bdyVar.a;
                    try {
                        file = new File(((bdx) obj3).a(), bdx.c(str4, bdw.JSON, false));
                        if (!file.exists()) {
                            file = new File(((bdx) obj3).a(), bdx.c(str4, bdw.ZIP, false));
                            if (!file.exists()) {
                                file = null;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (file != null) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        if (file.getAbsolutePath().endsWith(".zip")) {
                            bdwVar2 = bdw.ZIP;
                        } else {
                            bdwVar2 = bdw.JSON;
                        }
                        file.getAbsolutePath();
                        int i = bfq.a;
                        pair = new Pair(bdwVar2, fileInputStream);
                        if (pair != null) {
                        }
                    } else {
                        pair = null;
                        if (pair != null) {
                            bdw bdwVar3 = (bdw) pair.first;
                            InputStream inputStream = (InputStream) pair.second;
                            if (bdwVar3 == bdw.ZIP) {
                                b2 = azp.d(context2, new ZipInputStream(inputStream), str3);
                            } else {
                                b2 = azp.b(inputStream, str3);
                            }
                            obj = b2.a;
                        }
                    }
                }
                obj = null;
                if (obj != null) {
                    babVar = new bab(obj);
                } else {
                    int i2 = bfq.a;
                    try {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.connect();
                            bdvVar = new bdv(httpURLConnection);
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            try {
                                if (bdvVar.a()) {
                                    InputStream inputStream2 = bdvVar.a.getInputStream();
                                    String contentType = bdvVar.a.getContentType();
                                    if (contentType == null) {
                                        contentType = "application/json";
                                    }
                                    if (!contentType.contains("application/zip") && !contentType.contains("application/x-zip") && !contentType.contains("application/x-zip-compressed") && !str4.split("\\?")[0].endsWith(".lottie")) {
                                        bdwVar = bdw.JSON;
                                        if (str3 != null) {
                                            babVar2 = azp.b(new FileInputStream(((bdx) bdyVar.a).b(str4, inputStream2, bdwVar).getAbsolutePath()), str4);
                                        } else {
                                            babVar2 = azp.b(inputStream2, null);
                                        }
                                        if (str3 != null && babVar2.a != null) {
                                            File file2 = new File(((bdx) bdyVar.a).a(), bdx.c(str4, bdwVar, true));
                                            File file3 = new File(file2.getAbsolutePath().replace(".temp", ""));
                                            renameTo = file2.renameTo(file3);
                                            file3.toString();
                                            if (!renameTo) {
                                                bfq.a("Unable to rename cache file " + file2.getAbsolutePath() + " to " + file3.getAbsolutePath() + ".");
                                            }
                                        }
                                        Object obj4 = babVar2.a;
                                        bdvVar.close();
                                        babVar = babVar2;
                                    }
                                    bdw bdwVar4 = bdw.ZIP;
                                    if (str3 != null) {
                                        d = azp.d(context2, new ZipInputStream(new FileInputStream(((bdx) bdyVar.a).b(str4, inputStream2, bdwVar4))), str4);
                                    } else {
                                        d = azp.d(context2, new ZipInputStream(inputStream2), null);
                                    }
                                    babVar2 = d;
                                    bdwVar = bdwVar4;
                                    if (str3 != null) {
                                        File file22 = new File(((bdx) bdyVar.a).a(), bdx.c(str4, bdwVar, true));
                                        File file32 = new File(file22.getAbsolutePath().replace(".temp", ""));
                                        renameTo = file22.renameTo(file32);
                                        file32.toString();
                                        if (!renameTo) {
                                        }
                                    }
                                    Object obj42 = babVar2.a;
                                    bdvVar.close();
                                    babVar = babVar2;
                                } else {
                                    try {
                                        if (!bdvVar.a()) {
                                            String valueOf = String.valueOf(bdvVar.a.getURL());
                                            int responseCode = bdvVar.a.getResponseCode();
                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(bdvVar.a.getErrorStream()));
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                try {
                                                    String readLine = bufferedReader.readLine();
                                                    if (readLine != null) {
                                                        sb.append(readLine);
                                                        sb.append('\n');
                                                    } else {
                                                        try {
                                                            break;
                                                        } catch (Exception unused2) {
                                                        }
                                                    }
                                                } finally {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Exception unused3) {
                                                    }
                                                }
                                            }
                                            message = "Unable to fetch " + valueOf + ". Failed with " + responseCode + "\n" + sb.toString();
                                        }
                                    } catch (IOException e2) {
                                        bfq.b("get error failed ", e2);
                                        message = e2.getMessage();
                                    }
                                    babVar = new bab((Throwable) new IllegalArgumentException(message));
                                    try {
                                        bdvVar.close();
                                    } catch (IOException e3) {
                                        bfq.b("LottieFetchResult close failed ", e3);
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                bdvVar2 = bdvVar;
                                if (bdvVar2 != null) {
                                    try {
                                        bdvVar2.close();
                                    } catch (IOException e4) {
                                        bfq.b("LottieFetchResult close failed ", e4);
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            bdvVar2 = bdvVar;
                            bab babVar3 = new bab((Throwable) e);
                            if (bdvVar2 != null) {
                                try {
                                    bdvVar2.close();
                                } catch (IOException e6) {
                                    bfq.b("LottieFetchResult close failed ", e6);
                                }
                            }
                            babVar = babVar3;
                            if (str3 != null) {
                                bcg.a.a(str3, (azj) obj2);
                            }
                            return babVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (str3 != null && (obj2 = babVar.a) != null) {
                    bcg.a.a(str3, (azj) obj2);
                }
                return babVar;
            }
        });
    }

    public static String h(Context context, int i) {
        String str;
        int i2 = context.getResources().getConfiguration().uiMode & 48;
        StringBuilder sb = new StringBuilder("rawRes");
        if (i2 != 32) {
            str = "_day_";
        } else {
            str = "_night_";
        }
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static void i() {
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < arrayList.size(); i++) {
            ((baf) arrayList.get(i)).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x0345, code lost:
        if (r0 < 0) goto L214;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static bab j(bfl bflVar, String str, boolean z) {
        bab babVar;
        HashMap hashMap;
        ArrayList arrayList;
        qb qbVar;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        ArrayList arrayList2;
        try {
            try {
                abs absVar = bet.a;
                float a2 = bfx.a();
                px pxVar = new px();
                ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                HashMap hashMap4 = new HashMap();
                ArrayList arrayList4 = new ArrayList();
                qb qbVar2 = new qb();
                azj azjVar = new azj();
                bflVar.h();
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                int i2 = 0;
                int i3 = 0;
                while (bflVar.n()) {
                    switch (bflVar.q(bet.a)) {
                        case 0:
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            i2 = bflVar.b();
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case 1:
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            i3 = bflVar.b();
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case 2:
                            arrayList = arrayList4;
                            f6 = (float) bflVar.a();
                            qbVar2 = qbVar2;
                            f8 = f8;
                            hashMap4 = hashMap4;
                            f7 = f7;
                            continue;
                            arrayList4 = arrayList;
                        case 3:
                            arrayList = arrayList4;
                            f = f6;
                            f7 = ((float) bflVar.a()) - 0.01f;
                            qbVar2 = qbVar2;
                            f8 = f8;
                            hashMap4 = hashMap4;
                            break;
                        case 4:
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            f = f6;
                            f2 = f7;
                            f8 = (float) bflVar.a();
                            qbVar2 = qbVar2;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case Barcode.PRODUCT /* 5 */:
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            String[] split = bflVar.f().split("\\.");
                            int parseInt = Integer.parseInt(split[0]);
                            int parseInt2 = Integer.parseInt(split[1]);
                            int parseInt3 = Integer.parseInt(split[2]);
                            if (parseInt >= 4) {
                                if (parseInt <= 4) {
                                    if (parseInt2 >= 4) {
                                        if (parseInt2 <= 4) {
                                        }
                                    }
                                }
                                qbVar2 = qbVar;
                                f8 = f3;
                                hashMap4 = hashMap;
                                f7 = f2;
                                break;
                            }
                            azjVar.d("Lottie only supports bodymovin >= 4.4.0");
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case Barcode.SMS /* 6 */:
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            bflVar.g();
                            int i4 = 0;
                            while (bflVar.n()) {
                                bdo a3 = bes.a(bflVar, azjVar);
                                if (a3.t == 3) {
                                    i4++;
                                }
                                arrayList3.add(a3);
                                pxVar.f(a3.d, a3);
                                if (i4 > 4) {
                                    bfq.a("You have " + i4 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                                }
                            }
                            bflVar.i();
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case Barcode.TEXT /* 7 */:
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f3 = f8;
                            bflVar.g();
                            while (bflVar.n()) {
                                ArrayList arrayList5 = new ArrayList();
                                px pxVar2 = new px();
                                bflVar.h();
                                HashMap hashMap5 = hashMap4;
                                String str2 = null;
                                String str3 = null;
                                int i5 = 0;
                                int i6 = 0;
                                while (bflVar.n()) {
                                    float f9 = f7;
                                    int q = bflVar.q(bet.b);
                                    if (q != 0) {
                                        f4 = f6;
                                        if (q != 1) {
                                            if (q != 2) {
                                                if (q != 3) {
                                                    if (q != 4) {
                                                        if (q != 5) {
                                                            bflVar.l();
                                                            bflVar.m();
                                                        } else {
                                                            bflVar.f();
                                                        }
                                                        i = i6;
                                                    } else {
                                                        str3 = bflVar.f();
                                                    }
                                                } else {
                                                    i6 = bflVar.b();
                                                }
                                            } else {
                                                i5 = bflVar.b();
                                            }
                                            f7 = f9;
                                            f6 = f4;
                                        } else {
                                            bflVar.g();
                                            while (bflVar.n()) {
                                                bdo a4 = bes.a(bflVar, azjVar);
                                                pxVar2.f(a4.d, a4);
                                                arrayList5.add(a4);
                                                i6 = i6;
                                            }
                                            i = i6;
                                            bflVar.i();
                                        }
                                    } else {
                                        f4 = f6;
                                        i = i6;
                                        str2 = bflVar.f();
                                    }
                                    f7 = f9;
                                    f6 = f4;
                                    i6 = i;
                                }
                                float f10 = f6;
                                int i7 = i6;
                                float f11 = f7;
                                bflVar.j();
                                if (str3 != null) {
                                    erc ercVar = new erc(i5, i7, str2, str3);
                                    hashMap3.put(ercVar.d, ercVar);
                                } else {
                                    hashMap2.put(str2, arrayList5);
                                }
                                hashMap4 = hashMap5;
                                f7 = f11;
                                f6 = f10;
                            }
                            hashMap = hashMap4;
                            f = f6;
                            f2 = f7;
                            bflVar.i();
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case 8:
                            arrayList = arrayList4;
                            bflVar.h();
                            while (bflVar.n()) {
                                if (bflVar.q(bet.c) != 0) {
                                    bflVar.l();
                                    bflVar.m();
                                } else {
                                    bflVar.g();
                                    while (bflVar.n()) {
                                        abs absVar2 = bek.a;
                                        bflVar.h();
                                        String str4 = null;
                                        String str5 = null;
                                        String str6 = null;
                                        while (bflVar.n()) {
                                            qb qbVar3 = qbVar2;
                                            int q2 = bflVar.q(bek.a);
                                            if (q2 != 0) {
                                                f5 = f8;
                                                if (q2 != 1) {
                                                    if (q2 != 2) {
                                                        if (q2 != 3) {
                                                            bflVar.l();
                                                            bflVar.m();
                                                        } else {
                                                            bflVar.a();
                                                        }
                                                    } else {
                                                        str6 = bflVar.f();
                                                    }
                                                } else {
                                                    str5 = bflVar.f();
                                                }
                                            } else {
                                                f5 = f8;
                                                str4 = bflVar.f();
                                            }
                                            qbVar2 = qbVar3;
                                            f8 = f5;
                                        }
                                        qb qbVar4 = qbVar2;
                                        bflVar.j();
                                        bcc bccVar = new bcc(str4, str5, str6);
                                        hashMap4.put(bccVar.b, bccVar);
                                        qbVar2 = qbVar4;
                                        f8 = f8;
                                    }
                                    bflVar.i();
                                    qbVar2 = qbVar2;
                                    f8 = f8;
                                }
                            }
                            qbVar = qbVar2;
                            f3 = f8;
                            bflVar.j();
                            hashMap = hashMap4;
                            f = f6;
                            f2 = f7;
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case Barcode.WIFI /* 9 */:
                            bflVar.g();
                            while (bflVar.n()) {
                                abs absVar3 = bej.a;
                                ArrayList arrayList6 = new ArrayList();
                                bflVar.h();
                                String str7 = null;
                                String str8 = null;
                                double d = 0.0d;
                                char c2 = 0;
                                while (bflVar.n()) {
                                    int q3 = bflVar.q(bej.a);
                                    if (q3 != 0) {
                                        arrayList2 = arrayList4;
                                        if (q3 != 1) {
                                            if (q3 != 2) {
                                                if (q3 != 3) {
                                                    if (q3 != 4) {
                                                        if (q3 != 5) {
                                                            bflVar.l();
                                                            bflVar.m();
                                                        } else {
                                                            bflVar.h();
                                                            while (bflVar.n()) {
                                                                if (bflVar.q(bej.b) != 0) {
                                                                    bflVar.l();
                                                                    bflVar.m();
                                                                } else {
                                                                    bflVar.g();
                                                                    while (bflVar.n()) {
                                                                        arrayList6.add((bdg) bef.a(bflVar, azjVar));
                                                                    }
                                                                    bflVar.i();
                                                                }
                                                            }
                                                            bflVar.j();
                                                        }
                                                    } else {
                                                        str8 = bflVar.f();
                                                    }
                                                } else {
                                                    str7 = bflVar.f();
                                                }
                                            } else {
                                                d = bflVar.a();
                                            }
                                        } else {
                                            bflVar.a();
                                        }
                                    } else {
                                        arrayList2 = arrayList4;
                                        c2 = bflVar.f().charAt(0);
                                    }
                                    arrayList4 = arrayList2;
                                }
                                bflVar.j();
                                bcd bcdVar = new bcd(arrayList6, c2, d, str7, str8);
                                qbVar2.d(bcdVar.hashCode(), bcdVar);
                                arrayList4 = arrayList4;
                            }
                            arrayList = arrayList4;
                            bflVar.i();
                            hashMap = hashMap4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        case Barcode.GEO /* 10 */:
                            bflVar.g();
                            while (bflVar.n()) {
                                bflVar.h();
                                while (bflVar.n()) {
                                    int q4 = bflVar.q(bet.d);
                                    if (q4 != 0) {
                                        if (q4 != 1) {
                                            if (q4 != 2) {
                                                bflVar.l();
                                                bflVar.m();
                                            } else {
                                                bflVar.a();
                                            }
                                        } else {
                                            bflVar.a();
                                        }
                                    } else {
                                        bflVar.f();
                                    }
                                }
                                bflVar.j();
                                arrayList4.add(new wo());
                            }
                            bflVar.i();
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                        default:
                            hashMap = hashMap4;
                            arrayList = arrayList4;
                            qbVar = qbVar2;
                            f = f6;
                            f2 = f7;
                            f3 = f8;
                            bflVar.l();
                            bflVar.m();
                            qbVar2 = qbVar;
                            f8 = f3;
                            hashMap4 = hashMap;
                            f7 = f2;
                            break;
                    }
                    f6 = f;
                    arrayList4 = arrayList;
                }
                azjVar.g = new Rect(0, 0, (int) (i2 * a2), (int) (i3 * a2));
                azjVar.h = f6;
                azjVar.i = f7;
                azjVar.j = f8;
                azjVar.f = arrayList3;
                azjVar.e = pxVar;
                azjVar.a = hashMap2;
                azjVar.b = hashMap3;
                azjVar.d = qbVar2;
                azjVar.c = hashMap4;
                if (str != null) {
                    bcg.a.a(str, azjVar);
                }
                babVar = new bab(azjVar);
            } catch (Exception e) {
                babVar = new bab((Throwable) e);
            }
            if (z) {
                bfx.e(bflVar);
            }
            return babVar;
        } catch (Throwable th) {
            if (z) {
                bfx.e(bflVar);
            }
            throw th;
        }
    }

    private static bae k(final String str, Callable callable) {
        final azj azjVar;
        if (str == null) {
            azjVar = null;
        } else {
            azjVar = (azj) bcg.a.b.a(str);
        }
        if (azjVar != null) {
            return new bae(new Callable() { // from class: azn
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Map map = azp.a;
                    return new bab(azj.this);
                }
            });
        }
        if (str != null) {
            Map map = a;
            if (map.containsKey(str)) {
                return (bae) map.get(str);
            }
        }
        bae baeVar = new bae(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            baeVar.e(new azx() { // from class: azo
                @Override // defpackage.azx
                public final void a(Object obj) {
                    if (r3 != 0) {
                        azj azjVar2 = (azj) obj;
                        azp.a.remove(str);
                        atomicBoolean.set(true);
                        if (azp.a.size() == 0) {
                            azp.i();
                            return;
                        }
                        return;
                    }
                    Throwable th = (Throwable) obj;
                    azp.a.remove(str);
                    atomicBoolean.set(true);
                    if (azp.a.size() == 0) {
                        azp.i();
                    }
                }
            });
            baeVar.d(new azx() { // from class: azo
                @Override // defpackage.azx
                public final void a(Object obj) {
                    if (r3 != 0) {
                        azj azjVar2 = (azj) obj;
                        azp.a.remove(str);
                        atomicBoolean.set(true);
                        if (azp.a.size() == 0) {
                            azp.i();
                            return;
                        }
                        return;
                    }
                    Throwable th = (Throwable) obj;
                    azp.a.remove(str);
                    atomicBoolean.set(true);
                    if (azp.a.size() == 0) {
                        azp.i();
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = a;
                map2.put(str, baeVar);
                if (map2.size() == 1) {
                    i();
                }
            }
        }
        return baeVar;
    }

    private static Boolean l(oyl oylVar) {
        try {
            ozc ozcVar = new ozc(new oyw(oylVar));
            byte[] bArr = c;
            int length = bArr.length;
            for (int i = 0; i < 4; i++) {
                if (ozcVar.d() != bArr[i]) {
                    return false;
                }
            }
            ozcVar.close();
            return true;
        } catch (Exception unused) {
            int i2 = bfq.a;
            return false;
        } catch (NoSuchMethodError unused2) {
            return false;
        }
    }
}
