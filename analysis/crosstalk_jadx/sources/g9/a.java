package g9;

import android.content.Context;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k9.n;
import k9.o;
import me.carda.awesome_notifications.core.enumerators.q;
/* loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* renamed from: h  reason: collision with root package name */
    public static Map<String, Object> f9012h = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private k5.e f9015g = new k5.e();

    /* renamed from: e  reason: collision with root package name */
    protected final n f9013e = n.c();

    /* renamed from: f  reason: collision with root package name */
    protected final o f9014f = o.c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: g9.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0132a<T> extends a5.b<List<T>> {
        C0132a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* loaded from: classes.dex */
    public class b<K, T> extends a5.b<Map<T, K>> {
        b() {
        }
    }

    private void L(String str, Map<String, Object> map, q qVar) {
        if (qVar == null) {
            return;
        }
        map.put(str, qVar.g());
    }

    public me.carda.awesome_notifications.core.enumerators.o A(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.o> cls, me.carda.awesome_notifications.core.enumerators.o oVar) {
        Object obj = map.get(str);
        return obj == null ? oVar : obj instanceof String ? me.carda.awesome_notifications.core.enumerators.o.i((String) obj) : obj instanceof me.carda.awesome_notifications.core.enumerators.o ? (me.carda.awesome_notifications.core.enumerators.o) obj : oVar;
    }

    public long[] B(Map<String, Object> map, String str, Class<long[]> cls, long[] jArr) {
        Object obj = map.get(str);
        return obj == null ? jArr : obj instanceof List ? z4.h.f((List) obj) : obj instanceof long[] ? (long[]) obj : jArr;
    }

    public List<Calendar> C(Map<String, Object> map, String str, List<Calendar> list) {
        Object obj = map.get(str);
        if (obj != null && List.class.isAssignableFrom(obj.getClass())) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : (List) obj) {
                arrayList.add(this.f9013e.a(str2));
            }
            return arrayList;
        }
        return list;
    }

    public <T> List<T> D(Map<String, Object> map, String str, List<T> list) {
        Object obj = map.get(str);
        if (obj == null) {
            return list;
        }
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.startsWith("[")) {
                try {
                    List<T> list2 = (List) this.f9015g.h(str2, new C0132a().b());
                    return list2 != null ? list2 : list;
                } catch (Exception unused) {
                    return list;
                }
            }
            String[] split = str2.split(",");
            ArrayList arrayList = new ArrayList();
            for (String str3 : split) {
                arrayList.add(str3.trim());
            }
            return arrayList.isEmpty() ? list : arrayList;
        }
        return list;
    }

    public <T, K> Map<T, K> E(Map<String, Object> map, String str, Map<T, K> map2) {
        Object obj = map.get(str);
        if (obj == null) {
            return map2;
        }
        Type b10 = new b().b();
        try {
            k5.e eVar = this.f9015g;
            Map<T, K> map3 = (Map) eVar.h(eVar.q(obj), b10);
            return map3 != null ? map3 : map2;
        } catch (Exception unused) {
            return map2;
        }
    }

    public void F(String str, Map<String, Object> map, a aVar) {
        if (aVar == null) {
            return;
        }
        map.put(str, aVar.P());
    }

    public void G(String str, Map<String, Object> map, Serializable serializable) {
        if (serializable == null) {
            return;
        }
        if (serializable instanceof q) {
            L(str, map, (q) serializable);
        } else {
            map.put(str, serializable);
        }
    }

    public void H(String str, Map<String, Object> map, Calendar calendar) {
        if (calendar == null) {
            return;
        }
        map.put(str, this.f9013e.d(calendar));
    }

    public void I(String str, Map<String, Object> map, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof a) {
                obj = ((a) obj).P();
            } else if (obj instanceof q) {
                obj = ((q) obj).g();
            } else if (obj instanceof Calendar) {
                obj = n.c().d((Calendar) obj);
            } else if (obj instanceof Serializable) {
            }
            arrayList.add(obj);
        }
        map.put(str, arrayList);
    }

    public void J(String str, Map<String, Object> map, Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                boolean z9 = value instanceof a;
                String str2 = (String) entry.getKey();
                if (z9) {
                    value = ((a) value).P();
                }
                hashMap.put(str2, value);
            }
        }
        map.put(str, hashMap);
    }

    public void K(String str, Map<String, Object> map, TimeZone timeZone) {
        if (timeZone == null) {
            return;
        }
        map.put(str, this.f9013e.e(timeZone));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a M(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return d(k9.j.e(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String N() {
        return k9.j.g(P());
    }

    public abstract String O();

    public abstract Map<String, Object> P();

    public abstract void Q(Context context);

    public abstract a c(String str);

    public abstract a d(Map<String, Object> map);

    public Boolean e(Map<String, Object> map, String str, Class<Boolean> cls, Boolean bool) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof Boolean)) ? (Boolean) obj : bool;
    }

    public Float f(Map<String, Object> map, String str, Class<Float> cls, Float f10) {
        Object obj = map.get(str);
        if (obj == null) {
            return f10;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            try {
                return Float.valueOf(Float.parseFloat((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        return f10;
    }

    public Integer h(Map<String, Object> map, String str, Class<Integer> cls, Integer num) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof Number)) ? Integer.valueOf(((Number) obj).intValue()) : num;
    }

    public Long i(Map<String, Object> map, String str, Class<Long> cls, Long l10) {
        Object obj = map.get(str);
        if (obj == null) {
            return l10;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (cls == Long.class && (obj instanceof String)) {
            Matcher matcher = Pattern.compile("(0x|#)(\\w{2})?(\\w{6})", 2).matcher((String) obj);
            if (matcher.find()) {
                String group = matcher.group(2);
                StringBuilder sb = new StringBuilder();
                if (group == null) {
                    group = "FF";
                }
                sb.append(group);
                sb.append(matcher.group(3));
                String sb2 = sb.toString();
                return cls.cast(Long.valueOf(o.c().e(sb2).booleanValue() ? 0L : 0 + Long.parseLong(sb2, 16)));
            }
        }
        return l10;
    }

    public String j(Map<String, Object> map, String str, Class<String> cls, String str2) {
        Object obj = map.get(str);
        return obj == null ? str2 : obj instanceof String ? (String) obj : obj.toString();
    }

    public Calendar k(Map<String, Object> map, String str, Class<Calendar> cls, Calendar calendar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? this.f9013e.a((String) obj) : calendar;
    }

    public TimeZone l(Map<String, Object> map, String str, Class<TimeZone> cls, TimeZone timeZone) {
        Object obj = map.get(str);
        return obj == null ? timeZone : this.f9013e.b((String) obj);
    }

    public me.carda.awesome_notifications.core.enumerators.a n(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.a> cls, me.carda.awesome_notifications.core.enumerators.a aVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.a.i((String) obj) : aVar;
    }

    public me.carda.awesome_notifications.core.enumerators.b p(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.b> cls, me.carda.awesome_notifications.core.enumerators.b bVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.b.i((String) obj) : bVar;
    }

    public me.carda.awesome_notifications.core.enumerators.c q(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.c> cls, me.carda.awesome_notifications.core.enumerators.c cVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.c.i((String) obj) : cVar;
    }

    public me.carda.awesome_notifications.core.enumerators.d r(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.d> cls, me.carda.awesome_notifications.core.enumerators.d dVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.d.i((String) obj) : dVar;
    }

    public me.carda.awesome_notifications.core.enumerators.e t(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.e> cls, me.carda.awesome_notifications.core.enumerators.e eVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.e.i((String) obj) : eVar;
    }

    public me.carda.awesome_notifications.core.enumerators.f u(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.f> cls, me.carda.awesome_notifications.core.enumerators.f fVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.f.i((String) obj) : fVar;
    }

    public me.carda.awesome_notifications.core.enumerators.h v(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.h> cls, me.carda.awesome_notifications.core.enumerators.h hVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.h.i((String) obj) : hVar;
    }

    public me.carda.awesome_notifications.core.enumerators.i w(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.i> cls, me.carda.awesome_notifications.core.enumerators.i iVar) {
        Object obj = map.get(str);
        return (obj != null && (obj instanceof String)) ? me.carda.awesome_notifications.core.enumerators.i.k((String) obj) : iVar;
    }

    public me.carda.awesome_notifications.core.enumerators.j x(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.j> cls, me.carda.awesome_notifications.core.enumerators.j jVar) {
        Object obj = map.get(str);
        return obj == null ? jVar : obj instanceof String ? me.carda.awesome_notifications.core.enumerators.j.i((String) obj) : obj instanceof me.carda.awesome_notifications.core.enumerators.j ? (me.carda.awesome_notifications.core.enumerators.j) obj : jVar;
    }

    public me.carda.awesome_notifications.core.enumerators.k y(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.k> cls, me.carda.awesome_notifications.core.enumerators.k kVar) {
        Object obj = map.get(str);
        return obj == null ? kVar : obj instanceof String ? me.carda.awesome_notifications.core.enumerators.k.i((String) obj) : obj instanceof me.carda.awesome_notifications.core.enumerators.k ? (me.carda.awesome_notifications.core.enumerators.k) obj : kVar;
    }

    public me.carda.awesome_notifications.core.enumerators.n z(Map<String, Object> map, String str, Class<me.carda.awesome_notifications.core.enumerators.n> cls, me.carda.awesome_notifications.core.enumerators.n nVar) {
        Object obj = map.get(str);
        return obj == null ? nVar : obj instanceof String ? me.carda.awesome_notifications.core.enumerators.n.i((String) obj) : obj instanceof me.carda.awesome_notifications.core.enumerators.n ? (me.carda.awesome_notifications.core.enumerators.n) obj : nVar;
    }
}
