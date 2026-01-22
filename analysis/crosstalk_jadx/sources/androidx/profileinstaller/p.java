package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private static final androidx.concurrent.futures.d<c> f4725a = androidx.concurrent.futures.d.s();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f4726b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static c f4727c = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        final int f4728a;

        /* renamed from: b  reason: collision with root package name */
        final int f4729b;

        /* renamed from: c  reason: collision with root package name */
        final long f4730c;

        /* renamed from: d  reason: collision with root package name */
        final long f4731d;

        b(int i10, int i11, long j10, long j11) {
            this.f4728a = i10;
            this.f4729b = i11;
            this.f4730c = j10;
            this.f4731d = j11;
        }

        static b a(File file) {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        void b(File file) {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f4728a);
                dataOutputStream.writeInt(this.f4729b);
                dataOutputStream.writeLong(this.f4730c);
                dataOutputStream.writeLong(this.f4731d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f4729b == bVar.f4729b && this.f4730c == bVar.f4730c && this.f4728a == bVar.f4728a && this.f4731d == bVar.f4731d;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f4729b), Long.valueOf(this.f4730c), Integer.valueOf(this.f4728a), Long.valueOf(this.f4731d));
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final int f4732a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4733b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f4734c;

        c(int i10, boolean z9, boolean z10) {
            this.f4732a = i10;
            this.f4734c = z10;
            this.f4733b = z9;
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return (Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context) : packageManager.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
    }

    private static c b(int i10, boolean z9, boolean z10) {
        c cVar = new c(i10, z9, z10);
        f4727c = cVar;
        f4725a.p(cVar);
        return f4727c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(20:14|(1:77)(1:18)|19|(1:76)(1:23)|24|25|26|(2:62|63)|28|(8:35|(1:39)|(1:46)|47|(2:54|55)|51|52|53)|(1:61)|(1:39)|(3:41|44|46)|47|(1:49)|54|55|51|52|53) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cc, code lost:
        r3 = 196608;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c c(Context context, boolean z9) {
        b bVar;
        int i10;
        c cVar;
        if (z9 || (cVar = f4727c) == null) {
            synchronized (f4726b) {
                if (!z9) {
                    c cVar2 = f4727c;
                    if (cVar2 != null) {
                        return cVar2;
                    }
                }
                int i11 = Build.VERSION.SDK_INT;
                int i12 = 0;
                if (i11 >= 28 && i11 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    boolean z10 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z11 = file2.exists() && length2 > 0;
                    try {
                        long a10 = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        b bVar2 = null;
                        if (file3.exists()) {
                            try {
                                bVar2 = b.a(file3);
                            } catch (IOException unused) {
                                return b(131072, z10, z11);
                            }
                        }
                        if (bVar2 != null && bVar2.f4730c == a10 && (i10 = bVar2.f4729b) != 2) {
                            i12 = i10;
                            if (z9 && z11 && i12 != 1) {
                                i12 = 2;
                            }
                            if (bVar2 != null && bVar2.f4729b == 2 && i12 == 1 && length < bVar2.f4731d) {
                                i12 = 3;
                            }
                            bVar = new b(1, i12, a10, length2);
                            if (bVar2 != null || !bVar2.equals(bVar)) {
                                bVar.b(file3);
                            }
                            return b(i12, z10, z11);
                        }
                        if (z11) {
                            i12 = 2;
                        }
                        if (z9) {
                            i12 = 2;
                        }
                        if (bVar2 != null) {
                            i12 = 3;
                        }
                        bVar = new b(1, i12, a10, length2);
                        if (bVar2 != null) {
                        }
                        bVar.b(file3);
                        return b(i12, z10, z11);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        return b(65536, z10, z11);
                    }
                }
                return b(262144, false, false);
            }
        }
        return cVar;
    }
}
