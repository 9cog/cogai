package defpackage;

import j$.util.DesugarCollections;
import j$.util.DesugarTimeZone;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: oty  reason: default package */
/* loaded from: classes.dex */
public final class oty {
    public static final byte[] a = new byte[0];
    public static final oth b;
    public static final otu c;
    public static final TimeZone d;
    public static final String e;
    private static final oir f;

    static {
        boolean K;
        String[] strArr = (String[]) new String[0].clone();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (str != null) {
                strArr[i] = ogy.p(str).toString();
            } else {
                throw new IllegalArgumentException("Headers cannot be null");
            }
        }
        int C = ogl.C(0, strArr.length - 1, 2);
        if (C >= 0) {
            int i2 = 0;
            while (true) {
                String str2 = strArr[i2];
                String str3 = strArr[i2 + 1];
                nxl.P(str2);
                nxl.Q(str3, str2);
                if (i2 == C) {
                    break;
                }
                i2 += 2;
            }
        }
        b = new oth(strArr);
        oyj oyjVar = new oyj();
        oyjVar.P(a);
        c = new ott(oyjVar);
        B(0L, 0L);
        obr obrVar = oyu.c;
        oym oymVar = oym.a;
        obrVar.bq(obr.bs("efbbbf"), obr.bs("feff"), obr.bs("fffe"), obr.bs("0000ffff"), obr.bs("ffff0000"));
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        ogo.b(timeZone);
        d = timeZone;
        f = new oir("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String name = otm.class.getName();
        ogo.d(name, "getName(...)");
        String q = ogy.q(name, "okhttp3.");
        ogo.e(q, "<this>");
        ogo.e(q, "<this>");
        if (q instanceof String) {
            K = ogy.z(q, "Client");
        } else {
            K = ogy.K(q, q.length() - "Client".length(), "Client", 0, "Client".length());
        }
        if (K) {
            q = q.substring(0, q.length() - "Client".length());
            ogo.d(q, "substring(...)");
        }
        e = q;
    }

