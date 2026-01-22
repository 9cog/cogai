package defpackage;

import android.content.Context;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: hgz  reason: default package */
/* loaded from: classes.dex */
public final class hgz {
    public static volatile njc a;

    public static final lih A(List list) {
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                lgq i = lgq.i(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    lnk lnkVar = (lnk) it.next();
                    linkedHashSet.add(lnkVar.b());
                    linkedHashSet2.add(lnkVar.a());
                }
                return lmm.u(i, lhz.G(linkedHashSet), lhz.G(linkedHashSet2));
            }
            lnk lnkVar2 = (lnk) w(list);
            return new lmz(lnkVar2.b(), lnkVar2.a(), lnkVar2.c());
        }
        return lnb.b;
    }

    public static final void B(Object obj, Object obj2, Object obj3, List list) {
        list.add(lih.t(obj, obj2, obj3));
    }

    public static final /* synthetic */ lgq C(Collection collection) {
        ogo.e(collection, "<this>");
        lgq j = lgq.j(collection);
        ogo.d(j, "copyOf(...)");
        return j;
    }

    public static final /* synthetic */ lhz D(Collection collection) {
        ogo.e(collection, "<this>");
        lhz G = lhz.G(collection);
        ogo.d(G, "copyOf(...)");
        return G;
    }

    public static int E(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static int F(Object obj) {
        int hashCode;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return E(hashCode);
    }

    public static int G(int i, int i2) {
        return i & (~i2);
    }

    public static int H(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static int I(int i) {
        int i2;
        if (i < 32) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        return i2 * (i + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r4 != (-1)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
        O(r10, r1, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        r11[r4] = H(r11[r4], r6, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int J(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int F = F(obj);
        int i2 = F & i;
        int K = K(obj3, i2);
        if (K == 0) {
            return -1;
        }
        int G = G(F, i);
        int i3 = -1;
        while (true) {
            int i4 = K - 1;
            int i5 = iArr[i4];
            int i6 = i5 & i;
            if (G(i5, i) != G || !a.m(obj, objArr[i4]) || (objArr2 != null && !a.m(obj2, objArr2[i4]))) {
                if (i6 == 0) {
                    return -1;
                }
                i3 = i4;
                K = i6;
            }
        }
    }

    public static int K(Object obj, int i) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        if (obj instanceof short[]) {
            return (char) ((short[]) obj)[i];
        }
        return ((int[]) obj)[i];
    }

    public static int L(int i) {
        int max = Math.max(i + 1, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
            highestOneBit = 1073741824;
        }
        return Math.max(4, highestOneBit);
    }

    public static Object M(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            if (i <= 256) {
                return new byte[i];
            }
            if (i <= 65536) {
                return new short[i];
            }
            return new int[i];
        }
        throw new IllegalArgumentException(a.ak(i, "must be power of 2 between 2^1 and 2^30: "));
    }

    public static void N(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    public static void O(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static boolean P(Collection collection, Object obj) {
        at(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static void Q(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            throw new NullPointerException(bfn.c(obj, "null value in entry: ", "=null"));
        }
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(String.valueOf(obj2))));
    }

    public static void R(boolean z) {
        an(z, "no calls to next() since the last call to remove()");
    }

    public static void S(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static void T(boolean z) {
        if (z) {
            return;
        }
        throw new laj();
    }

    public static void U(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        throw new laj(X(str, obj));
    }

    public static void V(Object obj, String str, Object... objArr) {
        if (obj != null) {
            return;
        }
        throw new laj(X(str, objArr));
    }

    public static lab W(lab labVar) {
        if (!(labVar instanceof lae) && !(labVar instanceof lac)) {
            if (labVar instanceof Serializable) {
                return new lac(labVar);
            }
            return new lae(labVar);
        }
        return labVar;
    }

    public static String X(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String str2;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e) {
                    String str3 = obj.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str3), (Throwable) e);
                    str2 = "<" + str3 + " threw " + e.getClass().getName() + ">";
                }
            }
            objArr[i2] = str2;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (indexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, indexOf);
            sb.append(objArr[i]);
            i3 = indexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void Y(int i, Set set) {
        set.add(Integer.valueOf(i));
    }

    public static final void Z(int i, int i2, Set set) {
        while (i <= i2) {
            set.add(Integer.valueOf(i));
            i++;
        }
    }

    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "GENERIC";
            case 2:
                return "CANCELLED";
            case 3:
                return "MICROPHONE_UNAVAILABLE";
            case 4:
                return "MICROPHONE_AUDIO_BUFFER_OVERFLOW";
            case Barcode.PRODUCT /* 5 */:
                return "NETWORK_REQUEST_BUILDING";
            case Barcode.SMS /* 6 */:
                return "GRPC_ERROR";
            case Barcode.TEXT /* 7 */:
                return "S3_ERROR";
            case 8:
                return "NO_SPEECH_DETECTED";
            case Barcode.WIFI /* 9 */:
                return "CREATE_RECORDING_FAILED";
            case Barcode.GEO /* 10 */:
                return "OFFLINE_RECOGNITION_UNAVAILABLE";
            case Barcode.CALENDAR_EVENT /* 11 */:
                return "SODA_ERROR";
            case Barcode.DRIVER_LICENSE /* 12 */:
                return "SODA_INITIALIZATION_ERROR";
            case Barcode.BOARDING_PASS /* 13 */:
                return "ONLINE_NO_PROGRESS";
            case 14:
                return "INVALID_INTENT";
            case 15:
                return "LANGUAGE_PACK_ERROR";
            default:
                return "null";
        }
    }

    public static kzh aA(Object obj) {
        return new kzh(obj.getClass().getSimpleName());
    }

    public static Object aB(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static bdy aC() {
        ljc ljcVar = new ljc();
        ljcVar.f(ljr.WEAK);
        return new bdy(ljcVar);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Set, java.lang.Object] */
    public static final void aD(par parVar, Set set) {
        for (Integer num : parVar.b) {
            num.intValue();
            set.add(num);
        }
    }

    private static String aE(int i, int i2, String str) {
        if (i < 0) {
            return X("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return X("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(a.ak(i2, "negative size: "));
    }

    public static void aa(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void ab(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static void ac(boolean z, String str, char c) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, Character.valueOf(c)));
    }

    public static void ad(boolean z, String str, int i) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, Integer.valueOf(i)));
    }

    public static void ae(boolean z, String str, long j) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, Long.valueOf(j)));
    }

    public static void af(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, obj));
    }

    public static void ag(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, objArr));
    }

    public static void ah(boolean z, String str, int i, int i2) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void ai(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void aj(boolean z, String str, Object obj, int i) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, obj, Integer.valueOf(i)));
    }

    public static void ak(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X(str, obj, obj2));
    }

    public static void al(int i, int i2, int i3) {
        String aE;
        if (i >= 0 && i2 >= i && i2 <= i3) {
            return;
        }
        if (i >= 0 && i <= i3) {
            if (i2 >= 0 && i2 <= i3) {
                aE = X("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            } else {
                aE = aE(i2, i3, "end index");
            }
        } else {
            aE = aE(i, i3, "start index");
        }
        throw new IndexOutOfBoundsException(aE);
    }

    public static void am(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalStateException();
    }

    public static void an(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException((String) obj);
    }

    public static void ao(boolean z, String str, int i) {
        if (z) {
            return;
        }
        throw new IllegalStateException(X(str, Integer.valueOf(i)));
    }

    public static void ap(boolean z, String str, long j) {
        if (z) {
            return;
        }
        throw new IllegalStateException(X(str, Long.valueOf(j)));
    }

    public static void aq(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException(X(str, obj));
    }

    public static void ar(boolean z, long j, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(X("duration cannot be negative: %s %s", Long.valueOf(j), obj));
    }

    public static void as(int i, int i2) {
        String X;
        if (i >= 0 && i < i2) {
            return;
        }
        if (i >= 0) {
            if (i2 < 0) {
                throw new IllegalArgumentException(a.ak(i2, "negative size: "));
            }
            X = X("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            X = X("%s (%s) must not be negative", "index", Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(X);
    }

    public static void at(Object obj) {
        obj.getClass();
    }

    public static void au(Object obj, String str, Object obj2) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(X(str, obj2));
    }

    public static void av(int i, int i2) {
        if (i >= 0 && i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException(aE(i, i2, "index"));
    }

    public static void aw(boolean z, Object obj, Object obj2) {
        if (z) {
            return;
        }
        throw new IllegalStateException(X("%s -> %s", obj, obj2));
    }

    public static String ax(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public static boolean ay(String str) {
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public static kzh az(Class cls) {
        return new kzh(cls.getSimpleName());
    }

    public static int b(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            return 0;
                        }
                    }
                }
            }
            return i2;
        }
        return 5;
    }

    public static hvw c(hvh hvhVar, int i) {
        mns createBuilder = hvw.a.createBuilder();
        String str = hvhVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        hvw hvwVar = (hvw) mnzVar;
        str.getClass();
        hvwVar.b |= 1;
        hvwVar.c = str;
        long j = hvhVar.e;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        hvw hvwVar2 = (hvw) createBuilder.b;
        hvwVar2.b |= 2;
        hvwVar2.d = j;
        String l = hjl.l(hvhVar);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        hvw hvwVar3 = (hvw) mnzVar2;
        l.getClass();
        hvwVar3.b |= 4;
        hvwVar3.e = l;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        hvw hvwVar4 = (hvw) createBuilder.b;
        hvwVar4.f = i - 1;
        hvwVar4.b |= 8;
        if ((hvhVar.b & 32) != 0) {
            ncm ncmVar = hvhVar.h;
            if (ncmVar == null) {
                ncmVar = ncm.a;
            }
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            hvw hvwVar5 = (hvw) createBuilder.b;
            ncmVar.getClass();
            hvwVar5.g = ncmVar;
            hvwVar5.b |= 16;
        }
        return (hvw) createBuilder.m();
    }

    public static boolean d(Context context) {
        return context.getSharedPreferences("gms_icing_mdd_migrations", 0).getBoolean("migrated_to_new_file_key", false);
    }

    public static boolean e(Context context, ian ianVar) {
        ianVar.name();
        int i = iey.a;
        return context.getSharedPreferences("gms_icing_mdd_migrations", 0).edit().putInt("mdd_file_key_version", ianVar.d).commit();
    }

    public static void f(Context context) {
        int i = iey.a;
        context.getSharedPreferences("gms_icing_mdd_migrations", 0).edit().putBoolean("migrated_to_new_file_key", true).commit();
    }

    public static ian g(Context context) {
        try {
            return ian.a(context.getSharedPreferences("gms_icing_mdd_migrations", 0).getInt("mdd_file_key_version", ian.NEW_FILE_KEY.d));
        } catch (IllegalArgumentException unused) {
            context.getSharedPreferences("gms_icing_mdd_migrations", 0).edit().clear().commit();
            return ian.USE_CHECKSUM_ONLY;
        }
    }

    public static /* synthetic */ String h(int i) {
        if (i != 1) {
            if (i != 2) {
                return "DOWNLOADED_GROUP";
            }
            return "IN_PROGRESS_FUTURE";
        }
        return "PENDING_GROUP";
    }

    public static iyt i(iys iysVar, iyx iyxVar) {
        return iysVar.b(iyxVar, iyr.a);
    }

    public static iyt j(iys iysVar, iyx iyxVar, oft oftVar) {
        hie c = iysVar.c(iyxVar);
        if (c instanceof iyz) {
            return ((iyz) c).c;
        }
        if (c instanceof iyy) {
            oftVar.a(((iyy) c).c);
            return null;
        }
        throw new obz();
    }

    public static final List k(jbb jbbVar) {
        jag jagVar;
        ogo.e(jbbVar, "<this>");
        if (jbbVar.b != 0) {
            List<jba> list = jbbVar.c;
            ArrayList arrayList = new ArrayList(obr.aC(list));
            for (jba jbaVar : list) {
                int ordinal = jbaVar.a.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        jagVar = jag.b;
                    } else {
                        throw new obz();
                    }
                } else {
                    jagVar = jag.a;
                }
                arrayList.add(new jab(jagVar, Duration.ofMillis(jbbVar.b), ode.a));
            }
            return arrayList;
        }
        return obr.N(jaa.c);
    }

    public static /* synthetic */ String l(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "CANCELED";
            case 3:
                return "INVALID_REQUEST";
            case 4:
                return "HTTP_ERROR";
            case Barcode.PRODUCT /* 5 */:
                return "REQUEST_ERROR";
            case Barcode.SMS /* 6 */:
                return "RESPONSE_OPEN_ERROR";
            case Barcode.TEXT /* 7 */:
                return "RESPONSE_CLOSE_ERROR";
            case 8:
                return "NETWORK_IO_ERROR";
            case Barcode.WIFI /* 9 */:
                return "DISK_IO_ERROR";
            case Barcode.GEO /* 10 */:
                return "FILE_SYSTEM_ERROR";
            case Barcode.CALENDAR_EVENT /* 11 */:
                return "UNKNOWN_IO_ERROR";
            default:
                return "null";
        }
    }

    public static long m(ino inoVar) {
        if (inoVar.k() == null) {
            return inoVar.d();
        }
        return inoVar.c();
    }

    public static final iri n(ScheduledExecutorService scheduledExecutorService, List list) {
        if (scheduledExecutorService != null) {
            if (!list.isEmpty()) {
                return new iri(scheduledExecutorService, list);
            }
            throw new IllegalStateException("At least one download protocol must be added.");
        }
        throw new IllegalStateException("Control executor must be set.");
    }

    public static final void o(List list, List list2) {
        list2.addAll(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final iqo p(String str) {
        char c;
        switch (str.hashCode()) {
            case -1140680715:
                if (str.equals("adler32")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -903629273:
                if (str.equals("sha256")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 107902:
                if (str.equals("md5")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 94921523:
                if (str.equals("crc32")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        return null;
                    }
                    return iqu.a;
                }
                return iqs.a;
            }
            return iqr.a;
        }
        return iqp.a;
    }

    public static long q(Collection collection) {
        Iterator it = collection.iterator();
        long j = 0;
        while (it.hasNext()) {
            ipk ipkVar = (ipk) it.next();
            iog c = ipkVar.c();
            int b = c.b();
            if (b == 1 || b == 2) {
                j += Math.max(ipkVar.b(), c.e());
            }
        }
        return j;
    }

    public static long r(Collection collection) {
        Iterator it = collection.iterator();
        long j = 0;
        while (it.hasNext()) {
            ipk ipkVar = (ipk) it.next();
            if (ipkVar.b.exists()) {
                j += ipkVar.b();
            }
        }
        return j;
    }

    public static void s(String str, long j, its itsVar, long j2, long j3, long j4, long j5) {
        String str2;
        lpe lpeVar = (lpe) ilj.a.a(Level.INFO).j("com/google/android/libraries/micore/superpacks/gc/GcUtil", "logGcPerformance", 217, "GcUtil.java");
        if (str == null) {
            str2 = "global";
        } else {
            str2 = str;
        }
        lpeVar.O("GC for '%s' (%s) with ttl of %d ms took %d ms (%d/%d/%d)", str2, itsVar, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
    }

    public static Object u(Iterable iterable, Object obj) {
        return hie.V(iterable.iterator(), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object v(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            if (!iterable.isEmpty()) {
                return iterable.get(iterable.size() - 1);
            }
            throw new NoSuchElementException();
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object w(Iterable iterable) {
        Iterator it = iterable.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static String x(Iterable iterable) {
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(obj);
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Collection y(Iterable iterable) {
        if (iterable instanceof Collection) {
            return iterable;
        }
        return hie.O(iterable.iterator());
    }

    public static boolean z(Collection collection, Iterable iterable) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        return hie.X(collection, iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    public final List t(hie hieVar, String str, jaz jazVar, oft oftVar, iyl iylVar) {
        ?? r4;
        if (!ogo.i(hieVar, izg.c) && !ogo.i(hieVar, izh.c) && !ogo.i(hieVar, izi.c) && !ogo.i(hieVar, izj.c) && !ogo.i(hieVar, izk.c) && !ogo.i(hieVar, izl.c) && !ogo.i(hieVar, izn.c) && !ogo.i(hieVar, izo.c) && !ogo.i(hieVar, izp.c) && !ogo.i(hieVar, izr.c) && !ogo.i(hieVar, izw.c) && !ogo.i(hieVar, izx.c) && !(hieVar instanceof izm) && !(hieVar instanceof izu)) {
            if (!(hieVar instanceof izf)) {
                if (hieVar instanceof izq) {
                    return t(((izq) hieVar).c, str, jazVar, oftVar, iylVar);
                }
                if (hieVar instanceof izt) {
                    return t(((izt) hieVar).c, str, jazVar, oftVar, iylVar);
                }
                if (hieVar instanceof izs) {
                    ico icoVar = iylVar.i;
                    String str2 = ((izs) hieVar).c;
                    izd izdVar = (izd) icoVar.a.get(str2);
                    if (izdVar != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : izdVar.b.entrySet()) {
                            String str3 = (String) entry.getKey();
                            hie hieVar2 = (hie) entry.getValue();
                            Iterator it = jazVar.d.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    r4 = it.next();
                                    if (ogo.i(obr.aj(((jaz) r4).a), str3)) {
                                        break;
                                    }
                                } else {
                                    r4 = 0;
                                    break;
                                }
                            }
                            jaz jazVar2 = r4;
                            if (jazVar2 != null) {
                                arrayList.addAll(t(hieVar2, a.ap(str3, str, "."), jazVar2, oftVar, iylVar));
                            } else {
                                arrayList.add(a.ap(str3, str, "."));
                            }
                        }
                        return obr.as(arrayList);
                    }
                    throw new IllegalArgumentException(a.am(str2, "Could not find a DataTypeDescriptor for name: \"", "\""));
                } else if (!(hieVar instanceof izv)) {
                    if (hieVar instanceof izy) {
                        throw new IllegalArgumentException("Tuples are not supported in policy yet.");
                    }
                    throw new obz();
                } else {
                    throw new IllegalArgumentException("References are not supported in policy yet.");
                }
            }
            izf izfVar = (izf) hieVar;
            throw null;
        } else if (((Boolean) oftVar.a(jazVar)).booleanValue()) {
            return obr.N(str);
        } else {
            return odc.a;
        }
    }
}
