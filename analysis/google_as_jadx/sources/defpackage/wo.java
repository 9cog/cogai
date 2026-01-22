package defpackage;

import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.work.impl.WorkDatabase;
import com.google.android.as.R;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: wo  reason: default package */
/* loaded from: classes.dex */
public final class wo {
    public wo() {
    }

    public static xn a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        xn m = xn.m(rootWindowInsets);
        m.p(m);
        m.o(view.getRootView());
        return m;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, 3);
    }

    public static void c(Window window) {
        if (Build.VERSION.SDK_INT >= 35) {
            window.setDecorFitsSystemWindows(false);
            return;
        }
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 256);
        window.setDecorFitsSystemWindows(false);
    }

    public static final void d(View view, abc abcVar) {
        ogo.e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, abcVar);
    }

    public static ace e(acg acgVar, ohn ohnVar, aco acoVar) {
        return acgVar.b(ogl.y(ohnVar), acoVar);
    }

    public static ace f(Class cls) {
        ogo.e(cls, "modelClass");
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    public static ace g(acg acgVar, Class cls) {
        ogo.e(cls, "modelClass");
        return acgVar.a(cls);
    }

    public static final String h(Collection collection) {
        ogo.e(collection, "collection");
        if (!collection.isEmpty()) {
            return ogy.I(obr.aE(collection, ",\n", "\n", "\n", 0, null, null, 56)).concat("},");
        }
        return " }";
    }

    public static final String i(aiz aizVar) {
        Collection collection;
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(aizVar.a);
        sb.append("',\n            |    columns = {");
        sb.append(h(obr.ap(aizVar.b.values(), new aja(1))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(h(aizVar.c));
        sb.append("\n            |    indices = {");
        Set set = aizVar.d;
        if (set == null || (collection = obr.ap(set, new aja(0))) == null) {
            collection = odc.a;
        }
        sb.append(h(collection));
        sb.append("\n            |}\n        ");
        return ogy.S(sb.toString());
    }

    public static final void j(Collection collection) {
        ogy.I(obr.aE(collection, ",", null, null, 0, null, null, 62));
        ogy.I(" }");
    }

    public static final void k(Collection collection) {
        ogy.I(obr.aE(collection, ",", null, null, 0, null, null, 62));
        ogy.I("},");
    }

    public static final boolean l(String str, String str2) {
        if (ogo.i(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0) {
                        if (charAt != '(') {
                            break;
                        }
                        i3 = 0;
                        charAt = '(';
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    String substring = str.substring(1, str.length() - 1);
                    ogo.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return ogo.i(ogy.p(substring).toString(), str2);
                }
            }
        }
        return false;
    }

    public static final boolean m(aiz aizVar, Object obj) {
        Set set;
        if (aizVar == obj) {
            return true;
        }
        if (!(obj instanceof aiz)) {
            return false;
        }
        aiz aizVar2 = (aiz) obj;
        if (!ogo.i(aizVar.a, aizVar2.a) || !ogo.i(aizVar.b, aizVar2.b) || !ogo.i(aizVar.c, aizVar2.c)) {
            return false;
        }
        Set set2 = aizVar.d;
        if (set2 == null || (set = aizVar2.d) == null) {
            return true;
        }
        return ogo.i(set2, set);
    }

    public static final void n(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    public static final int o(ajk ajkVar, String str) {
        int v = wn.v(ajkVar, str);
        if (v >= 0) {
            return v;
        }
        int v2 = wn.v(ajkVar, "`" + str + '`');
        if (v2 >= 0) {
            return v2;
        }
        return -1;
    }

    public static int[] p() {
        return new int[]{1, 2, 3, 4, 5, 6};
    }

    public static Paint.Join q(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                return Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }
        return Paint.Join.MITER;
    }

    public static Paint.Cap r(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 1) {
                return Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }
        return Paint.Cap.BUTT;
    }

    public static final int s(WorkDatabase workDatabase, String str) {
        int i;
        Long a = workDatabase.A().a(str);
        int i2 = 0;
        if (a != null) {
            i = (int) a.longValue();
        } else {
            i = 0;
        }
        if (i != Integer.MAX_VALUE) {
            i2 = i + 1;
        }
        t(workDatabase, str, i2);
        return i;
    }

    public static final void t(WorkDatabase workDatabase, String str, int i) {
        workDatabase.A().b(new avt(str, Long.valueOf(i)));
    }

    public static final awp u(List list, awp awpVar) {
        ogo.e(list, "schedulers");
        ogo.e(awpVar, "workSpec");
        ogo.e(awpVar, "workSpec");
        boolean c = awpVar.e.c("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean c2 = awpVar.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean c3 = awpVar.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (!c && c2 && c3) {
            String str = awpVar.c;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            apa apaVar = awpVar.e;
            ogo.e(apaVar, "data");
            xm.e(apaVar.b, linkedHashMap);
            xm.f("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str, linkedHashMap);
            return awp.f(awpVar, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", xm.d(linkedHashMap), 0, 0L, 0, 0, 0L, 0, 16777195);
        }
        return awpVar;
    }

    public static final long v(Duration duration) {
        ogo.e(duration, "<this>");
        return duration.toMillis();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02dd A[Catch: all -> 0x030b, TryCatch #1 {all -> 0x030b, blocks: (B:44:0x0198, B:49:0x01b1, B:50:0x01b6, B:52:0x01bc, B:54:0x01c8, B:58:0x01d9, B:85:0x02ca, B:89:0x02dd, B:86:0x02ce, B:94:0x02f8, B:59:0x01e3, B:65:0x0208, B:66:0x0214, B:68:0x021a, B:70:0x0223, B:74:0x023b, B:76:0x0257, B:77:0x0276, B:79:0x027c, B:80:0x028c, B:81:0x02ab, B:83:0x02b1, B:84:0x02c1), top: B:109:0x0198 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final aiz w(bdx bdxVar, String str) {
        boolean z;
        String e;
        Map e2;
        Set set;
        boolean z2;
        int i;
        String str2;
        aiy aiyVar;
        String str3;
        String str4 = "`)";
        aih l = bdxVar.l(a.am(str, "PRAGMA table_info(`", "`)"));
        try {
            long j = 0;
            String str5 = "name";
            if (!l.m()) {
                e2 = odd.a;
            } else {
                int o = o(l, "name");
                int o2 = o(l, "type");
                int o3 = o(l, "notnull");
                int o4 = o(l, "pk");
                int o5 = o(l, "dflt_value");
                odt odtVar = new odt();
                while (true) {
                    String e3 = l.e(o);
                    String e4 = l.e(o2);
                    if (l.c(o3) != j) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int c = (int) l.c(o4);
                    if (l.l(o5)) {
                        e = null;
                    } else {
                        e = l.e(o5);
                    }
                    odtVar.put(e3, new aiw(e3, e4, z, c, e, 2));
                    if (!l.m()) {
                        break;
                    }
                    j = 0;
                }
                e2 = odtVar.e();
            }
            l.j();
            l = bdxVar.l(a.am(str, "PRAGMA foreign_key_list(`", "`)"));
            try {
                int o6 = o(l, "id");
                int o7 = o(l, "seq");
                int o8 = o(l, "table");
                int o9 = o(l, "on_delete");
                int o10 = o(l, "on_update");
                int o11 = o(l, "id");
                int o12 = o(l, "seq");
                int o13 = o(l, "from");
                int o14 = o(l, "to");
                Map map = e2;
                odo odoVar = new odo((byte[]) null);
                while (l.m()) {
                    odoVar.add(new aiu((int) l.c(o11), (int) l.c(o12), l.e(o13), l.e(o14)));
                    str5 = str5;
                    o10 = o10;
                    o12 = o12;
                }
                String str6 = str5;
                int i2 = o10;
                List ao = obr.ao(obr.M(odoVar));
                l.k();
                ody odyVar = new ody();
                while (l.m()) {
                    if (l.c(o7) == 0) {
                        int c2 = (int) l.c(o6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<aiu> arrayList3 = new ArrayList();
                        for (Object obj : ao) {
                            if (((aiu) obj).a == c2) {
                                arrayList3.add(obj);
                            }
                        }
                        for (aiu aiuVar : arrayList3) {
                            arrayList.add(aiuVar.b);
                            arrayList2.add(aiuVar.c);
                        }
                        int i3 = i2;
                        odyVar.add(new aix(l.e(o8), l.e(o9), l.e(i3), arrayList, arrayList2));
                        i2 = i3;
                    }
                }
                Set x = obr.x(odyVar);
                l.j();
                l = bdxVar.l(a.am(str, "PRAGMA index_list(`", "`)"));
                try {
                    int o15 = o(l, str6);
                    int o16 = o(l, "origin");
                    int o17 = o(l, "unique");
                    if (o15 != -1 && o16 != -1 && o17 != -1) {
                        ody odyVar2 = new ody();
                        while (l.m()) {
                            if (ogo.i("c", l.e(o16))) {
                                String e5 = l.e(o15);
                                if (l.c(o17) == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                aih l2 = bdxVar.l(a.am(e5, "PRAGMA index_xinfo(`", str4));
                                int o18 = o(l2, "seqno");
                                int o19 = o(l2, "cid");
                                int o20 = o(l2, str6);
                                String str7 = str6;
                                int o21 = o(l2, "desc");
                                int i4 = o15;
                                if (o18 != -1 && o19 != -1 && o20 != -1 && o21 != -1) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    i = o16;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    while (l2.m()) {
                                        String str8 = str4;
                                        if (((int) l2.c(o19)) >= 0) {
                                            int c3 = (int) l2.c(o18);
                                            String e6 = l2.e(o20);
                                            if (l2.c(o21) > 0) {
                                                str3 = "DESC";
                                            } else {
                                                str3 = "ASC";
                                            }
                                            Integer valueOf = Integer.valueOf(c3);
                                            linkedHashMap.put(valueOf, e6);
                                            linkedHashMap2.put(valueOf, str3);
                                            str4 = str8;
                                            o21 = o21;
                                        } else {
                                            str4 = str8;
                                        }
                                    }
                                    str2 = str4;
                                    List<Map.Entry> ap = obr.ap(linkedHashMap.entrySet(), new aiv(1));
                                    ArrayList arrayList4 = new ArrayList(obr.aC(ap));
                                    for (Map.Entry entry : ap) {
                                        arrayList4.add((String) entry.getValue());
                                    }
                                    List as = obr.as(arrayList4);
                                    List<Map.Entry> ap2 = obr.ap(linkedHashMap2.entrySet(), new aiv(0));
                                    ArrayList arrayList5 = new ArrayList(obr.aC(ap2));
                                    for (Map.Entry entry2 : ap2) {
                                        arrayList5.add((String) entry2.getValue());
                                    }
                                    aiyVar = new aiy(e5, z2, as, obr.as(arrayList5));
                                    l2.j();
                                    if (aiyVar == null) {
                                        odyVar2.add(aiyVar);
                                        str6 = str7;
                                        o15 = i4;
                                        o16 = i;
                                        str4 = str2;
                                    }
                                }
                                i = o16;
                                str2 = str4;
                                l2.j();
                                aiyVar = null;
                                if (aiyVar == null) {
                                }
                            }
                        }
                        set = obr.x(odyVar2);
                        l.j();
                        return new aiz(str, map, x, set);
                    }
                    set = null;
                    l.j();
                    return new aiz(str, map, x, set);
                } finally {
                    l.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public wo(byte[] bArr) {
        new HashMap();
    }
}
