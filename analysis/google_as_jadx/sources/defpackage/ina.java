package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ina  reason: default package */
/* loaded from: classes.dex */
public final class ina {
    public static final /* synthetic */ int a = 0;
    private static final NumberFormat b = NumberFormat.getIntegerInstance(Locale.US);
    private static final Set c = new HashSet();
    private static final Object d = new Object();

    static {
        TimeUnit.DAYS.toMillis(1L);
        TimeUnit.HOURS.toMillis(1L);
        TimeUnit.MINUTES.toMillis(1L);
        TimeUnit.SECONDS.toMillis(1L);
    }

    public static imo a() {
        imo imoVar = new imo();
        imoVar.b = "--empty--";
        imoVar.c = (byte) (imoVar.c | 9);
        imoVar.f(Integer.MAX_VALUE);
        imoVar.c = (byte) (imoVar.c | 32);
        imoVar.e(true);
        imoVar.a = true;
        imoVar.c = (byte) (imoVar.c | 4);
        imoVar.d(false);
        imoVar.f(180);
        imoVar.e(true);
        imoVar.d(true);
        return imoVar;
    }

    public static String b(int i, int i2, int i3, int i4) {
        String str;
        String str2;
        String str3;
        String str4 = "?";
        if (i == 0) {
            str = "*";
        } else if (i != 1) {
            if (i != 2) {
                str = "?";
            } else {
                str = "m";
            }
        } else {
            str = "W";
        }
        if (i2 == 0) {
            str2 = "*";
        } else if (i2 != 1) {
            if (i2 != 2) {
                str2 = "?";
            } else {
                str2 = "b";
            }
        } else {
            str2 = "C";
        }
        if (i3 == 0) {
            str3 = "*";
        } else if (i3 != 1) {
            if (i3 != 2) {
                str3 = "?";
            } else {
                str3 = "u";
            }
        } else {
            str3 = "I";
        }
        if (i4 == 0) {
            str4 = "*";
        } else if (i4 != 1) {
            if (i4 == 2) {
                str4 = "l";
            }
        } else {
            str4 = "N";
        }
        return str + ":" + str2 + ":" + str3 + ":" + str4;
    }

    public static String c(boolean z, boolean z2, boolean z3, boolean z4) {
        int i;
        int i2;
        int i3;
        int i4 = 2;
        if (true != z) {
            i = 2;
        } else {
            i = 1;
        }
        if (true != z2) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        if (true != z3) {
            i3 = 2;
        } else {
            i3 = 1;
        }
        if (true == z4) {
            i4 = 1;
        }
        return b(i, i2, i3, i4);
    }

    public static String d(long j) {
        String format;
        String str;
        int i = (j > 1073741824L ? 1 : (j == 1073741824L ? 0 : -1));
        if (i >= 0) {
            format = b.format(Math.min(Math.ceil(j / 1.073741824E9d), 999.0d));
        } else if (j >= 1048576) {
            format = b.format(Math.ceil(j / 1048576.0d));
        } else {
            format = b.format(Math.ceil(j / 1024.0d));
        }
        if (i >= 0) {
            str = "GB";
        } else if (j >= 1048576) {
            str = "MB";
        } else {
            str = "kB";
        }
        return a.ap(str, format, " ");
    }

    public static String e(long j) {
        return DateFormat.getDateTimeInstance(3, 3).format(new Date(j));
    }

    public static String f(int i) {
        if (i != 1) {
            if (i != 2) {
                return "?";
            }
            return "aggressive";
        }
        return "chill";
    }

