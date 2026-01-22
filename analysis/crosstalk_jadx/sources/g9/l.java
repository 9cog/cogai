package g9;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class l extends a {

    /* renamed from: i  reason: collision with root package name */
    public boolean f9103i = false;

    /* renamed from: j  reason: collision with root package name */
    public String f9104j;

    /* renamed from: k  reason: collision with root package name */
    public g f9105k;

    /* renamed from: l  reason: collision with root package name */
    public m f9106l;

    /* renamed from: m  reason: collision with root package name */
    public List<c> f9107m;

    /* renamed from: n  reason: collision with root package name */
    public Map<String, j> f9108n;

    private static List<c> S(Map<String, Object> map) {
        if (map.containsKey("actionButtons")) {
            Object obj = map.get("actionButtons");
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (!(obj2 instanceof Map)) {
                        return null;
                    }
                    Map<String, Object> map2 = (Map) obj2;
                    if (!map2.isEmpty()) {
                        arrayList.add(new c().d(map2));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return arrayList;
            }
            return null;
        }
        return null;
    }

    private static g T(Map<String, Object> map) {
        if (map.containsKey("content")) {
            Object obj = map.get("content");
            if (obj instanceof Map) {
                Map<String, Object> map2 = (Map) obj;
                if (map2.isEmpty()) {
                    return null;
                }
                return new g().d(map2);
            }
            return null;
        }
        return null;
    }

    private Map<String, j> U(Map<String, Object> map) {
        Map map2;
        if (map.containsKey("localizations")) {
            Object obj = map.get("localizations");
            if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    if (entry.getValue() instanceof Map) {
                        j d10 = new j().d((Map) entry.getValue());
                        if (d10 != null) {
                            hashMap.put((String) entry.getKey(), d10);
                        }
                    }
                }
                if (hashMap.isEmpty()) {
                    return null;
                }
                return hashMap;
            }
            return null;
        }
        return null;
    }

    private static m V(Map<String, Object> map) {
        if (map.containsKey("schedule")) {
            Object obj = map.get("schedule");
            if (obj instanceof Map) {
                return m.T((Map) obj);
            }
            return null;
        }
        return null;
    }

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        if (this.f9105k == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        F("content", hashMap, this.f9105k);
        F("schedule", hashMap, this.f9106l);
        I("actionButtons", hashMap, this.f9107m);
        J("localizations", hashMap, this.f9108n);
        return hashMap;
    }

    @Override // g9.a
    public void Q(Context context) {
        g gVar = this.f9105k;
        if (gVar == null) {
            throw b9.b.e().c("NotificationModel", "INVALID_ARGUMENTS", "Notification content is required", "arguments.invalid.notificationContent");
        }
        gVar.Q(context);
        m mVar = this.f9106l;
        if (mVar != null) {
            mVar.Q(context);
        }
        List<c> list = this.f9107m;
        if (list != null) {
            for (c cVar : list) {
                cVar.Q(context);
            }
        }
    }

    public l R() {
        return new l().d(P());
    }

    @Override // g9.a
    /* renamed from: W */
    public l c(String str) {
        return (l) super.M(str);
    }

    @Override // g9.a
    /* renamed from: X */
    public l d(Map<String, Object> map) {
        g T = T(map);
        this.f9105k = T;
        if (T == null) {
            return null;
        }
        this.f9106l = V(map);
        this.f9107m = S(map);
        this.f9108n = U(map);
        return this;
    }
}
