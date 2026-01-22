package f9;

import android.content.Context;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static l f8904a;

    private l() {
    }

    private String a(Calendar calendar, Integer num, String str) {
        return String.valueOf(calendar.getTimeInMillis() / 1000) + "::" + num.toString() + "::" + str;
    }

    public static l b() {
        if (f8904a == null) {
            f8904a = new l();
        }
        return f8904a;
    }

    private Map<String, g9.a> d(Context context) {
        HashMap hashMap = new HashMap();
        List<h9.a> g10 = a.f().g(context);
        if (g10 == null) {
            return hashMap;
        }
        for (h9.a aVar : g10) {
            try {
                hashMap.put(a(aVar.f9647m0, aVar.f9071k, "action"), aVar);
                a.f().h(context, aVar.f9071k);
            } catch (b9.a e10) {
                if (t8.a.f15586h.booleanValue()) {
                    e9.a.a("LostEventsManager", String.format("%s", e10.getMessage()));
                }
                e10.printStackTrace();
            }
        }
        a.f().d(context);
        return hashMap;
    }

    private Map<String, g9.a> e(Context context) {
        HashMap hashMap = new HashMap();
        List<h9.b> f10 = f.e().f(context);
        if (f10.isEmpty()) {
            return hashMap;
        }
        for (h9.b bVar : f10) {
            try {
                bVar.Q(context);
                hashMap.put(a(bVar.f9065b0, bVar.f9071k, "created"), bVar);
                f.e().h(context, bVar.f9071k, bVar.f9065b0);
            } catch (b9.a e10) {
                if (t8.a.f15586h.booleanValue()) {
                    e9.a.a("LostEventsManager", String.format("%s", e10.getMessage()));
                }
                e10.printStackTrace();
            }
        }
        f.e().d(context);
        return hashMap;
    }

    private Map<String, g9.a> f(Context context) {
        HashMap hashMap = new HashMap();
        List<h9.b> f10 = i.e().f(context);
        if (f10 == null) {
            return hashMap;
        }
        for (h9.b bVar : f10) {
            try {
                hashMap.put(a(bVar.f9067d0, bVar.f9071k, "displayed"), bVar);
                i.e().h(context, bVar.f9071k, bVar.f9067d0);
            } catch (b9.a e10) {
                if (t8.a.f15586h.booleanValue()) {
                    e9.a.a("LostEventsManager", String.format("%s", e10.getMessage()));
                }
                e10.printStackTrace();
            }
        }
        i.e().d(context);
        return hashMap;
    }

    private Map<String, g9.a> g(Context context) {
        HashMap hashMap = new HashMap();
        List<h9.a> f10 = h.e().f(context);
        if (f10 == null) {
            return hashMap;
        }
        for (h9.a aVar : f10) {
            try {
                aVar.Q(context);
                hashMap.put(a(aVar.f9648n0, aVar.f9071k, "dismissed"), aVar);
                h.e().h(context, aVar.f9071k, aVar.f9648n0);
            } catch (b9.a e10) {
                if (t8.a.f15586h.booleanValue()) {
                    e9.a.a("LostEventsManager", String.format("%s", e10.getMessage()));
                }
                e10.printStackTrace();
            }
        }
        h.e().d(context);
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
        if (r8.equals("displayed") == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(Context context, boolean z9, boolean z10, boolean z11, boolean z12) {
        TreeMap treeMap = new TreeMap();
        if (z9) {
            treeMap.putAll(e(context));
        } else {
            f.e().g(context);
        }
        if (z10) {
            treeMap.putAll(f(context));
        } else {
            i.e().g(context);
        }
        if (z11) {
            treeMap.putAll(d(context));
        } else {
            a.f().i(context);
        }
        if (z12) {
            treeMap.putAll(g(context));
        } else {
            h.e().g(context);
        }
        if (treeMap.isEmpty()) {
            return;
        }
        for (String str : treeMap.keySet()) {
            char c10 = 2;
            String substring = str.substring(str.lastIndexOf("::") + 2);
            substring.hashCode();
            switch (substring.hashCode()) {
                case -1422950858:
                    if (substring.equals("action")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 159466665:
                    if (substring.equals("dismissed")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 247594209:
                    break;
                case 1028554472:
                    if (substring.equals("created")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    w8.a.c().f(context, (h9.a) treeMap.get(str), false);
                    break;
                case 1:
                    w8.a.c().h(context, (h9.a) treeMap.get(str));
                    break;
                case 2:
                    w8.a.c().i(context, (h9.b) treeMap.get(str));
                    break;
                case 3:
                    w8.a.c().g(context, (h9.b) treeMap.get(str));
                    break;
            }
        }
    }

    public void h(Context context, h9.b bVar) {
        f.e().i(context, bVar);
        f.e().d(context);
    }

    public void i(Context context, h9.a aVar) {
        h.e().i(context, aVar);
        h.e().d(context);
    }

    public void j(Context context, h9.b bVar) {
        i.e().i(context, bVar);
        i.e().d(context);
    }
}