    public static final int A(long j, TimeUnit timeUnit) {
        long j2 = 0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis <= 2147483647L) {
                    if (millis == 0) {
                        if (i > 0) {
                            throw new IllegalArgumentException("timeout too small.");
                        }
                    } else {
                        j2 = millis;
                    }
                    return (int) j2;
                }
                throw new IllegalArgumentException("timeout too large.");
            }
            throw new IllegalStateException("unit == null");
        }
        throw new IllegalStateException("timeout < 0");
    }

    public static final void B(long j, long j2) {
        if (j >= 0 && j >= j2) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public static /* synthetic */ int C(String str, char c2, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = str.length();
        }
        return a(str, c2, 0, i);
    }

    public static final boolean D(ozi oziVar, TimeUnit timeUnit) {
        ogo.e(timeUnit, "timeUnit");
        try {
            return x(oziVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final void E(Exception exc, List list) {
        ogo.e(exc, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            obr.m(exc, (Exception) it.next());
        }
    }

    public static final int a(String str, char c2, int i, int i2) {
        ogo.e(str, "<this>");
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int b(String str, String str2, int i, int i2) {
        ogo.e(str, "<this>");
        while (i < i2) {
            if (ogy.x(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int c(String str) {
        ogo.e(str, "<this>");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (ogo.a(charAt, 31) <= 0 || ogo.a(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int d(String str, int i, int i2) {
        ogo.e(str, "<this>");
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int e(String str, int i, int i2) {
        ogo.e(str, "<this>");
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char charAt = str.charAt(i3);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final int f(char c2) {
        if (c2 >= '0' && c2 < ':') {
            return c2 - '0';
        }
        if (c2 >= 'a' && c2 < 'g') {
            return c2 - 'W';
        }
        if (c2 < 'A' || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final int g(oyl oylVar) {
        ogo.e(oylVar, "<this>");
        return z(oylVar.d()) | (z(oylVar.d()) << 16) | (z(oylVar.d()) << 8);
    }

    public static final int h(String str, int i) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public static final long i(ots otsVar) {
        String b2 = otsVar.f.b("Content-Length");
        if (b2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(b2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final Object j(Object obj, Class cls, String str) {
        Object obj2;
        Object j;
        ogo.e(cls, "fieldType");
        Class<?> cls2 = obj.getClass();
        while (true) {
            obj2 = null;
            if (!ogo.i(cls2, Object.class)) {
                try {
                    Field declaredField = cls2.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    Object obj3 = declaredField.get(obj);
                    if (!cls.isInstance(obj3)) {
                        break;
                    }
                    obj2 = cls.cast(obj3);
                    break;
                } catch (NoSuchFieldException unused) {
                    cls2 = cls2.getSuperclass();
                }
            } else if (ogo.i(str, "delegate") || (j = j(obj, Object.class, "delegate")) == null) {
                return null;
            } else {
                return j(j, cls, str);
            }
        }
        return obj2;
    }

    public static final String k(String str, Object... objArr) {
        int length = objArr.length;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        ogo.d(format, "format(...)");
        return format;
    }

    public static final String l(otj otjVar, boolean z) {
        String str;
        if (ogy.y(otjVar.c, ":")) {
            str = "[" + otjVar.c + "]";
        } else {
            str = otjVar.c;
        }
        if (!z && otjVar.d == nxl.L(otjVar.b)) {
            return str;
        }
        return str + ":" + otjVar.d;
    }

    public static final String m(String str, int i, int i2) {
        ogo.e(str, "<this>");
        int d2 = d(str, i, i2);
        String substring = str.substring(d2, e(str, d2, i2));
        ogo.d(substring, "substring(...)");
        return substring;
    }

    @SafeVarargs
    public static final List n(Object... objArr) {
        ogo.e(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = DesugarCollections.unmodifiableList(obr.P(Arrays.copyOf(objArr2, objArr2.length)));
        ogo.d(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }

    public static final List o(List list) {
        ogo.e(list, "<this>");
        List unmodifiableList = DesugarCollections.unmodifiableList(obr.au(list));
        ogo.d(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }

    public static final oth p(List list) {
        ogo.e(list, "<this>");
        ftc ftcVar = new ftc(null, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ovp ovpVar = (ovp) it.next();
            ftcVar.U(ovpVar.g.e(), ovpVar.h.e());
        }
        return ftcVar.T();
    }

    public static final void q(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void r(Socket socket) {
        ogo.e(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (ogo.i(e3.getMessage(), "bio == null")) {
                return;
            }
            throw e3;
        } catch (Exception unused) {
        }
    }

    public static final boolean s(String str) {
        ogo.e(str, "<this>");
        return f.a(str);
    }

    public static final boolean t(otj otjVar, otj otjVar2) {
        if (ogo.i(otjVar.c, otjVar2.c) && otjVar.d == otjVar2.d && ogo.i(otjVar.b, otjVar2.b)) {
            return true;
        }
        return false;
    }

    public static final boolean u(String[] strArr, String[] strArr2, Comparator comparator) {
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator g = ogl.g(strArr2);
                while (g.hasNext()) {
                    if (comparator.compare(str, (String) g.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean v(Socket socket, oyl oylVar) {
        ogo.e(socket, "<this>");
        ogo.e(oylVar, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z = !oylVar.z();
                socket.setSoTimeout(soTimeout);
                return z;
            } catch (Throwable th) {
                socket.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean w(String str) {
        ogo.e(str, "name");
        if (!ogy.A(str, "Authorization") && !ogy.A(str, "Cookie") && !ogy.A(str, "Proxy-Authorization") && !ogy.A(str, "Set-Cookie")) {
            return false;
        }
        return true;
    }

    public static final boolean x(ozi oziVar, int i, TimeUnit timeUnit) {
        long j;
        boolean z;
        ogo.e(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        if (oziVar.a().h()) {
            j = oziVar.a().j() - nanoTime;
        } else {
            j = Long.MAX_VALUE;
        }
        oziVar.a().m(Math.min(j, timeUnit.toNanos(i)) + nanoTime);
        try {
            oyj oyjVar = new oyj();
            while (oziVar.b(oyjVar, 8192L) != -1) {
                oyjVar.w();
            }
            z = true;
        } catch (InterruptedIOException unused) {
            z = false;
        } catch (Throwable th) {
            int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
            ozk a2 = oziVar.a();
            if (i2 == 0) {
                a2.k();
            } else {
                a2.m(nanoTime + j);
            }
            throw th;
        }
        if (j == Long.MAX_VALUE) {
            oziVar.a().k();
        } else {
            oziVar.a().m(nanoTime + j);
        }
        return z;
    }

    public static final String[] y(String[] strArr, String[] strArr2, Comparator comparator) {
        ogo.e(strArr, "<this>");
        ogo.e(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i++;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final int z(byte b2) {
        return b2 & 255;
    }
}