    public static String g(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            String name = parentFile.getName();
            String name2 = file.getName();
            return name + "/" + name2;
        }
        return file.getName();
    }

    public static String h(Collection collection, kza kzaVar) {
        if (collection.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : collection) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append((String) kzaVar.a(obj));
        }
        sb.append("]");
        return sb.toString();
    }

    public static String i(long j) {
        if (j == Long.MAX_VALUE) {
            return "<unlimited>";
        }
        return d(j);
    }

    public static String j(String str, Long l) {
        if (!q(str)) {
            return Long.toString(l.longValue());
        }
        return "redacted";
    }

    public static String k(String str, String str2) {
        if (!q(str)) {
            return str2;
        }
        return "redacted";
    }

    public static String l(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "<unknown>";
                }
                return "pinned";
            }
            return "reserved";
        }
        return "not_res";
    }

    public static String m(int i) {
        if (i == 0) {
            return "*";
        }
        String str = "";
        if ((i & 1) != 0) {
            str = w("", "fg");
            i &= -2;
        }
        if ((i & 2) != 0) {
            str = w(str, "bg");
            i &= -3;
        }
        if (i != 0) {
            return w(str, "?");
        }
        return str;
    }

    public static String n(String str) {
        int i = 0;
        while (i < str.length() && str.charAt(i) == '0') {
            i++;
        }
        return str.substring(i);
    }

    public static void o(boolean z) {
        if (!z) {
            return;
        }
        throw new UnsupportedOperationException("Operation not supported on a closed object.");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void p(Collection collection, Collection collection2, imz imzVar, Comparator comparator) {
        boolean z;
        int compare;
        lnr listIterator = ((lgq) collection).listIterator();
        lnr listIterator2 = ((lgq) collection2).listIterator();
        Object V = hie.V(listIterator, null);
        Object V2 = hie.V(listIterator2, null);
        while (true) {
            if (V != null) {
                if (V2 != null && (compare = comparator.compare(V, V2)) >= 0) {
                    if (compare <= 0) {
                        z = false;
                    }
                } else {
                    z = true;
                }
                if (!z) {
                    if (z) {
                        hgz.at(V);
                        imzVar.a(V, 2);
                    }
                    Object V3 = hie.V(listIterator, null);
                    if (V3 != null) {
                        hgz.at(V);
                        if (comparator.compare(V, V3) > 0) {
                            throw new IllegalArgumentException("The left list is not ordered.");
                        }
                    }
                    V = V3;
                }
                if (!z) {
                    if (z) {
                        hgz.at(V2);
                        imzVar.a(V2, 1);
                    }
                    Object V4 = hie.V(listIterator2, null);
                    if (V4 != null) {
                        hgz.at(V2);
                        if (comparator.compare(V2, V4) > 0) {
                            throw new IllegalArgumentException("The right list is not ordered.");
                        }
                    }
                    V2 = V4;
                }
            } else if (V2 == null) {
                return;
            }
            z = true;
            if (!z) {
            }
            if (!z) {
            }
        }
    }

    public static boolean q(String str) {
        boolean contains;
        synchronized (d) {
            contains = c.contains(str);
        }
        return contains;
    }

    public static void r(String str, long j) {
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s must be greater than zero.", str));
    }

    public static void s(String str, long j) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s must be greater than or equal to zero.", str));
    }

    public static boolean t(int i) {
        if ((i & 1) != 0) {
            return true;
        }
        return false;
    }

    public static List u(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, kza kzaVar) {
        Throwable th;
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            sb.append("SELECT ");
            jro.p(", ", strArr, sb);
            sb.append(" FROM ");
            sb.append(str);
            String str2 = strArr[0];
            sb.append(" GROUP BY " + str2);
            jiq o = jro.o(sb, arrayList2);
            cursor = sQLiteDatabase.rawQuery(o.a, o.a());
            while (cursor != null) {
                try {
                    if (!cursor.moveToNext()) {
                        break;
                    }
                    Object a2 = kzaVar.a(cursor);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    public static void v(int i) {
        if (i >= 0 && i <= 2) {
            return;
        }
        throw new IllegalArgumentException(a.ak(i, "Invalid reservation state value: "));
    }

    private static String w(String str, String str2) {
        if (!str.isEmpty()) {
            str = str.concat("|");
        }
        return str.concat(str2);
    }
}
