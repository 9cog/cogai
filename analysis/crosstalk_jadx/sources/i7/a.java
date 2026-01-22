package i7;

import android.annotation.TargetApi;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import e7.n;
import f7.k;
import f7.m;
import java.util.HashMap;
import java.util.Map;
import x6.a;
import y6.c;
/* loaded from: classes.dex */
public class a implements x6.a, y6.a, m, n.b {

    /* renamed from: e  reason: collision with root package name */
    private final n f9693e;

    /* renamed from: f  reason: collision with root package name */
    private final PackageManager f9694f;

    /* renamed from: g  reason: collision with root package name */
    private c f9695g;

    /* renamed from: h  reason: collision with root package name */
    private Map<String, ResolveInfo> f9696h;

    /* renamed from: i  reason: collision with root package name */
    private Map<Integer, k.d> f9697i = new HashMap();

    public a(n nVar) {
        this.f9693e = nVar;
        this.f9694f = nVar.f8490b;
        nVar.b(this);
    }

    private void c() {
        this.f9696h = new HashMap();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            return;
        }
        Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        for (ResolveInfo resolveInfo : i10 >= 33 ? this.f9694f.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : this.f9694f.queryIntentActivities(type, 0)) {
            String str = resolveInfo.activityInfo.name;
            resolveInfo.loadLabel(this.f9694f).toString();
            this.f9696h.put(str, resolveInfo);
        }
    }

    @Override // e7.n.b
    public void a(String str, String str2, boolean z9, k.d dVar) {
        if (this.f9695g == null) {
            dVar.error("error", "Plugin not bound to an Activity", null);
        } else if (Build.VERSION.SDK_INT < 23) {
            dVar.error("error", "Android version not supported", null);
        } else {
            Map<String, ResolveInfo> map = this.f9696h;
            if (map == null) {
                dVar.error("error", "Can not process text actions before calling queryTextActions", null);
                return;
            }
            ResolveInfo resolveInfo = map.get(str);
            if (resolveInfo == null) {
                dVar.error("error", "Text processing activity not found", null);
                return;
            }
            Integer valueOf = Integer.valueOf(dVar.hashCode());
            this.f9697i.put(valueOf, dVar);
            Intent intent = new Intent();
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent.setClassName(activityInfo.packageName, activityInfo.name);
            intent.setAction("android.intent.action.PROCESS_TEXT");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
            intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z9);
            this.f9695g.getActivity().startActivityForResult(intent, valueOf.intValue());
        }
    }

    @Override // e7.n.b
    public Map<String, String> b() {
        if (this.f9696h == null) {
            c();
        }
        HashMap hashMap = new HashMap();
        for (String str : this.f9696h.keySet()) {
            hashMap.put(str, this.f9696h.get(str).loadLabel(this.f9694f).toString());
        }
        return hashMap;
    }

    @Override // f7.m
    @TargetApi(23)
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        if (this.f9697i.containsKey(Integer.valueOf(i10))) {
            this.f9697i.remove(Integer.valueOf(i10)).success(i11 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
            return true;
        }
        return false;
    }

    @Override // y6.a
    public void onAttachedToActivity(c cVar) {
        this.f9695g = cVar;
        cVar.a(this);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        this.f9695g.b(this);
        this.f9695g = null;
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        this.f9695g.b(this);
        this.f9695g = null;
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(c cVar) {
        this.f9695g = cVar;
        cVar.a(this);
    }
}
