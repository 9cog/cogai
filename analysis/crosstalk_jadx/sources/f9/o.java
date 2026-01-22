package f9;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.c1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
/* loaded from: classes.dex */
public class o {

    /* renamed from: f  reason: collision with root package name */
    private static o f8905f;

    /* renamed from: b  reason: collision with root package name */
    private final k9.o f8907b;

    /* renamed from: a  reason: collision with root package name */
    private final String f8906a = "PermissionManager";

    /* renamed from: c  reason: collision with root package name */
    private final BlockingQueue<y8.a> f8908c = new LinkedBlockingDeque();

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f8909d = new a();

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f8910e = new b();

    /* loaded from: classes.dex */
    class a extends ArrayList<String> {
        a() {
            add(me.carda.awesome_notifications.core.enumerators.l.Sound.toString());
            add(me.carda.awesome_notifications.core.enumerators.l.CriticalAlert.toString());
            add(me.carda.awesome_notifications.core.enumerators.l.OverrideDnD.toString());
        }
    }

    /* loaded from: classes.dex */
    class b extends ArrayList<String> {
        b() {
            add(me.carda.awesome_notifications.core.enumerators.l.FullScreenIntent.toString());
            add(me.carda.awesome_notifications.core.enumerators.l.Provisional.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f8913a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8914b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f8915c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y8.d f8916d;

        c(Context context, String str, List list, y8.d dVar) {
            this.f8913a = context;
            this.f8914b = str;
            this.f8915c = list;
            this.f8916d = dVar;
        }

        @Override // y8.a
        public void a() {
            o.this.r(this.f8913a, this.f8914b, this.f8915c, this.f8916d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f8918a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8919b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f8920c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y8.d f8921d;

        d(Context context, String str, List list, y8.d dVar) {
            this.f8918a = context;
            this.f8919b = str;
            this.f8920c = list;
            this.f8921d = dVar;
        }

        @Override // y8.a
        public void a() {
            o.this.r(this.f8918a, this.f8919b, this.f8920c, this.f8921d);
        }
    }

    /* loaded from: classes.dex */
    class e implements y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y8.d f8923a;

        e(y8.d dVar) {
            this.f8923a = dVar;
        }

        @Override // y8.a
        public void a() {
            this.f8923a.a(new ArrayList());
        }
    }

    /* loaded from: classes.dex */
    class f implements y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y8.d f8925a;

        f(y8.d dVar) {
            this.f8925a = dVar;
        }

        @Override // y8.a
        public void a() {
            this.f8925a.a(new ArrayList());
        }
    }

    /* loaded from: classes.dex */
    class g implements y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y8.d f8927a;

        g(y8.d dVar) {
            this.f8927a = dVar;
        }

        @Override // y8.a
        public void a() {
            this.f8927a.a(new ArrayList());
        }
    }

    /* loaded from: classes.dex */
    class h implements y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y8.d f8929a;

        h(y8.d dVar) {
            this.f8929a = dVar;
        }

