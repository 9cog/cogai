package f2;

import java.util.Map;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f8755a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8756b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8757c;

    /* renamed from: d  reason: collision with root package name */
    private final a f8758d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f8759e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f8760f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f8761g;

    /* renamed from: h  reason: collision with root package name */
    private final Integer f8762h;

    private d(String str, String str2, String str3, a aVar, boolean z9, boolean z10, boolean z11, Integer num) {
        this.f8755a = str;
        this.f8756b = str2;
        this.f8757c = str3;
        this.f8758d = aVar;
        this.f8759e = z9;
        this.f8760f = z10;
        this.f8761g = z11;
        this.f8762h = num;
    }

    public static d i(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        a c10 = a.c((Map) map.get("notificationIcon"));
        String str = (String) map.get("notificationTitle");
        String str2 = (String) map.get("notificationChannelName");
        String str3 = (String) map.get("notificationText");
        Boolean bool = (Boolean) map.get("enableWifiLock");
        Boolean bool2 = (Boolean) map.get("enableWakeLock");
        Boolean bool3 = (Boolean) map.get("setOngoing");
        Object obj = map.get("color");
        return new d(str, str3, str2, c10, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), obj != null ? Integer.valueOf(((Number) obj).intValue()) : null);
    }

    public Integer a() {
        return this.f8762h;
    }

    public String b() {
        return this.f8757c;
    }

    public a c() {
        return this.f8758d;
    }

    public String d() {
        return this.f8756b;
    }

    public String e() {
        return this.f8755a;
    }

    public boolean f() {
        return this.f8760f;
    }

    public boolean g() {
        return this.f8759e;
    }

    public boolean h() {
        return this.f8761g;
    }
}
