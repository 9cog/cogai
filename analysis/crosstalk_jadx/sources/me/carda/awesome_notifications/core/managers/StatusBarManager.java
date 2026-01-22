package me.carda.awesome_notifications.core.managers;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.core.app.c1;
import b9.b;
import g9.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k5.e;
import k9.o;
import me.carda.awesome_notifications.core.enumerators.j;
import z8.g;
/* loaded from: classes.dex */
public class StatusBarManager extends NotificationListenerService {

    /* renamed from: i  reason: collision with root package name */
    private static StatusBarManager f11828i;

    /* renamed from: e  reason: collision with root package name */
    private final o f11829e;

    /* renamed from: f  reason: collision with root package name */
    private final SharedPreferences f11830f;

    /* renamed from: g  reason: collision with root package name */
    public final Map<String, List<String>> f11831g;

    /* renamed from: h  reason: collision with root package name */
    public final Map<String, List<String>> f11832h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends r5.a<HashMap<String, List<String>>> {
        a() {
        }
    }

    public StatusBarManager() {
        o c10 = o.c();
        this.f11829e = c10;
        this.f11830f = getSharedPreferences(t8.a.K(this) + "." + c10.a("CancellationManager"), 0);
        this.f11831g = q("group");
        this.f11832h = q("channel");
    }

    private StatusBarManager(Context context, o oVar) {
        this.f11829e = oVar;
        this.f11830f = context.getSharedPreferences(t8.a.K(context) + "." + oVar.a("CancellationManager"), 0);
        this.f11831g = q("group");
        this.f11832h = q("channel");
    }

    private void A(SharedPreferences.Editor editor, String str, boolean z9) {
        editor.putBoolean("cl:" + str, z9);
    }

    private List<String> C(String str) {
        List<String> remove;
        List<String> list;
        if (this.f11829e.e(str).booleanValue() || (remove = this.f11832h.remove(str)) == null) {
            return null;
        }
        SharedPreferences.Editor edit = this.f11830f.edit();
        boolean z9 = false;
        for (String str2 : remove) {
            String j10 = j(str2);
            if (!j10.equals("") && (list = this.f11831g.get(j10)) != null) {
                z9 = true;
                list.remove(str2);
                if (list.isEmpty()) {
                    this.f11831g.remove(j10);
                } else {
                    this.f11831g.put(str, list);
                }
            }
            t(edit, str2);
        }
        F(edit, "channel", this.f11832h);
        if (z9) {
            F(edit, "group", this.f11831g);
        }
        edit.apply();
        return remove;
    }

    private void F(SharedPreferences.Editor editor, String str, Map<String, List<String>> map) {
        editor.putString(str, new e().q(map));
    }

