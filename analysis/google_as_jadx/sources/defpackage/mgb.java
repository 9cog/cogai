package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.SpannedString;
import android.util.Base64;
import androidx.core.app.RemoteActionCompat;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: mgb  reason: default package */
/* loaded from: classes.dex */
public class mgb {
    public static volatile njc b;
    public static volatile mgb c;
    public static mgb d;

    public mgb() {
    }

    public static void A(Throwable th) {
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    public static maq B(ExecutorService executorService) {
        maq matVar;
        if (executorService instanceof maq) {
            return (maq) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            matVar = new maw((ScheduledExecutorService) executorService);
        } else {
            matVar = new mat(executorService);
        }
        return matVar;
    }

    public static mar C(ScheduledExecutorService scheduledExecutorService) {
        if (scheduledExecutorService instanceof mar) {
            return (mar) scheduledExecutorService;
        }
        return new maw(scheduledExecutorService);
    }

    public static Executor D(Executor executor, lyo lyoVar) {
        hgz.at(executor);
        if (executor == lzj.a) {
            return executor;
        }
        return new mas(executor, lyoVar);
    }

    public static man E(Iterable iterable) {
        return new lze(lgq.i(iterable), true);
    }

    @SafeVarargs
    public static man F(man... manVarArr) {
        return new lze(lgq.l(manVarArr), true);
    }

    public static man G() {
        mag magVar = mag.a;
        if (magVar != null) {
            return magVar;
        }
        return new mag();
    }

    public static man H(Throwable th) {
        hgz.at(th);
        return new mah(th);
    }

    public static man I(Object obj) {
        if (obj == null) {
            return mai.a;
        }
        return new mai(obj);
    }

    public static man J(man manVar) {
        if (manVar.isDone()) {
            return manVar;
        }
        mae maeVar = new mae(manVar);
        manVar.c(maeVar, lzj.a);
        return maeVar;
    }

    public static man K(lzb lzbVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        mbj mbjVar = new mbj(lzbVar);
        final map schedule = ((eeg) scheduledExecutorService).schedule(mbjVar, j, timeUnit);
        mbjVar.c(new Runnable() { // from class: mab
            @Override // java.lang.Runnable
            public final void run() {
                schedule.cancel(false);
            }
        }, lzj.a);
        return mbjVar;
    }

    public static man L(Runnable runnable, Executor executor) {
        mbj e = mbj.e(runnable, null);
        executor.execute(e);
        return e;
    }

    public static man M(Callable callable, Executor executor) {
        mbj mbjVar = new mbj(callable);
        executor.execute(mbjVar);
        return mbjVar;
    }

    public static man N(lzb lzbVar, Executor executor) {
        mbj mbjVar = new mbj(lzbVar);
        executor.execute(mbjVar);
        return mbjVar;
    }

    public static man O(man manVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (manVar.isDone()) {
            return manVar;
        }
        mbg mbgVar = new mbg(manVar);
        mbe mbeVar = new mbe(mbgVar);
        mbgVar.b = scheduledExecutorService.schedule(mbeVar, j, timeUnit);
        manVar.c(mbeVar, lzj.a);
        return mbgVar;
    }

    public static Object P(Future future) {
        hgz.aq(future.isDone(), "Future was expected to be done: %s", future);
        return a.i(future);
    }

    public static void Q(man manVar, maa maaVar, Executor executor) {
        manVar.c(new mac(manVar, maaVar), executor);
    }

    public static void R(man manVar, Future future) {
        if (manVar instanceof lyo) {
            ((lyo) manVar).m(future);
        } else if (manVar != null && manVar.isCancelled() && future != null) {
            future.cancel(false);
        }
    }

    public static ngw S(Iterable iterable) {
        return new ngw(false, lgq.i(iterable));
    }

    @SafeVarargs
    public static ngw T(man... manVarArr) {
        return new ngw(false, lgq.l(manVarArr));
    }

    public static ngw U(Iterable iterable) {
        return new ngw(true, lgq.i(iterable));
    }

    @SafeVarargs
    public static ngw V(man... manVarArr) {
        return new ngw(true, lgq.l(manVarArr));
    }

    public static int W(byte b2) {
        return b2 & 255;
    }

    public static int X(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int Y(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static Integer Z(String str) {
        Long valueOf;
        hgz.at(str);
        if (!str.isEmpty()) {
            int i = 0;
            char charAt = str.charAt(0);
            if (charAt == '-') {
                i = 1;
            }
            if (i != str.length()) {
                int i2 = i + 1;
                int a = lxq.a(str.charAt(i));
                if (a >= 0 && a < 10) {
                    long j = -a;
                    while (true) {
                        if (i2 < str.length()) {
                            int i3 = i2 + 1;
                            int a2 = lxq.a(str.charAt(i2));
                            if (a2 < 0 || a2 >= 10 || j < -922337203685477580L) {
                                break;
                            }
                            long j2 = j * 10;
                            long j3 = a2;
                            if (j2 < Long.MIN_VALUE + j3) {
                                break;
                            }
                            j = j2 - j3;
                            i2 = i3;
                        } else if (charAt == '-') {
                            valueOf = Long.valueOf(j);
                        } else if (j != Long.MIN_VALUE) {
                            valueOf = Long.valueOf(-j);
                        }
                    }
                }
            }
        }
        valueOf = null;
        if (valueOf == null || valueOf.longValue() != valueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(valueOf.intValue());
    }

    public static List aa(int... iArr) {
        int length = iArr.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        return new lxp(iArr, 0, length);
    }

    public static int[] ab(Collection collection) {
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            hgz.at(obj);
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static int ac(int i, int i2) {
        hgz.ah(true, "min (%s) must be less than or equal to max (%s)", i2, 1073741823);
        return Math.min(Math.max(i, i2), 1073741823);
    }

    public static int ad(float[] fArr, float f, int i, int i2) {
        while (i < i2) {
            if (fArr[i] == f) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static void ae(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j + ", " + j2 + ")");
    }

    public static void af(boolean z) {
        if (z) {
            return;
        }
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    }

    public static long ag(long j, long j2) {
        boolean z;
        boolean z2 = true;
        if ((j ^ j2) < 0) {
            z = true;
        } else {
            z = false;
        }
        long j3 = j + j2;
        if ((j ^ j3) < 0) {
            z2 = false;
        }
        ae(z | z2, "checkedAdd", j, j2);
        return j3;
    }

    public static long ah(long j, long j2) {
        boolean z;
        boolean z2;
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2);
        long j3 = j * j2;
        if (numberOfLeadingZeros > 65) {
            return j3;
        }
        if (numberOfLeadingZeros >= 64) {
            z = true;
        } else {
            z = false;
        }
        ae(z, "checkedMultiply", j, j2);
        ae(true, "checkedMultiply", j, j2);
        if (j != 0 && j3 / j != j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        ae(z2, "checkedMultiply", j, j2);
        return j3;
    }

    public static long ai(long j, long j2) {
        boolean z;
        boolean z2 = true;
        if ((j ^ j2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        long j3 = j - j2;
        if ((j ^ j3) < 0) {
            z2 = false;
        }
        ae(z | z2, "checkedSubtract", j, j2);
        return j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
        if (((r0 & 1) & r3) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
        if (r1 > 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
        if (r5 > 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
        if (r5 < 0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int aj(int i, int i2, RoundingMode roundingMode) {
        hgz.at(roundingMode);
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 != 0) {
                int i5 = 1;
                int i6 = ((i ^ i2) >> 31) | 1;
                switch (lxm.a[roundingMode.ordinal()]) {
                    case 1:
                        af(false);
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        return i3 + i6;
                    case Barcode.PRODUCT /* 5 */:
                        break;
                    case Barcode.SMS /* 6 */:
                    case Barcode.TEXT /* 7 */:
                    case 8:
                        int abs = Math.abs(i4);
                        int abs2 = abs - (Math.abs(i2) - abs);
                        if (abs2 == 0) {
                            if (roundingMode != RoundingMode.HALF_UP) {
                                if (roundingMode != RoundingMode.HALF_EVEN) {
                                    i5 = 0;
                                }
                                break;
                            }
                            return i3 + i6;
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            }
            return i3;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static boolean ak(double d2) {
        if (Math.getExponent(d2) <= 1023) {
            return true;
        }
        return false;
    }

    public static int al(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static int am(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 5;
            case 4:
                return 6;
            case Barcode.PRODUCT /* 5 */:
                return 7;
            case Barcode.SMS /* 6 */:
                return 8;
            case Barcode.TEXT /* 7 */:
                return 9;
            case 8:
                return 10;
            case Barcode.WIFI /* 9 */:
                return 11;
            default:
                return 0;
        }
    }

    public static /* synthetic */ String b(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "null";
                }
                return "OUTCOME_NOT_SET";
            }
            return "ERROR";
        }
        return "SUCCESS";
    }

    public static String c() {
        return Integer.toString(a.z(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int d(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1738460993:
                if (str.equals("WEBREF")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1135387202:
                if (str.equals("AIAIWEBREFTC")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -376670978:
                if (str.equals("ANDROIDTC")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 2537372:
                if (str.equals("SAFT")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 234002671:
                if (str.equals("AIAIAUGMENTEDTC")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 637834679:
                if (str.equals("GENERIC")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 756813939:
                if (str.equals("TEXT_CLASSIFIER")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 958474149:
                if (str.equals("IMAGE_CLASSIFIER")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 1028328022:
                if (str.equals("UNKNOWN_ANNOTATION_SOURCE")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1930321087:
                if (str.equals("AIAITC")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case Barcode.PRODUCT /* 5 */:
                return 6;
            case Barcode.SMS /* 6 */:
                return 7;
            case Barcode.TEXT /* 7 */:
                return 8;
            case '\b':
                return 9;
            case Barcode.WIFI /* 9 */:
                return 10;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static String e(int i) {
        return Integer.toString(a.z(i));
    }

    public static int f(int i, int i2) {
        return (i * i2) / 8;
    }

    public static long g(mdj mdjVar) {
        mmf mmfVar;
        mmf mmfVar2;
        int i = mdjVar.b;
        int i2 = i(i);
        if (i2 != 0) {
            if (i2 - 1 == 0) {
                if (i == 1) {
                    mmfVar = (mmf) mdjVar.c;
                } else {
                    mmfVar = mmf.a;
                }
                mme mmeVar = mmfVar.b;
                if (mmeVar == null) {
                    mmeVar = mme.a;
                }
                int i3 = 1 << mmeVar.b;
                if (mdjVar.b == 1) {
                    mmfVar2 = (mmf) mdjVar.c;
                } else {
                    mmfVar2 = mmf.a;
                }
                mme mmeVar2 = mmfVar2.b;
                if (mmeVar2 == null) {
                    mmeVar2 = mme.a;
                }
                return f(i3, mmeVar2.c);
            }
            throw new IllegalArgumentException("Unrecognized PIR configuration scheme.");
        }
        throw null;
    }

    public static long h(mdj mdjVar) {
        mmd mmdVar = mdjVar.d;
        if (mmdVar == null) {
            mmdVar = mmd.a;
        }
        return mmdVar.c;
    }

    public static int i(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            return 0;
        }
        return 2;
    }

    public static String j(String str) {
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (scheme == null) {
                return "Uri parser reported a null scheme.";
            }
            String host = parse.getHost();
            if (host == null) {
                return "Uri parser reported a null host.";
            }
            int port = parse.getPort();
            String path = parse.getPath();
            if (path == null) {
                return "Uri parser reported a null path.";
            }
            if (!path.startsWith("/")) {
                return "PIR Uri path did not start with /";
            }
            String[] split = path.substring(1).split("/", 4);
            if (split.length < 3) {
                return "PIR Uri lacked valid database name/version/entry";
            }
            String str2 = split[0];
            String str3 = split[1];
            try {
                int parseInt = Integer.parseInt(split[2]);
                hgz.at(str2);
                hgz.at(str3);
                return meu.a(str, scheme, host, port, str2, str3, parseInt).b();
            } catch (NumberFormatException unused) {
                return "PIR Uri had non-integer entry index";
            }
        } catch (Exception unused2) {
            return "Exception while attempting to parse URL";
        }
    }

    public static boolean k(String str) {
        if (j(str) == null) {
            return true;
        }
        return false;
    }

    @Deprecated
    public static lgq l(mib mibVar) {
        try {
            int i = lgq.d;
            lgl lglVar = new lgl();
            for (String str : mibVar.c) {
                byte[] decode = Base64.decode(str, 0);
                mnl mnlVar = mnl.a;
                mpt mptVar = mpt.a;
                lglVar.h((gog) mnz.parseFrom(gog.a, decode, mnl.a));
            }
            return lglVar.f();
        } catch (mor e) {
            throw new IllegalStateException("Invalid model data.", e);
        }
    }

    public static String m(ParcelFileDescriptor parcelFileDescriptor) {
        return ((Uri) hfc.E(parcelFileDescriptor).first).toString();
    }

    public static mky n(int i, int i2, Map map, String str, mka mkaVar, Bundle bundle) {
        Bundle deepCopy;
        mja mjaVar = new mja(map);
        if (bundle == null) {
            deepCopy = Bundle.EMPTY;
        } else {
            deepCopy = bundle.deepCopy();
        }
        return new mky(i, i2, mjaVar, str, mkaVar, deepCopy);
    }

    public static void o(String str, float f, Map map) {
        map.put(str, Float.valueOf(f));
    }

    public static mkw p(CharSequence charSequence, ArrayList arrayList, Bundle bundle) {
        Bundle deepCopy;
        if (bundle == null) {
            deepCopy = Bundle.EMPTY;
        } else {
            deepCopy = bundle.deepCopy();
        }
        return new mkw(charSequence, arrayList, deepCopy);
    }

    public static void q(int i, int i2, Map map, ArrayList arrayList) {
        hgz.at(map);
        arrayList.add(new mkv(i, i2, map));
    }

    public static void r(List list, Bundle bundle) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            miy miyVar = (miy) it.next();
            Bundle bundle2 = new Bundle();
            bundle2.putString("type", miyVar.a);
            bundle2.putFloat("conf", miyVar.b);
            bundle2.putInt("start", miyVar.d);
            bundle2.putInt("end", miyVar.e);
            bundle2.putBundle("extras", miyVar.c);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList("gms.textclassifier.entities", arrayList);
    }

    public static miw s(String str, Uri uri, lgl lglVar, String str2) {
        return new miw(str, uri, lglVar.f(), str2);
    }

    public static LocaleList t(uu uuVar) {
        if (uuVar == null) {
            return null;
        }
        return uuVar.b.a;
    }

    public static ZonedDateTime u(Long l) {
        if (l == null) {
            return null;
        }
        return Instant.ofEpochMilli(l.longValue()).atZone(ZoneOffset.UTC);
    }

    public static mik v(tv tvVar, Long l, CharSequence charSequence, Bundle bundle) {
        SpannedString spannedString;
        if (charSequence == null) {
            spannedString = null;
        } else {
            spannedString = new SpannedString(charSequence);
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new mik(tvVar, l, spannedString, bundle);
    }

    public static mii w(String str, RemoteActionCompat remoteActionCompat, CharSequence charSequence, float f, Bundle bundle, lgq lgqVar) {
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        Bundle bundle2 = bundle;
        if (lgqVar == null) {
            int i = lgq.d;
            lgq lgqVar2 = lmc.a;
        }
        return new mii(str, remoteActionCompat, charSequence, f, bundle2);
    }

    public static String x(String str) {
        return "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str);
    }

    public static BigDecimal y(String str) {
        z(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(String.valueOf(str)));
    }

    public static void z(String str) {
        if (str.length() <= 10000) {
            return;
        }
        String substring = str.substring(0, 30);
        throw new NumberFormatException("Number string too large: " + substring + "...");
    }

    public mgb(byte[] bArr, byte[] bArr2) {
    }
}
