package defpackage;

import android.app.admin.DevicePolicyManager;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fjp  reason: default package */
/* loaded from: classes.dex */
public final class fjp {
    public final UserManager a;
    public final LauncherApps b;
    public final hdy c;
    public final AppWidgetManager d;
    public UserHandle e;
    private final Context f;
    private Map g;
    private final int h;
    private final boolean i;
    private UserHandle j;

    public fjp(UserManager userManager, LauncherApps launcherApps, Context context, hdy hdyVar) {
        ogo.e(context, "context");
        ogo.e(hdyVar, "appPredictionConfigReader");
        this.a = userManager;
        this.b = launcherApps;
        this.f = context;
        this.c = hdyVar;
        this.g = new LinkedHashMap();
        int identifier = Process.myUserHandle().getIdentifier();
        this.h = identifier;
        this.i = userManager.isSystemUser();
        this.d = AppWidgetManager.getInstance(context);
        Object systemService = context.getSystemService("device_policy");
        if (systemService instanceof DevicePolicyManager) {
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
        }
        this.e = fha.l(userManager);
        this.j = fha.k(userManager);
        this.g.put(Integer.valueOf(identifier), Process.myUserHandle());
    }

    public final UserHandle a(int i) {
        if (!this.g.containsKey(Integer.valueOf(i))) {
            List<UserHandle> userProfiles = this.a.getUserProfiles();
            ogo.d(userProfiles, "getUserProfiles(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(userProfiles)), 16));
            for (Object obj : userProfiles) {
                linkedHashMap.put(Integer.valueOf(((UserHandle) obj).getIdentifier()), obj);
            }
            this.g = obr.H(linkedHashMap);
        }
        return (UserHandle) this.g.get(Integer.valueOf(i));
    }

    public final UserHandle b() {
        if (this.j == null) {
            this.j = fha.k(this.a);
        }
        return this.j;
    }

    public final ewi c(String str, int i, float f) {
        ogo.e(str, "packageName");
        UserHandle a = a(i);
        if (a != null && e(i)) {
            List<LauncherActivityInfo> activityList = this.b.getActivityList(str, a);
            if (!activityList.isEmpty()) {
                evx evxVar = evx.b;
                String className = activityList.get(0).getComponentName().getClassName();
                ogo.d(className, "getClassName(...)");
                return new ewi(evxVar, str, className, i, null, f, 16);
            }
            return null;
        }
        return null;
    }

    public final List d(String str, int i) {
        UserHandle a = a(i);
        if (a != null && e(i)) {
            List<AppWidgetProviderInfo> installedProvidersForPackage = this.d.getInstalledProvidersForPackage(str, a);
            ogo.d(installedProvidersForPackage, "getInstalledProvidersForPackage(...)");
            return installedProvidersForPackage;
        }
        return odc.a;
    }

    public final boolean e(int i) {
        if (!this.i && this.h != i) {
            return false;
        }
        return true;
    }
}
