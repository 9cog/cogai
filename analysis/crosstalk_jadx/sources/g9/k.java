package g9;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class k extends a {

    /* renamed from: i  reason: collision with root package name */
    public String f9098i;

    /* renamed from: j  reason: collision with root package name */
    public String f9099j;

    /* renamed from: k  reason: collision with root package name */
    public String f9100k;

    /* renamed from: l  reason: collision with root package name */
    public String f9101l;

    /* renamed from: m  reason: collision with root package name */
    public Long f9102m;

    public k() {
    }

    public k(String str, String str2, String str3, String str4) {
        this.f9098i = str;
        this.f9099j = str2;
        this.f9100k = str3;
        this.f9101l = str4;
        this.f9102m = Long.valueOf(System.currentTimeMillis());
    }

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("title", hashMap, this.f9098i);
        G("summary", hashMap, this.f9099j);
        G("messages", hashMap, this.f9100k);
        G("largeIcon", hashMap, this.f9101l);
        G("timestamp", hashMap, this.f9102m);
        return hashMap;
    }

    @Override // g9.a
    /* renamed from: R */
    public c c(String str) {
        return (c) super.M(str);
    }

    @Override // g9.a
    /* renamed from: S */
    public k d(Map<String, Object> map) {
        this.f9098i = j(map, "title", String.class, null);
        this.f9099j = j(map, "summary", String.class, null);
        this.f9100k = j(map, "messages", String.class, null);
        this.f9101l = j(map, "largeIcon", String.class, null);
        this.f9102m = i(map, "timestamp", Long.class, null);
        return this;
    }
}
