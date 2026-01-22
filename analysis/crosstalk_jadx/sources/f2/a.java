package f2;

import java.util.Map;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f8736a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8737b;

    private a(String str, String str2) {
        this.f8736a = str;
        this.f8737b = str2;
    }

    public static a c(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new a((String) map.get("name"), (String) map.get("defType"));
    }

    public String a() {
        return this.f8737b;
    }

    public String b() {
        return this.f8736a;
    }
}