    private List<Integer> a() {
        StatusBarNotification[] activeNotifications;
        activeNotifications = ((NotificationManager) getSystemService("notification")).getActiveNotifications();
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            arrayList.add(Integer.valueOf(statusBarNotification.getId()));
        }
        return arrayList;
    }

    private c1 g(Context context) {
        try {
            return c1.f(context);
        } catch (Exception e10) {
            throw b.e().d("CancellationManager", "MISSING_ARGUMENTS", "Notification Manager is not available", "arguments.required.notificationManager", e10);
        }
    }

    private String i(String str) {
        SharedPreferences sharedPreferences = this.f11830f;
        return sharedPreferences.getString("ic:" + str, "");
    }

    private String j(String str) {
        SharedPreferences sharedPreferences = this.f11830f;
        return sharedPreferences.getString("ig:" + str, "");
    }

    public static StatusBarManager k(Context context) {
        if (f11828i == null) {
            f11828i = new StatusBarManager(context, o.c());
        }
        return f11828i;
    }

    private boolean l(int i10) {
        StatusBarNotification[] activeNotifications;
        activeNotifications = ((NotificationManager) getSystemService("notification")).getActiveNotifications();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            if (statusBarNotification.getId() == i10) {
                return true;
            }
        }
        return false;
    }

    private NotificationManager m(Context context) {
        try {
            return (NotificationManager) context.getSystemService("notification");
        } catch (Exception e10) {
            throw b.e().d("CancellationManager", "MISSING_ARGUMENTS", "Notification Service is not available", "arguments.required.notificationService", e10);
        }
    }

    private boolean o(String str) {
        SharedPreferences sharedPreferences = this.f11830f;
        return sharedPreferences.getBoolean("cl:" + str, false);
    }

    private Map<String, List<String>> q(String str) {
        String string = this.f11830f.getString(str, null);
        return string == null ? new HashMap() : (Map) new e().h(string, new a().d());
    }

    private void r(l lVar, int i10) {
        String valueOf = String.valueOf(i10);
        String str = !this.f11829e.e(lVar.f9105k.f9079s).booleanValue() ? lVar.f9105k.f9079s : "";
        String str2 = !this.f11829e.e(lVar.f9105k.f9072l).booleanValue() ? lVar.f9105k.f9072l : "";
        SharedPreferences.Editor edit = this.f11830f.edit();
        if (!str2.equals("")) {
            s(edit, "channel", this.f11832h, str2, valueOf);
            y(edit, valueOf, str2);
        }
        if (!str.equals("")) {
            s(edit, "group", this.f11831g, str, valueOf);
            z(edit, valueOf, str);
        }
        A(edit, valueOf, lVar.f9105k.Y != j.Default);
        edit.apply();
    }

    private void s(SharedPreferences.Editor editor, String str, Map<String, List<String>> map, String str2, String str3) {
        List<String> list = map.get(str2);
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains(str3)) {
            list.add(str3);
        }
        map.put(str2, list);
        F(editor, str, map);
    }

    private void t(SharedPreferences.Editor editor, String str) {
        u(editor, str);
        v(editor, str);
        w(editor, str);
    }

    private void u(SharedPreferences.Editor editor, String str) {
        editor.remove("ic:" + str);
    }

    private void v(SharedPreferences.Editor editor, String str) {
        editor.remove("ig:" + str);
    }

    private void w(SharedPreferences.Editor editor, String str) {
        editor.remove("cl:" + str);
    }

    private void x() {
        this.f11830f.edit().clear().apply();
        this.f11831g.clear();
        this.f11832h.clear();
    }

    private void y(SharedPreferences.Editor editor, String str, String str2) {
        try {
            editor.putString("ic:" + str, str2);
        } catch (Exception e10) {
            throw b.e().d("CancellationManager", "MISSING_ARGUMENTS", "Shared preferences is not available", "arguments.required.sharedPreferences", e10);
        }
    }

    private void z(SharedPreferences.Editor editor, String str, String str2) {
        editor.putString("ig:" + str, str2);
    }

    public void B(Context context, l lVar, Notification notification) {
        r(lVar, lVar.f9105k.f9071k.intValue());
        if (Build.VERSION.SDK_INT >= 26) {
            m(context).notify(lVar.f9105k.f9071k.intValue(), notification);
        } else {
            g(context).i(String.valueOf(lVar.f9105k.f9071k), lVar.f9105k.f9071k.intValue(), notification);
        }
    }

    public List<String> D(String str) {
        List<String> remove;
        List<String> list;
        if (this.f11829e.e(str).booleanValue() || (remove = this.f11831g.remove(str)) == null) {
            return null;
        }
        SharedPreferences.Editor edit = this.f11830f.edit();
        boolean z9 = false;
        for (String str2 : remove) {
            String i10 = i(str2);
            if (!i10.equals("") && (list = this.f11832h.get(i10)) != null) {
                z9 = true;
                list.remove(str2);
                if (list.isEmpty()) {
                    this.f11832h.remove(i10);
                } else {
                    this.f11832h.put(i10, list);
                }
            }
            t(edit, str2);
        }
        F(edit, "group", this.f11831g);
        if (z9) {
            F(edit, "channel", this.f11832h);
        }
        edit.apply();
        return remove;
    }

    public void E(Context context, int i10) {
        List<String> list;
        List<String> list2;
        SharedPreferences.Editor edit = this.f11830f.edit();
        String valueOf = String.valueOf(i10);
        String j10 = j(valueOf);
        if (!j10.equals("") && (list2 = this.f11831g.get(j10)) != null && list2.remove(valueOf)) {
            if (list2.isEmpty()) {
                this.f11831g.remove(j10);
            } else {
                this.f11831g.put(j10, list2);
            }
            F(edit, "group", this.f11831g);
            if (Build.VERSION.SDK_INT >= 24 && !o(j10) && list2.size() == 1) {
                d(context, Integer.valueOf(Integer.parseInt(list2.get(0))));
            }
        }
        String i11 = i(valueOf);
        if (!i11.equals("") && (list = this.f11832h.get(i11)) != null) {
            list.remove(valueOf);
            if (list.isEmpty()) {
                this.f11832h.remove(i11);
            } else {
                this.f11832h.put(i11, list);
            }
            F(edit, "channel", this.f11832h);
        }
        t(edit, valueOf);
        edit.apply();
    }

    public void b(Context context) {
        if (Build.VERSION.SDK_INT < 31) {
            context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
    }

    public void c(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            g(context).d();
        } else {
            ((NotificationManager) context.getSystemService("notification")).cancelAll();
        }
        x();
    }

    public void d(Context context, Integer num) {
        String num2 = num.toString();
        int parseInt = Integer.parseInt(num2);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager m10 = m(context);
            m10.cancel(num2, parseInt);
            m10.cancel(parseInt);
            String j10 = j(num2);
            if (!j10.equals("")) {
                try {
                    f(context, j10);
                } catch (b9.a unused) {
                }
            }
        } else {
            c1 g10 = g(context);
            g10.c(num2, parseInt);
            g10.b(parseInt);
        }
        E(context, num.intValue());
    }

    public boolean e(Context context, String str) {
        List<String> C = C(str);
        if (C != null) {
            for (String str2 : C) {
                d(context, Integer.valueOf(Integer.parseInt(str2)));
            }
        }
        return C != null;
    }

    public boolean f(Context context, String str) {
        List<String> D = D(str);
        if (D != null) {
            for (String str2 : D) {
                d(context, Integer.valueOf(Integer.parseInt(str2)));
            }
        }
        return D != null;
    }

    public Collection<Integer> h() {
        List<Integer> a10;
        return (Build.VERSION.SDK_INT < 23 || (a10 = a()) == null) ? g.n(this).h(this, "activeNotificationIds").values() : a10;
    }

    public boolean n(String str) {
        if (this.f11829e.e(str).booleanValue()) {
            return false;
        }
        List<String> list = this.f11831g.get(str);
        return list == null || list.size() == 0;
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification statusBarNotification) {
        g n10 = g.n(this);
        int i10 = statusBarNotification.getNotification().extras.getInt("id");
        n10.K(this, "activeNotificationIds", Integer.toString(i10), i10);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        g.n(this).G(this, "activeNotificationIds", Integer.toString(statusBarNotification.getNotification().extras.getInt("id")));
    }

    public boolean p(int i10) {
        return Build.VERSION.SDK_INT >= 23 ? l(i10) : g.n(this).p(this, "activeNotificationIds", Integer.toString(i10), -1) >= 0;
    }
}
