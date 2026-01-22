package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.StrictMode;
import android.os.SystemClock;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import sun.misc.Unsafe;
/* compiled from: PG */
/* renamed from: hnd */
/* loaded from: classes.dex */
public class hnd {
    private static Context a;
    private static Boolean b;

    public hnd() {
    }

    public static String A(Parcel parcel, int i) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + u);
        return readString;
    }

    public static ArrayList B(Parcel parcel, int i, Parcelable.Creator creator) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + u);
        return createTypedArrayList;
    }

    public static void C(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        throw new hmx(a.ak(i, "Overread allowed size end="), parcel);
    }

    public static void D(Parcel parcel, int i, int i2) {
        int u = u(parcel, i);
        if (u == i2) {
            return;
        }
        String hexString = Integer.toHexString(u);
        throw new hmx("Expected size " + i2 + " got " + u + " (0x" + hexString + ")", parcel);
    }

    public static void E(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + u(parcel, i));
    }

    public static boolean F(Parcel parcel, int i) {
        D(parcel, i, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static byte[] G(Parcel parcel, int i) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + u);
        return createByteArray;
    }

    public static int[] H(Parcel parcel, int i) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + u);
        return createIntArray;
    }

    public static Object[] I(Parcel parcel, int i, Parcelable.Creator creator) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + u);
        return createTypedArray;
    }

    public static byte[][] J(Parcel parcel, int i) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            bArr[i2] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + u);
        return bArr;
    }

    public static Instant K() {
        return Instant.now().truncatedTo(ChronoUnit.MILLIS);
    }

    public static Duration L() {
        return Duration.ofMillis(SystemClock.uptimeMillis());
    }

    public static synchronized boolean M(Context context) {
        Boolean bool;
        synchronized (hnd.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = a;
            if (context2 != null && (bool = b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            b = null;
            Boolean valueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            b = valueOf;
            a = applicationContext;
            return valueOf.booleanValue();
        }
    }

    public static void N(Context context) {
        try {
            pi piVar = new pi();
            piVar.b.g(Color.parseColor("#eeeeee"));
            piVar.a().g(context, Uri.parse("https://www.google.com/policies/privacy/"));
        } catch (ActivityNotFoundException unused) {
            throw new jip();
        }
    }

    public static void O(final Level level, Executor executor, final Throwable th, final String str, final Object... objArr) {
        executor.execute(kwy.d(new Runnable() { // from class: jhc
            @Override // java.lang.Runnable
            public final void run() {
                ((lnz) ((lnz) jhd.a.a(level).i(th)).j("com/google/android/libraries/phenotype/client/Phlogger", "logInternal", 49, "Phlogger.java")).R(str, objArr);
            }
        }));
    }

    public static /* synthetic */ int P(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    public static /* synthetic */ Unsafe Q() {
        Field[] declaredFields;
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    public static /* synthetic */ Object R(Object obj) {
        jbk jbkVar = (jbk) obj;
        ogo.e(jbkVar, "$this$invoke");
        obr.aB(jbkVar.a, new jbd[]{jbd.a});
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Map, java.lang.Object] */
    public static jgc S(String str, oft oftVar) {
        nzn nznVar = new nzn(str);
        oftVar.a(nznVar);
        ?? r12 = nznVar.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(obr.B(r12.size()));
        for (Map.Entry entry : r12.entrySet()) {
            Object key = entry.getKey();
            jga jgaVar = (jga) entry.getKey();
            jbg jbgVar = new jbg((jbg) nznVar.b);
            ((oft) entry.getValue()).a(new hnd());
            Object obj = jbgVar.a;
            Object obj2 = jbgVar.d;
            String str2 = (String) obj2;
            String str3 = (String) obj;
            linkedHashMap.put(key, new jay(str3, str2, jbgVar.b, jbgVar.e, odc.a, (jbl) jbgVar.c));
        }
        return new jgc((String) nznVar.a, linkedHashMap);
    }

    public static /* synthetic */ void T(izc izcVar) {
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("packageName", new izt(izx.c));
        izcVar.l("activityName", new izt(izx.c));
        izcVar.l("resourceId", new izt(izx.c));
    }

    private static void U(Parcel parcel, Parcelable parcelable, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    public static StrictMode.VmPolicy.Builder a(StrictMode.VmPolicy.Builder builder) {
        return builder.permitUnsafeIntentLaunch();
    }

    public static int b(int i) {
        if (i == -1) {
            return -1;
        }
        return i / 1000;
    }

    public static int c(Parcel parcel) {
        return d(parcel, 20293);
    }

    public static int d(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void e(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static void f(Parcel parcel, int i, boolean z) {
        g(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void g(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static void h(Parcel parcel, int i, int i2) {
        g(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void i(Parcel parcel, int i, long j) {
        g(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void j(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeBundle(bundle);
        e(parcel, d);
    }

    public static void k(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeByteArray(bArr);
        e(parcel, d);
    }

    public static void l(Parcel parcel, int i, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        e(parcel, d);
    }

    public static void m(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeStrongBinder(iBinder);
        e(parcel, d);
    }

    public static void n(Parcel parcel, int i, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeIntArray(iArr);
        e(parcel, d);
    }

    public static void o(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int d = d(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        e(parcel, d);
    }

    public static void p(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeString(str);
        e(parcel, d);
    }

    public static void q(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int d = d(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                U(parcel, parcelable, i2);
            }
        }
        e(parcel, d);
    }

    public static void r(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int d = d(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                U(parcel, parcelable, 0);
            }
        }
        e(parcel, d);
    }

    public static int s(int i) {
        return (char) i;
    }

    public static int t(Parcel parcel, int i) {
        D(parcel, i, 4);
        return parcel.readInt();
    }

    public static int u(Parcel parcel, int i) {
        if ((i & (-65536)) != -65536) {
            return (char) (i >> 16);
        }
        return parcel.readInt();
    }

    public static int v(Parcel parcel) {
        int readInt = parcel.readInt();
        int u = u(parcel, readInt);
        int s = s(readInt);
        int dataPosition = parcel.dataPosition();
        if (s == 20293) {
            int i = u + dataPosition;
            if (i >= dataPosition && i <= parcel.dataSize()) {
                return i;
            }
            throw new hmx(bfn.d(i, dataPosition, "Size read is invalid start=", " end="), parcel);
        }
        throw new hmx("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    public static long w(Parcel parcel, int i) {
        D(parcel, i, 8);
        return parcel.readLong();
    }

    public static Bundle x(Parcel parcel, int i) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + u);
        return readBundle;
    }

    public static IBinder y(Parcel parcel, int i) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + u);
        return readStrongBinder;
    }

    public static Parcelable z(Parcel parcel, int i, Parcelable.Creator creator) {
        int u = u(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (u == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + u);
        return parcelable;
    }

    public hnd(char[] cArr) {
    }

    public hnd(short[] sArr) {
        Math.max(5, 10);
    }
}
