package g9;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: i  reason: collision with root package name */
    public String f9044i;

    /* renamed from: j  reason: collision with root package name */
    public String f9045j;

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        G("channelGroupName", hashMap, this.f9044i);
        G("channelGroupKey", hashMap, this.f9045j);
        return hashMap;
    }

    @Override // g9.a
    public void Q(Context context) {
        if (this.f9014f.e(this.f9044i).booleanValue()) {
            throw b9.b.e().c("NotificationChannelGroupModel", "INVALID_ARGUMENTS", "Channel group name cannot be null or empty", "arguments.invalid.channelGroup.name");
        }
        if (this.f9014f.e(this.f9045j).booleanValue()) {
            throw b9.b.e().c("NotificationChannelGroupModel", "INVALID_ARGUMENTS", "Channel group key cannot be null or empty", "arguments.invalid.channelGroup.key");
        }
    }

    @Override // g9.a
    /* renamed from: R */
    public e c(String str) {
        return (e) super.M(str);
    }

    @Override // g9.a
    /* renamed from: S */
    public e d(Map<String, Object> map) {
        this.f9044i = j(map, "channelGroupName", String.class, null);
        this.f9045j = j(map, "channelGroupKey", String.class, null);
        return this;
    }
}
