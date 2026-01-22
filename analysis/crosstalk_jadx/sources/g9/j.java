package g9;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class j extends a {

    /* renamed from: i  reason: collision with root package name */
    public String f9092i;

    /* renamed from: j  reason: collision with root package name */
    public String f9093j;

    /* renamed from: k  reason: collision with root package name */
    public String f9094k;

    /* renamed from: l  reason: collision with root package name */
    public String f9095l;

    /* renamed from: m  reason: collision with root package name */
    public String f9096m;

    /* renamed from: n  reason: collision with root package name */
    public Map<String, String> f9097n;

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("title", hashMap, this.f9092i);
        G("body", hashMap, this.f9093j);
        G("summary", hashMap, this.f9094k);
        G("largeIcon", hashMap, this.f9095l);
        G("bigPicture", hashMap, this.f9096m);
        J("buttonLabels", hashMap, this.f9097n);
        return hashMap;
    }

    @Override // g9.a
    /* renamed from: R */
    public j c(String str) {
        return (j) super.M(str);
    }

    @Override // g9.a
    /* renamed from: S */
    public j d(Map<String, Object> map) {
        this.f9092i = j(map, "title", String.class, null);
        this.f9093j = j(map, "body", String.class, null);
        this.f9094k = j(map, "summary", String.class, null);
        this.f9095l = j(map, "largeIcon", String.class, null);
        this.f9096m = j(map, "bigPicture", String.class, null);
        this.f9097n = E(map, "buttonLabels", null);
        return this;
    }
}
