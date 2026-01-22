package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.SQLException;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.google.android.as.R;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* compiled from: PG */
/* renamed from: wp  reason: default package */
/* loaded from: classes.dex */
public class wp {
    public wp() {
    }

    private static float A(float f) {
        if (f <= 0.0031308f) {
            return f * 12.92f;
        }
        return (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int a(View view) {
        return view.getImportantForAutofill();
    }

    public static void b(View view, int i) {
        view.setImportantForAutofill(8);
    }

    public static ace c(acg acgVar, ohn ohnVar, aco acoVar) {
        ogo.e(acgVar, "factory");
        try {
            try {
                return acgVar.c(ohnVar, acoVar);
            } catch (AbstractMethodError unused) {
                return acgVar.b(ogl.y(ohnVar), acoVar);
            }
        } catch (AbstractMethodError unused2) {
            return acgVar.a(ogl.y(ohnVar));
        }
    }

    public static void d(View view, ack ackVar) {
        ogo.e(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, ackVar);
    }

    public static void e(int i, String str) {
        throw new SQLException(a.ak(i, "Error code: ").concat(", message: ".concat(str)));
    }

    public static void f(View view, ajg ajgVar) {
        ogo.e(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, ajgVar);
    }

    public static String g(String str) {
        if (str.startsWith("lib") && str.endsWith(".so")) {
            return str;
        }
        return System.mapLibraryName(str);
    }

    protected static File h(Context context) {
        return context.getDir("lib", 0);
    }

    public static void i(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0114, code lost:
        r3 = new defpackage.abs(r11, r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(Context context, String str, Set set) {
        String[] strArr;
        abs absVar;
        abs absVar2;
        String[] strArr2;
        ZipFile zipFile;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        InputStream inputStream4;
        InputStream inputStream5;
        InputStream inputStream6;
        if (!set.contains(str)) {
            try {
                System.loadLibrary(str);
                set.add(str);
                i("%s (%s) was loaded normally!", str, null);
                return;
            } catch (UnsatisfiedLinkError e) {
                i("Loading the library normally failed: %s", Log.getStackTraceString(e));
                i("%s (%s) was not loaded normally, re-linking...", str, null);
                File k = k(context, str);
                if (!k.exists()) {
                    File h = h(context);
                    File k2 = k(context, str);
                    File[] listFiles = h.listFiles(new bji(g(str)));
                    int i = 0;
                    if (listFiles != null) {
                        for (File file : listFiles) {
                            if (!file.getAbsolutePath().equals(k2.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    int i2 = 1;
                    if (Build.SUPPORTED_ABIS.length > 0) {
                        strArr = Build.SUPPORTED_ABIS;
                    } else {
                        strArr = !wq.o(Build.CPU_ABI2) ? new String[]{Build.CPU_ABI, Build.CPU_ABI2} : new String[]{Build.CPU_ABI};
                    }
                    String g = g(str);
                    try {
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo.splitSourceDirs != null && applicationInfo.splitSourceDirs.length != 0) {
                            strArr2 = new String[applicationInfo.splitSourceDirs.length + 1];
                            strArr2[0] = applicationInfo.sourceDir;
                            System.arraycopy(applicationInfo.splitSourceDirs, 0, strArr2, 1, applicationInfo.splitSourceDirs.length);
                        } else {
                            strArr2 = new String[]{applicationInfo.sourceDir};
                        }
                        int length = strArr2.length;
                        ZipFile zipFile2 = null;
                        int i3 = 0;
                        loop1: while (true) {
                            int i4 = 5;
                            if (i3 < length) {
                                try {
                                    String str2 = strArr2[i3];
                                    int i5 = i;
                                    while (true) {
                                        if (i5 >= 5) {
                                            break;
                                        }
                                        try {
                                            zipFile2 = new ZipFile(new File(str2), i2);
                                            break;
                                        } catch (IOException unused) {
                                            i5++;
                                        }
                                    }
                                    if (zipFile2 != null) {
                                        int i6 = i;
                                        while (true) {
                                            int i7 = i6 + 1;
                                            if (i6 < i4) {
                                                int length2 = strArr.length;
                                                int i8 = i;
                                                while (i8 < length2) {
                                                    String str3 = "lib" + File.separatorChar + strArr[i8] + File.separatorChar + g;
                                                    i("Looking for %s in APK %s...", str3, str2);
                                                    ZipEntry entry = zipFile2.getEntry(str3);
                                                    if (entry != null) {
                                                        break loop1;
                                                    }
                                                    i8++;
                                                    i = 0;
                                                    i4 = 5;
                                                }
                                                i6 = i7;
                                            } else {
                                                try {
                                                    zipFile2.close();
                                                    break;
                                                } catch (IOException unused2) {
                                                }
                                            }
                                        }
                                    }
                                    i3++;
                                    i2 = 1;
                                    i = 0;
                                } catch (Throwable th) {
                                    th = th;
                                    absVar = null;
                                    absVar2 = absVar;
                                    if (absVar2 != null) {
                                        try {
                                            ((ZipFile) absVar2.a).close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    throw th;
                                }
                            } else {
                                absVar2 = null;
                                break;
                            }
                        }
                        try {
                            if (absVar2 != null) {
                                int i9 = 0;
                                while (true) {
                                    try {
                                        if (i9 < 5) {
                                            i("Found %s! Extracting...", g);
                                            i9++;
                                            try {
                                                if (k.exists() || k.createNewFile()) {
                                                    try {
                                                        inputStream4 = ((ZipFile) absVar2.a).getInputStream((ZipEntry) absVar2.b);
                                                    } catch (FileNotFoundException unused4) {
                                                        inputStream3 = null;
                                                    } catch (IOException unused5) {
                                                        inputStream2 = null;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream = null;
                                                    }
                                                    try {
                                                        fileOutputStream2 = new FileOutputStream(k);
                                                        try {
                                                            try {
                                                                byte[] bArr = new byte[4096];
                                                                long j = 0;
                                                                while (true) {
                                                                    int read = inputStream4.read(bArr);
                                                                    if (read == -1) {
                                                                        try {
                                                                            break;
                                                                        } catch (FileNotFoundException unused6) {
                                                                            inputStream6 = inputStream4;
                                                                            inputStream3 = inputStream6;
                                                                            m(inputStream3);
                                                                            m(fileOutputStream2);
                                                                        } catch (IOException unused7) {
                                                                            inputStream5 = inputStream4;
                                                                            inputStream2 = inputStream5;
                                                                            m(inputStream2);
                                                                            m(fileOutputStream2);
                                                                        }
                                                                    } else {
                                                                        try {
                                                                            fileOutputStream2.write(bArr, 0, read);
                                                                            j += read;
                                                                            inputStream4 = inputStream4;
                                                                        } catch (FileNotFoundException unused8) {
                                                                            inputStream6 = inputStream4;
                                                                            inputStream3 = inputStream6;
                                                                            m(inputStream3);
                                                                            m(fileOutputStream2);
                                                                        } catch (IOException unused9) {
                                                                            inputStream5 = inputStream4;
                                                                            inputStream2 = inputStream5;
                                                                            m(inputStream2);
                                                                            m(fileOutputStream2);
                                                                        }
                                                                    }
                                                                }
                                                                fileOutputStream2.flush();
                                                                fileOutputStream2.getFD().sync();
                                                                if (j != k.length()) {
                                                                    m(inputStream4);
                                                                    m(fileOutputStream2);
                                                                } else {
                                                                    m(inputStream4);
                                                                    m(fileOutputStream2);
                                                                    k.setReadable(true, false);
                                                                    k.setExecutable(true, false);
                                                                    k.setWritable(true);
                                                                    zipFile = (ZipFile) absVar2.a;
                                                                    break;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                inputStream = inputStream4;
                                                                fileOutputStream = fileOutputStream2;
                                                                m(inputStream);
                                                                m(fileOutputStream);
                                                                throw th;
                                                            }
                                                        } catch (FileNotFoundException unused10) {
                                                            inputStream6 = inputStream4;
                                                        } catch (IOException unused11) {
                                                            inputStream5 = inputStream4;
                                                        }
                                                    } catch (FileNotFoundException unused12) {
                                                        inputStream3 = inputStream4;
                                                        fileOutputStream2 = null;
                                                        m(inputStream3);
                                                        m(fileOutputStream2);
                                                    } catch (IOException unused13) {
                                                        inputStream2 = inputStream4;
                                                        fileOutputStream2 = null;
                                                        m(inputStream2);
                                                        m(fileOutputStream2);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        inputStream = inputStream4;
                                                        fileOutputStream = null;
                                                        m(inputStream);
                                                        m(fileOutputStream);
                                                        throw th;
                                                    }
                                                }
                                            } catch (IOException unused14) {
                                            }
                                        } else {
                                            zipFile = (ZipFile) absVar2.a;
                                            break;
                                        }
                                    } catch (IOException unused15) {
                                    }
                                }
                                zipFile.close();
                            } else {
                                throw new bjh(g);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            if (absVar2 != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        absVar = null;
                    }
                }
                System.load(k.getAbsolutePath());
                set.add(str);
                i("%s (%s) was re-linked!", str, null);
                return;
            }
        }
        i("%s already loaded previously!", str);
    }

    protected static File k(Context context, String str) {
        String g = g(str);
        if (wq.o(null)) {
            return new File(h(context), g);
        }
        return new File(h(context), String.valueOf(g).concat(".null"));
    }

    public static void l(Context context, String str) {
        HashSet hashSet = new HashSet();
        if (context != null) {
            if (!wq.o(str)) {
                i("Beginning load of %s...", str);
                j(context, str, hashSet);
                return;
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }

    public static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int n(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        int i3 = i2 >> 8;
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((((i2 >> 24) & 255) / 255.0f) - f2) * f;
        float z = z(((i >> 16) & 255) / 255.0f);
        float z2 = z(((i >> 8) & 255) / 255.0f);
        float z3 = z((i & 255) / 255.0f);
        float z4 = z + ((z(((i2 >> 16) & 255) / 255.0f) - z) * f);
        float z5 = z3 + (f * (z((i2 & 255) / 255.0f) - z3));
        return (Math.round(A(z4) * 255.0f) << 16) | (Math.round((f2 + f3) * 255.0f) << 24) | (Math.round(A(z2 + ((z((i3 & 255) / 255.0f) - z2) * f)) * 255.0f) << 8) | Math.round(A(z5) * 255.0f);
    }

    public static bci o(bfl bflVar, azj azjVar) {
        return new bci(v(bflVar, azjVar, bee.a));
    }

    public static bcj p(bfl bflVar, azj azjVar) {
        return q(bflVar, azjVar, true);
    }

    public static bcj q(bfl bflVar, azj azjVar, boolean z) {
        float f;
        if (z) {
            f = bfx.a();
        } else {
            f = 1.0f;
        }
        return new bcj(w(bflVar, f, azjVar, bei.a));
    }

    public static bck r(bfl bflVar, azj azjVar, int i) {
        return new bck(v(bflVar, azjVar, new bel(i)));
    }

    public static bcl s(bfl bflVar, azj azjVar) {
        return new bcl(v(bflVar, azjVar, beo.a));
    }

    public static bcn t(bfl bflVar, azj azjVar) {
        return new bcn(ber.a(bflVar, azjVar, bfx.a(), bew.a, true));
    }

    public static bcp u(bfl bflVar, azj azjVar) {
        return new bcp(w(bflVar, bfx.a(), azjVar, bfc.a));
    }

    public static List v(bfl bflVar, azj azjVar, bfi bfiVar) {
        return ber.a(bflVar, azjVar, 1.0f, bfiVar, false);
    }

    public static List w(bfl bflVar, float f, azj azjVar, bfi bfiVar) {
        return ber.a(bflVar, azjVar, f, bfiVar, false);
    }

    public static void x(bdx bdxVar, String str) {
        aih l = bdxVar.l(str);
        try {
            l.m();
        } finally {
            l.j();
        }
    }

    public static csx y(ajg ajgVar) {
        return new csx(new ajj(ajgVar, new ajf(ajgVar)));
    }

    private static float z(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public wp(byte[] bArr) {
    }
}
