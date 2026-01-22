package m6;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import h8.n;
import h8.o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import o7.e;
import o7.g;
import p7.v;
import w7.j;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f11781a;

    /* renamed from: b  reason: collision with root package name */
    private Activity f11782b;

    /* renamed from: c  reason: collision with root package name */
    private final dev.fluttercommunity.plus.share.a f11783c;

    /* renamed from: d  reason: collision with root package name */
    private final e f11784d;

    /* renamed from: e  reason: collision with root package name */
    private final e f11785e;

    /* loaded from: classes.dex */
    static final class a extends l implements y7.a<Integer> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f11786e = new a();

        a() {
            super(0);
        }

        @Override // y7.a
        /* renamed from: a */
        public final Integer invoke() {
            return Integer.valueOf(Build.VERSION.SDK_INT >= 23 ? 33554432 : 0);
        }
    }

    /* loaded from: classes.dex */
    static final class b extends l implements y7.a<String> {
        b() {
            super(0);
        }

        @Override // y7.a
        /* renamed from: a */
        public final String invoke() {
            String packageName = c.this.e().getPackageName();
            return packageName + ".flutter.share_provider";
        }
    }

    public c(Context context, Activity activity, dev.fluttercommunity.plus.share.a manager) {
        e a10;
        e a11;
        k.e(context, "context");
        k.e(manager, "manager");
        this.f11781a = context;
        this.f11782b = activity;
        this.f11783c = manager;
        a10 = g.a(new b());
        this.f11784d = a10;
        a11 = g.a(a.f11786e);
        this.f11785e = a11;
    }

    private final void b() {
        File i10 = i();
        File[] listFiles = i10.listFiles();
        if (i10.exists()) {
            boolean z9 = true;
            if (listFiles != null) {
                if (!(listFiles.length == 0)) {
                    z9 = false;
                }
            }
            if (z9) {
                return;
            }
            k.b(listFiles);
            for (File file : listFiles) {
                file.delete();
            }
            i10.delete();
        }
    }

    private final File c(File file) {
        File i10 = i();
        if (!i10.exists()) {
            i10.mkdirs();
        }
        File file2 = new File(i10, file.getName());
        j.b(file, file2, true, 0, 4, null);
        return file2;
    }

    private final boolean d(File file) {
        boolean p10;
        try {
            String canonicalPath = file.getCanonicalPath();
            k.b(canonicalPath);
            String canonicalPath2 = i().getCanonicalPath();
            k.d(canonicalPath2, "getCanonicalPath(...)");
            p10 = n.p(canonicalPath, canonicalPath2, false, 2, null);
            return p10;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context e() {
        Activity activity = this.f11782b;
        if (activity != null) {
            k.b(activity);
            return activity;
        }
        return this.f11781a;
    }

    private final int f() {
        return ((Number) this.f11785e.getValue()).intValue();
    }

    private final String g(String str) {
        boolean s9;
        int B;
        if (str != null) {
            s9 = o.s(str, "/", false, 2, null);
            if (s9) {
                B = o.B(str, "/", 0, false, 6, null);
                String substring = str.substring(0, B);
                k.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                return substring;
            }
        }
        return "*";
    }

    private final String h() {
        return (String) this.f11784d.getValue();
    }

    private final File i() {
        return new File(e().getCacheDir(), "share_plus");
    }

    private final ArrayList<Uri> j(List<String> list) {
        ArrayList<Uri> arrayList = new ArrayList<>(list.size());
        for (String str : list) {
            File file = new File(str);
            if (d(file)) {
                String canonicalPath = i().getCanonicalPath();
                throw new IOException("Shared file can not be located in '" + canonicalPath + "'");
            }
            arrayList.add(androidx.core.content.g.getUriForFile(e(), h(), c(file)));
        }
        return arrayList;
    }

    private final String k(List<String> list) {
        Object p10;
        int e10;
        Object p11;
        boolean z9 = false;
        int i10 = 1;
        if (list != null && !list.isEmpty()) {
            z9 = true;
        }
        if (z9) {
            if (list.size() == 1) {
                p11 = v.p(list);
                return (String) p11;
            }
            p10 = v.p(list);
            String str = (String) p10;
            e10 = p7.n.e(list);
            if (1 <= e10) {
                while (true) {
                    if (!k.a(str, list.get(i10))) {
                        if (!k.a(g(str), g(list.get(i10)))) {
                            return "*/*";
                        }
                        str = g(list.get(i10)) + "/*";
                    }
                    if (i10 == e10) {
                        break;
                    }
                    i10++;
                }
            }
            return str;
        }
        return "*/*";
    }

    private final void o(Intent intent, boolean z9) {
        Activity activity = this.f11782b;
        if (activity == null) {
            intent.addFlags(268435456);
            if (z9) {
                this.f11783c.d();
            }
            this.f11781a.startActivity(intent);
            return;
        }
        k.b(activity);
        if (z9) {
            activity.startActivityForResult(intent, 22643);
        } else {
            activity.startActivity(intent);
        }
    }

    public final void l(Activity activity) {
        this.f11782b = activity;
    }

    public final void m(String text, String str, boolean z9) {
        k.e(text, "text");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", text);
        if (str != null) {
            intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str);
        }
        Intent createChooser = (!z9 || Build.VERSION.SDK_INT < 22) ? Intent.createChooser(intent, null) : Intent.createChooser(intent, null, PendingIntent.getBroadcast(this.f11781a, 0, new Intent(this.f11781a, SharePlusPendingIntent.class), 134217728 | f()).getIntentSender());
        k.b(createChooser);
        o(createChooser, z9);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(List<String> paths, List<String> list, String str, String str2, boolean z9) {
        String str3;
        Object p10;
        Object p11;
        boolean z10;
        boolean k10;
        k.e(paths, "paths");
        b();
        ArrayList<Uri> j10 = j(paths);
        Intent intent = new Intent();
        if (j10.isEmpty()) {
            if (str != null) {
                k10 = n.k(str);
                if (!k10) {
                    z10 = false;
                    if (!z10) {
                        m(str, str2, z9);
                        return;
                    }
                }
            }
            z10 = true;
            if (!z10) {
            }
        }
        if (j10.size() == 1) {
            if (list == null || list.isEmpty()) {
                str3 = "*/*";
            } else {
                p11 = v.p(list);
                str3 = (String) p11;
            }
            intent.setAction("android.intent.action.SEND");
            intent.setType(str3);
            p10 = v.p(j10);
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) p10);
        } else {
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            intent.setType(k(list));
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", j10);
        }
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        if (str2 != null) {
            intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str2);
        }
        intent.addFlags(1);
        Intent createChooser = (!z9 || Build.VERSION.SDK_INT < 22) ? Intent.createChooser(intent, null) : Intent.createChooser(intent, null, PendingIntent.getBroadcast(this.f11781a, 0, new Intent(this.f11781a, SharePlusPendingIntent.class), 134217728 | f()).getIntentSender());
        List<ResolveInfo> queryIntentActivities = e().getPackageManager().queryIntentActivities(createChooser, 65536);
        k.d(queryIntentActivities, "queryIntentActivities(...)");
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            String str4 = resolveInfo.activityInfo.packageName;
            for (Uri uri : j10) {
                e().grantUriPermission(str4, uri, 3);
            }
        }
        k.b(createChooser);
        o(createChooser, z9);
    }
}
