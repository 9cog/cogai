package com.google.android.apps.miphone.aiai.echo.settings.ui.legacy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.os.Parcelable;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.AttributeSet;
import androidx.preference.DialogPreference;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class BlockedAppMultiSelectListPreference extends DialogPreference {
    private final LauncherApps C;
    public Set f;
    public final List g;
    private final UserManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockedAppMultiSelectListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ogo.e(context, "context");
        ogo.e(attributeSet, "attributeSet");
        Object systemService = context.getSystemService("user");
        ogo.c(systemService, "null cannot be cast to non-null type android.os.UserManager");
        UserManager userManager = (UserManager) systemService;
        this.h = userManager;
        Object systemService2 = context.getSystemService("launcherapps");
        ogo.c(systemService2, "null cannot be cast to non-null type android.content.pm.LauncherApps");
        this.C = (LauncherApps) systemService2;
        L(context.getResources().getString(R.string.echo_pref_blocked_apps_title));
        this.f = ode.a;
        List<UserHandle> userProfiles = userManager.getUserProfiles();
        ogo.d(userProfiles, "getUserProfiles(...)");
        ArrayList arrayList = new ArrayList();
        for (UserHandle userHandle : userProfiles) {
            List<LauncherActivityInfo> activityList = this.C.getActivityList(null, userHandle);
            ogo.d(activityList, "getActivityList(...)");
            ArrayList arrayList2 = new ArrayList(obr.aC(activityList));
            for (LauncherActivityInfo launcherActivityInfo : activityList) {
                ApplicationInfo applicationInfo = launcherActivityInfo.getApplicationInfo();
                CharSequence applicationLabel = context.getPackageManager().getApplicationLabel(applicationInfo);
                ogo.d(applicationLabel, "getApplicationLabel(...)");
                String str = applicationInfo.packageName;
                ogo.d(str, "packageName");
                String str2 = applicationInfo.className;
                if (str2 == null) {
                    str2 = "";
                }
                fip fipVar = new fip(applicationLabel, str, str2, userHandle.getIdentifier(), launcherActivityInfo.getBadgedIcon(0), false);
                fipVar.f = this.f.contains(fipVar);
                arrayList2.add(fipVar);
            }
            obr.aA(arrayList, arrayList2);
        }
        this.g = obr.au(obr.ak(arrayList));
    }

    @Override // androidx.preference.DialogPreference
    public final int c() {
        return R.layout.blocked_apps_dialog;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final void h(Parcelable parcelable) {
        Set<String> set;
        Integer l;
        super.h(parcelable);
        wr ab = ab();
        if (ab == null || (set = ab.e(this.q, ode.a)) == null) {
            set = ode.a;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            ogo.b(str);
            List O = ogy.O(str, new String[]{"/#"});
            fip fipVar = null;
            if (O.size() == 3 && (l = ogy.l((String) O.get(2))) != null) {
                ewi ewiVar = new ewi(evx.b, (String) O.get(0), (String) O.get(1), l.intValue(), null, 0.0f, 48);
                fipVar = new fip("", ewiVar.b, ewiVar.c, ewiVar.d, null, true);
            }
            if (fipVar != null) {
                arrayList.add(fipVar);
            }
        }
        this.f = obr.ax(arrayList);
        j();
    }

    public final void j() {
        n(this.i.getResources().getQuantityString(R.plurals.echo_pref_blocked_apps_subtitle, this.f.size(), Integer.valueOf(this.f.size())));
        for (fip fipVar : this.g) {
            fipVar.f = this.f.contains(fipVar);
        }
        List list = this.g;
        final oft[] oftVarArr = {fiu.b, fiu.a, fiu.c};
        obr.W(list, new Comparator() { // from class: odz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                for (int i = 0; i < 3; i++) {
                    oft oftVar = oftVarArr[i];
                    int n = obr.n((Comparable) oftVar.a(obj), (Comparable) oftVar.a(obj2));
                    if (n != 0) {
                        return n;
                    }
                }
                return 0;
            }
        });
    }
}
