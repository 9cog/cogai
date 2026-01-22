package g9;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: i  reason: collision with root package name */
    public String f9018i;

    /* renamed from: j  reason: collision with root package name */
    public String f9019j = "0";

    /* renamed from: k  reason: collision with root package name */
    public String f9020k = "0";

    /* renamed from: l  reason: collision with root package name */
    public String f9021l;

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("defaultIcon", hashMap, this.f9018i);
        G("silentHandle", hashMap, this.f9019j);
        G("awesomeDartBGHandle", hashMap, this.f9020k);
        G("bgHandleClass", hashMap, this.f9021l);
        return hashMap;
    }

    @Override // g9.a
    /* renamed from: R */
    public b c(String str) {
        return (b) super.M(str);
    }

    @Override // g9.a
    public a d(Map<String, Object> map) {
        this.f9018i = j(map, "defaultIcon", String.class, null);
        this.f9019j = j(map, "silentHandle", String.class, null);
        this.f9020k = j(map, "awesomeDartBGHandle", String.class, null);
        this.f9021l = j(map, "bgHandleClass", String.class, null);
        return this;
    }
}
