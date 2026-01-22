package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
@Deprecated
/* renamed from: aam  reason: default package */
/* loaded from: classes.dex */
final class aam {
    final Map a = new HashMap();
    final Map b;

    public aam(Map map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            aax aaxVar = (aax) entry.getValue();
            List list = (List) this.a.get(aaxVar);
            if (list == null) {
                list = new ArrayList();
                this.a.put(aaxVar, list);
            }
            list.add((aan) entry.getKey());
        }
    }

    public static void a(List list, abc abcVar, aax aaxVar, Object obj) {
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size >= 0) {
                    aan aanVar = (aan) list.get(size);
                    try {
                        int i = aanVar.a;
                        if (i != 0) {
                            if (i != 1) {
                                aanVar.b.invoke(obj, abcVar, aaxVar);
                            } else {
                                aanVar.b.invoke(obj, abcVar);
                            }
                        } else {
                            aanVar.b.invoke(obj, null);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException("Failed to call observer method", e2.getCause());
                    }
                } else {
                    return;
                }
            }
        }
    }
}
