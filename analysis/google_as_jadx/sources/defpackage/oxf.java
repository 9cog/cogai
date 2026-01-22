package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
/* compiled from: PG */
/* renamed from: oxf  reason: default package */
/* loaded from: classes.dex */
public final class oxf {
    public static final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    public static final Map b;

    static {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r1 = otm.class.getPackage();
        if (r1 != null) {
            str = r1.getName();
        } else {
            str = null;
        }
        if (str != null) {
            linkedHashMap.put(str, "OkHttp");
        }
        linkedHashMap.put(otm.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(ovt.class.getName(), "okhttp.Http2");
        linkedHashMap.put(oue.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        b = obr.G(linkedHashMap);
    }
}