        @Override // y8.a
        public void a() {
            this.f8929a.a(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class i {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8931a;

        static {
            int[] iArr = new int[me.carda.awesome_notifications.core.enumerators.l.values().length];
            f8931a = iArr;
            try {
                iArr[me.carda.awesome_notifications.core.enumerators.l.PreciseAlarms.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.CriticalAlert.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Badge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.OverrideDnD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Sound.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.FullScreenIntent.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Alert.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Vibration.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Light.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Provisional.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8931a[me.carda.awesome_notifications.core.enumerators.l.Car.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private o(k9.o oVar) {
        this.f8907b = oVar;
    }

    private boolean B(Context context, Intent intent) {
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
            return true;
        }
        b9.b.e().h("PermissionManager", "PAGE_NOT_FOUND", "Activity permission action '" + intent.getAction() + "' not found!", "pageNotFound.permissionPage." + intent.getAction());
        return false;
    }

    private void C(Context context, String str, List<String> list) {
        g9.f g10;
        if (Build.VERSION.SDK_INT < 26 && (g10 = f9.e.h().g(context, str)) != null) {
            for (String str2 : list) {
                t(g10, (me.carda.awesome_notifications.core.enumerators.l) this.f8907b.b(me.carda.awesome_notifications.core.enumerators.l.class, str2), q(context, (me.carda.awesome_notifications.core.enumerators.l) this.f8907b.b(me.carda.awesome_notifications.core.enumerators.l.class, str2)));
            }
            try {
                f9.e h10 = f9.e.h();
                Boolean bool = Boolean.FALSE;
                h10.o(context, g10, bool, bool);
            } catch (b9.a e10) {
                e10.printStackTrace();
            }
        }
    }

    private void d() {
        y8.a aVar;
        if (this.f8908c.isEmpty()) {
            return;
        }
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("PermissionManager", "New permissions request found waiting for user response");
        }
        int i10 = 3;
        do {
            aVar = null;
            try {
                if (!this.f8908c.isEmpty()) {
                    aVar = this.f8908c.take();
                }
            } catch (InterruptedException unused) {
                i10--;
            }
            if (aVar != null) {
                aVar.a();
                i10 = 3;
            }
            if (i10 <= 0) {
                return;
            }
        } while (aVar != null);
    }

    public static o e() {
        if (f8905f == null) {
            f8905f = new o(k9.o.c());
        }
        return f8905f;
    }

    private String f(me.carda.awesome_notifications.core.enumerators.l lVar) {
        if (lVar == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                return "android.permission.POST_NOTIFICATIONS";
            }
            return null;
        }
        int i10 = i.f8931a[lVar.ordinal()];
        if (i10 == 1) {
            if (Build.VERSION.SDK_INT >= 31) {
                return "android.permission.SCHEDULE_EXACT_ALARM";
            }
            return null;
        } else if (i10 == 6 && Build.VERSION.SDK_INT >= 29) {
            return "android.permission.USE_FULL_SCREEN_INTENT";
        } else {
            return null;
        }
    }

    private boolean g(Context context) {
        Intent intent = new Intent();
        int i10 = Build.VERSION.SDK_INT;
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        if (i10 >= 26) {
            intent.putExtra("android.provider.extra.APP_PACKAGE", t8.a.K(context));
        } else {
            intent.putExtra("app_package", t8.a.K(context));
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        }
        intent.setFlags(268435456);
        return B(context, intent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
        if (r4.f8907b.e(r6).booleanValue() == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean h(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel d10 = f9.e.h().d(context, str);
            Intent putExtra = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", t8.a.K(context));
            if (d10 != null) {
                str = d10.getId();
            }
            putExtra.putExtra("android.provider.extra.CHANNEL_ID", str);
            putExtra.setFlags(268435456);
            if (B(context, putExtra)) {
                return true;
            }
        }
        return g(context);
    }

    private boolean i(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            intent.setFlags(268435456);
            if (B(context, intent)) {
                return true;
            }
        }
        return g(context);
    }

    private boolean j(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            Intent intent = new Intent();
            intent.setAction("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
            intent.putExtra("android.provider.extra.APP_PACKAGE", t8.a.K(context));
            intent.setData(Uri.parse("package:" + t8.a.K(context)));
            intent.setFlags(268435456);
            if (B(context, intent)) {
                return true;
            }
        }
        return g(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Context context, String str, List<String> list, y8.d dVar) {
        try {
            if (!list.isEmpty()) {
                if (!this.f8907b.e(str).booleanValue()) {
                    C(context, str, c(context, Build.VERSION.SDK_INT >= 26 ? str : null, list));
                }
                list.removeAll(c(context, str, list));
            }
        } catch (b9.a e10) {
            e10.printStackTrace();
        }
        dVar.a(list);
    }

    private void t(g9.f fVar, me.carda.awesome_notifications.core.enumerators.l lVar, boolean z9) {
        int i10 = i.f8931a[lVar.ordinal()];
        if (i10 == 2) {
            fVar.F = Boolean.valueOf(z9);
        } else if (i10 == 3) {
            fVar.f9049l = Boolean.valueOf(z9);
        } else if (i10 == 5) {
            fVar.f9052o = Boolean.valueOf(z9);
        } else if (i10 != 7) {
            if (i10 == 8) {
                fVar.f9055r = Boolean.valueOf(z9);
            } else if (i10 != 9) {
            } else {
                fVar.f9057t = Boolean.valueOf(z9);
            }
        } else {
            int ordinal = fVar.f9051n.ordinal();
            if (!z9) {
                if (ordinal >= me.carda.awesome_notifications.core.enumerators.i.High.ordinal()) {
                    fVar.f9051n = me.carda.awesome_notifications.core.enumerators.i.Default;
                    return;
                }
                return;
            }
            me.carda.awesome_notifications.core.enumerators.i iVar = me.carda.awesome_notifications.core.enumerators.i.High;
            if (ordinal < iVar.ordinal()) {
                fVar.f9051n = iVar;
            }
        }
    }

    private void u(Activity activity, Context context, String str, List<String> list, List<String> list2, y8.d dVar) {
        activity.requestPermissions((String[]) list2.toArray(new String[0]), 101);
        this.f8908c.add(new c(context, str, list, dVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w(Context context, String str, me.carda.awesome_notifications.core.enumerators.l lVar, List<String> list, y8.d dVar) {
        boolean j10;
        if (lVar != null) {
            switch (i.f8931a[lVar.ordinal()]) {
                case 1:
                    j10 = j(context);
                    break;
                case 2:
                case 3:
                case 5:
                case 7:
                case 8:
                case 9:
                    j10 = h(context, str);
                    break;
                case 4:
                    j10 = i(context);
                    break;
            }
            if (j10) {
                r(context, str, list, dVar);
                return;
            } else {
                this.f8908c.add(new d(context, str, list, dVar));
                return;
            }
        }
        j10 = g(context);
        if (j10) {
        }
    }

    public void A(Context context, y8.d dVar) {
        if (j(context)) {
            this.f8908c.add(new g(dVar));
        } else {
            dVar.a(new ArrayList());
        }
    }

    public Boolean b(Context context) {
        return Boolean.valueOf(c1.f(context).a());
    }

    public List<String> c(Context context, String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (b(context).booleanValue()) {
            for (String str2 : list) {
                me.carda.awesome_notifications.core.enumerators.l lVar = (me.carda.awesome_notifications.core.enumerators.l) this.f8907b.b(me.carda.awesome_notifications.core.enumerators.l.class, str2);
                if (lVar != null && q(context, lVar) && (str == null || p(context, str, lVar))) {
                    arrayList.add(str2);
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public boolean k(int i10, int i11, Intent intent) {
        if (i10 != 101) {
            return false;
        }
        d();
        return false;
    }

    public boolean l(int i10, String[] strArr, int[] iArr) {
        if (i10 != 101) {
            return false;
        }
        d();
        return true;
    }

    public boolean m(Context context) {
        int currentInterruptionFilter;
        NotificationManager f10 = f9.e.h().f(context);
        if (Build.VERSION.SDK_INT >= 23) {
            currentInterruptionFilter = f10.getCurrentInterruptionFilter();
            return currentInterruptionFilter != 3;
        }
        return true;
    }

    public boolean n(Context context) {
        boolean isNotificationPolicyAccessGranted;
        if (Build.VERSION.SDK_INT >= 23) {
            isNotificationPolicyAccessGranted = ((NotificationManager) context.getSystemService("notification")).isNotificationPolicyAccessGranted();
            return isNotificationPolicyAccessGranted;
        }
        return true;
    }

    public boolean o(Context context) {
        int importance;
        importance = ((NotificationManager) context.getSystemService("notification")).getImportance();
        return importance < 0 || importance >= 3;
    }

    public boolean p(Context context, String str, me.carda.awesome_notifications.core.enumerators.l lVar) {
        Boolean bool;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel d10 = f9.e.h().d(context, str);
            if (d10 == null) {
                b9.b e10 = b9.b.e();
                throw e10.c("PermissionManager", "INVALID_ARGUMENTS", "Channel " + str + " does not exist.", "arguments.invalid.channel.key");
            } else if (d10.getImportance() != 0) {
                int i10 = i.f8931a[lVar.ordinal()];
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 5) {
                            return d10.getImportance() >= 3 && d10.getSound() != null;
                        } else if (i10 == 7) {
                            return d10.getImportance() >= 4;
                        } else if (i10 == 8) {
                            return d10.getImportance() >= 3 && d10.shouldVibrate();
                        } else if (i10 != 9) {
                            return true;
                        } else {
                            return d10.shouldShowLights();
                        }
                    }
                    return d10.canShowBadge();
                }
                return d10.canBypassDnd();
            } else {
                return false;
            }
        }
        g9.f g10 = f9.e.h().g(context, str);
        if (g10 == null) {
            b9.b e11 = b9.b.e();
            throw e11.c("PermissionManager", "INVALID_ARGUMENTS", "Channel " + str + " does not exist.", "arguments.invalid.channel.key");
        } else if (g10.f9051n != me.carda.awesome_notifications.core.enumerators.i.None) {
            int i11 = i.f8931a[lVar.ordinal()];
            if (i11 == 2) {
                bool = g10.F;
            } else if (i11 == 3) {
                bool = g10.f9049l;
            } else if (i11 == 5) {
                return g10.f9051n.ordinal() >= me.carda.awesome_notifications.core.enumerators.i.Default.ordinal() && g10.f9052o.booleanValue();
            } else if (i11 == 7) {
                return g10.f9051n.ordinal() >= me.carda.awesome_notifications.core.enumerators.i.High.ordinal();
            } else if (i11 == 8) {
                return g10.f9051n.ordinal() >= me.carda.awesome_notifications.core.enumerators.i.Default.ordinal() && g10.f9055r.booleanValue();
            } else if (i11 != 9) {
                return true;
            } else {
                bool = g10.f9057t;
            }
            return bool.booleanValue();
        } else {
            return false;
        }
    }

    public boolean q(Context context, me.carda.awesome_notifications.core.enumerators.l lVar) {
        int i10 = i.f8931a[lVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    f9.b.c();
                    return f9.b.c().g(context);
                } else if (i10 != 4) {
                    if (i10 == 5 && Build.VERSION.SDK_INT >= 24) {
                        return o(context);
                    }
                    String f10 = f(lVar);
                    return f10 == null || androidx.core.content.a.a(context, f10) == 0;
                } else {
                    return n(context);
                }
            }
            return m(context);
        }
        return r.j(context);
    }

    public void s(Activity activity, Context context, String str, List<String> list, y8.d dVar) {
        boolean shouldShowRequestPermissionRationale;
        boolean shouldShowRequestPermissionRationale2;
        if (!list.isEmpty()) {
            if (!b(context).booleanValue()) {
                if (Build.VERSION.SDK_INT >= 33) {
                    String f10 = f(null);
                    shouldShowRequestPermissionRationale2 = activity.shouldShowRequestPermissionRationale(f10);
                    if (!shouldShowRequestPermissionRationale2) {
                        u(activity, context, str, list, Collections.singletonList(f10), dVar);
                        return;
                    }
                }
                w(context, str, null, list, dVar);
                return;
            }
            ArrayList arrayList = new ArrayList(list);
            arrayList.removeAll(c(context, str, arrayList));
            List<String> v9 = v(context, str, arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : v9) {
                me.carda.awesome_notifications.core.enumerators.l lVar = (me.carda.awesome_notifications.core.enumerators.l) this.f8907b.b(me.carda.awesome_notifications.core.enumerators.l.class, str2);
                String f11 = f(lVar);
                if (f11 != null && Build.VERSION.SDK_INT >= 23) {
                    if (activity != null) {
                        shouldShowRequestPermissionRationale = activity.shouldShowRequestPermissionRationale(f11);
                        if (shouldShowRequestPermissionRationale) {
                        }
                    }
                    arrayList2.add(f11);
                }
                w(context, str, lVar, arrayList, dVar);
                return;
            }
            if (activity != null && !arrayList2.isEmpty()) {
                u(activity, context, str, arrayList, arrayList2, dVar);
                return;
            }
        }
        r(context, str, list, dVar);
    }

    public List<String> v(Context context, String str, List<String> list) {
        if (b(context).booleanValue()) {
            if (Build.VERSION.SDK_INT >= 26) {
                list.removeAll(this.f8910e);
                list.removeAll(c(context, str, list));
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str2 : this.f8909d) {
                if (list.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            arrayList.removeAll(c(context, null, arrayList));
            return arrayList;
        }
        return list;
    }

    public void x(Context context, String str, y8.d dVar) {
        if (h(context, str)) {
            this.f8908c.add(new f(dVar));
        } else {
            dVar.a(new ArrayList());
        }
    }

    public void y(Context context, y8.d dVar) {
        if (i(context)) {
            this.f8908c.add(new h(dVar));
        } else {
            dVar.a(new ArrayList());
        }
    }

    public void z(Context context, y8.d dVar) {
        if (g(context)) {
            this.f8908c.add(new e(dVar));
        } else {
            dVar.a(new ArrayList());
        }
    }
}
