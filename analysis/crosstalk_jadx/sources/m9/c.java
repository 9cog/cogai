package m9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import me.leolin.shortcutbadger.impl.AdwHomeBadger;
import me.leolin.shortcutbadger.impl.ApexHomeBadger;
import me.leolin.shortcutbadger.impl.DefaultBadger;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import me.leolin.shortcutbadger.impl.NovaHomeBadger;
import me.leolin.shortcutbadger.impl.SonyHomeBadger;
import n9.d;
import n9.e;
import n9.f;
import n9.g;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final List<Class<? extends a>> f11814a;

    /* renamed from: b  reason: collision with root package name */
    private static final Object f11815b;

    /* renamed from: c  reason: collision with root package name */
    private static a f11816c;

    /* renamed from: d  reason: collision with root package name */
    private static ComponentName f11817d;

    static {
        LinkedList linkedList = new LinkedList();
        f11814a = linkedList;
        f11815b = new Object();
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(DefaultBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(n9.a.class);
        linkedList.add(n9.c.class);
        linkedList.add(d.class);
        linkedList.add(me.leolin.shortcutbadger.impl.a.class);
        linkedList.add(g.class);
        linkedList.add(e.class);
        linkedList.add(f.class);
        linkedList.add(n9.b.class);
    }

    public static boolean a(Context context, int i10) {
        try {
            b(context, i10);
            return true;
        } catch (b e10) {
            if (Log.isLoggable("ShortcutBadger", 3)) {
                Log.d("ShortcutBadger", "Unable to execute badge", e10);
                return false;
            }
            return false;
        }
    }

    public static void b(Context context, int i10) {
        if (f11816c == null && !c(context)) {
            throw new b("No default launcher available");
        }
        try {
            f11816c.b(context, f11817d, i10);
        } catch (Exception e10) {
            throw new b("Unable to execute badge", e10);
        }
    }

    private static boolean c(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            Log.e("ShortcutBadger", "Unable to find launch intent for package " + context.getPackageName());
            return false;
        }
        f11817d = launchIntentForPackage.getComponent();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 65536)) {
            String str = resolveInfo.activityInfo.packageName;
            Iterator<Class<? extends a>> it = f11814a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a aVar = null;
                try {
                    aVar = it.next().newInstance();
                } catch (Exception unused) {
                }
                if (aVar != null && aVar.a().contains(str)) {
                    f11816c = aVar;
                    break;
                }
            }
            if (f11816c != null) {
                break;
            }
        }
        if (f11816c == null) {
            String str2 = Build.MANUFACTURER;
            f11816c = str2.equalsIgnoreCase("ZUK") ? new g() : str2.equalsIgnoreCase("OPPO") ? new d() : str2.equalsIgnoreCase("VIVO") ? new e() : str2.equalsIgnoreCase("ZTE") ? new f() : new DefaultBadger();
            return true;
        }
        return true;
    }
}
