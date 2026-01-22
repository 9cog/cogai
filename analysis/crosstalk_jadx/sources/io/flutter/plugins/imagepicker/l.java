package io.flutter.plugins.imagepicker;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import f.h;
import g.d;
import io.flutter.plugins.imagepicker.c;
import io.flutter.plugins.imagepicker.l;
import io.flutter.plugins.imagepicker.q;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public class l implements f7.m, f7.p {

    /* renamed from: e  reason: collision with root package name */
    final String f10289e;

    /* renamed from: f  reason: collision with root package name */
    private final Activity f10290f;

    /* renamed from: g  reason: collision with root package name */
    private final p f10291g;

    /* renamed from: h  reason: collision with root package name */
    private final io.flutter.plugins.imagepicker.c f10292h;

    /* renamed from: i  reason: collision with root package name */
    private final h f10293i;

    /* renamed from: j  reason: collision with root package name */
    private final d f10294j;

    /* renamed from: k  reason: collision with root package name */
    private final io.flutter.plugins.imagepicker.b f10295k;

    /* renamed from: l  reason: collision with root package name */
    private final ExecutorService f10296l;

    /* renamed from: m  reason: collision with root package name */
    private c f10297m;

    /* renamed from: n  reason: collision with root package name */
    private Uri f10298n;

    /* renamed from: o  reason: collision with root package name */
    private g f10299o;

    /* renamed from: p  reason: collision with root package name */
    private final Object f10300p;

    /* loaded from: classes.dex */
    class a implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f10301a;

        a(Activity activity) {
            this.f10301a = activity;
        }

        @Override // io.flutter.plugins.imagepicker.l.h
        public void a(String str, int i10) {
            androidx.core.app.b.u(this.f10301a, new String[]{str}, i10);
        }

        @Override // io.flutter.plugins.imagepicker.l.h
        public boolean b(String str) {
            return androidx.core.content.a.a(this.f10301a, str) == 0;
        }

        @Override // io.flutter.plugins.imagepicker.l.h
        public boolean c() {
            return o.e(this.f10301a);
        }
    }

    /* loaded from: classes.dex */
    class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f10302a;

        b(Activity activity) {
            this.f10302a = activity;
        }

        @Override // io.flutter.plugins.imagepicker.l.d
        public Uri a(String str, File file) {
            return androidx.core.content.g.getUriForFile(this.f10302a, str, file);
        }

        @Override // io.flutter.plugins.imagepicker.l.d
        public void b(Uri uri, final f fVar) {
            Activity activity = this.f10302a;
            String[] strArr = new String[1];
            strArr[0] = uri != null ? uri.getPath() : "";
            MediaScannerConnection.scanFile(activity, strArr, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: io.flutter.plugins.imagepicker.m
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str, Uri uri2) {
                    l.f.this.a(str);
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        REAR,
        FRONT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d {
        Uri a(String str, File file);

        void b(Uri uri, f fVar);
    }

    /* loaded from: classes.dex */
    public class e {

        /* renamed from: a  reason: collision with root package name */
        final String f10303a;

        /* renamed from: b  reason: collision with root package name */
        final String f10304b;

        public e(String str, String str2) {
            this.f10303a = str;
            this.f10304b = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface f {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public final q.h f10306a;

        /* renamed from: b  reason: collision with root package name */
        public final q.n f10307b;

        /* renamed from: c  reason: collision with root package name */
        public final q.j<List<String>> f10308c;

        g(q.h hVar, q.n nVar, q.j<List<String>> jVar) {
            this.f10306a = hVar;
            this.f10307b = nVar;
            this.f10308c = jVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface h {
        void a(String str, int i10);

        boolean b(String str);

        boolean c();
    }

    public l(Activity activity, p pVar, io.flutter.plugins.imagepicker.c cVar) {
        this(activity, pVar, null, null, null, cVar, new a(activity), new b(activity), new io.flutter.plugins.imagepicker.b(), Executors.newSingleThreadExecutor());
    }

    l(Activity activity, p pVar, q.h hVar, q.n nVar, q.j<List<String>> jVar, io.flutter.plugins.imagepicker.c cVar, h hVar2, d dVar, io.flutter.plugins.imagepicker.b bVar, ExecutorService executorService) {
        this.f10300p = new Object();
        this.f10290f = activity;
        this.f10291g = pVar;
        this.f10289e = activity.getPackageName() + ".flutter.image_provider";
        if (jVar != null) {
            this.f10299o = new g(hVar, nVar, jVar);
        }
        this.f10293i = hVar2;
        this.f10294j = dVar;
        this.f10295k = bVar;
        this.f10292h = cVar;
        this.f10296l = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void G(int i10, Intent intent) {
        if (i10 != -1 || intent == null) {
            s(null);
            return;
        }
        ArrayList<e> t9 = t(intent, false);
        if (t9 == null) {
            q("missing_valid_image_uri", "Cannot find at least one of the selected images.");
        } else {
            D(t9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void J(int i10, Intent intent) {
        if (i10 != -1 || intent == null) {
            s(null);
            return;
        }
        ArrayList<e> t9 = t(intent, false);
        if (t9 == null || t9.size() < 1) {
            q("no_valid_video_uri", "Cannot find the selected video.");
        } else {
            s(t9.get(0).f10303a);
        }
    }

    private void D(ArrayList<e> arrayList) {
        q.h hVar;
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            hVar = gVar != null ? gVar.f10306a : null;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        int i10 = 0;
        if (hVar != null) {
            while (i10 < arrayList.size()) {
                e eVar = arrayList.get(i10);
                String str = eVar.f10303a;
                String str2 = eVar.f10304b;
                if (str2 == null || !str2.startsWith("video/")) {
                    str = u(eVar.f10303a, hVar);
                }
                arrayList2.add(str);
                i10++;
            }
        } else {
            while (i10 < arrayList.size()) {
                arrayList2.add(arrayList.get(i10).f10303a);
                i10++;
            }
        }
        r(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(String str) {
        C(str, true);
    }

    private void L(Boolean bool, int i10) {
        Intent intent;
        if (bool.booleanValue()) {
            intent = new g.c(i10).a(this.f10290f, new h.a().b(d.c.f8944a).a());
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        this.f10290f.startActivityForResult(intent, 2346);
    }

    private void M(Boolean bool) {
        Intent intent;
        if (bool.booleanValue()) {
            intent = new g.d().a(this.f10290f, new h.a().b(d.c.f8944a).a());
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
        }
        this.f10290f.startActivityForResult(intent, 2342);
    }

    private void N(q.e eVar) {
        Intent intent;
        if (eVar.d().booleanValue()) {
            intent = eVar.b().booleanValue() ? new g.c(o.a(eVar)).a(this.f10290f, new h.a().b(d.b.f8943a).a()) : new g.d().a(this.f10290f, new h.a().b(d.b.f8943a).a());
        } else {
            Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
            intent2.setType("*/*");
            intent2.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", eVar.b());
            intent = intent2;
        }
        this.f10290f.startActivityForResult(intent, 2347);
    }

    private void O(Boolean bool) {
        Intent intent;
        if (bool.booleanValue()) {
            intent = new g.d().a(this.f10290f, new h.a().b(d.e.f8946a).a());
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("video/*");
        }
        this.f10290f.startActivityForResult(intent, 2352);
    }

    private void P() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.f10297m == c.FRONT) {
            Z(intent);
        }
        File n10 = n();
        this.f10298n = Uri.parse("file:" + n10.getAbsolutePath());
        Uri a10 = this.f10294j.a(this.f10289e, n10);
        intent.putExtra("output", a10);
        v(intent, a10);
        try {
            try {
                this.f10290f.startActivityForResult(intent, 2343);
            } catch (ActivityNotFoundException unused) {
                n10.delete();
                q("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (SecurityException e10) {
            e10.printStackTrace();
            q("no_available_camera", "No cameras available for taking pictures.");
        }
    }

    private void Q() {
        q.n nVar;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            nVar = gVar != null ? gVar.f10307b : null;
        }
        if (nVar != null && nVar.b() != null) {
            intent.putExtra("android.intent.extra.durationLimit", nVar.b().intValue());
        }
        if (this.f10297m == c.FRONT) {
            Z(intent);
        }
        File o10 = o();
        this.f10298n = Uri.parse("file:" + o10.getAbsolutePath());
        Uri a10 = this.f10294j.a(this.f10289e, o10);
        intent.putExtra("output", a10);
        v(intent, a10);
        try {
            try {
                this.f10290f.startActivityForResult(intent, 2353);
            } catch (ActivityNotFoundException unused) {
                o10.delete();
                q("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (SecurityException e10) {
            e10.printStackTrace();
            q("no_available_camera", "No cameras available for taking pictures.");
        }
    }

    private boolean R() {
        h hVar = this.f10293i;
        if (hVar == null) {
            return false;
        }
        return hVar.c();
    }

    private static List<ResolveInfo> S(PackageManager packageManager, Intent intent) {
        return packageManager.queryIntentActivities(intent, 65536);
    }

    private boolean W(q.h hVar, q.n nVar, q.j<List<String>> jVar) {
        synchronized (this.f10300p) {
            if (this.f10299o != null) {
                return false;
            }
            this.f10299o = new g(hVar, nVar, jVar);
            this.f10292h.a();
            return true;
        }
    }

    private void Z(Intent intent) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 22) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            return;
        }
        intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
        if (i10 >= 26) {
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
    }

    private File m(String str) {
        String uuid = UUID.randomUUID().toString();
        File cacheDir = this.f10290f.getCacheDir();
        try {
            cacheDir.mkdirs();
            return File.createTempFile(uuid, str, cacheDir);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    private File n() {
        return m(".jpg");
    }

    private File o() {
        return m(".mp4");
    }

    private void p(q.j<List<String>> jVar) {
        jVar.a(new q.d("already_active", "Image picker is already active", null));
    }

    private void q(String str, String str2) {
        q.j<List<String>> jVar;
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            jVar = gVar != null ? gVar.f10308c : null;
            this.f10299o = null;
        }
        if (jVar == null) {
            this.f10292h.f(null, str, str2);
        } else {
            jVar.a(new q.d(str, str2, null));
        }
    }

    private void r(ArrayList<String> arrayList) {
        q.j<List<String>> jVar;
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            jVar = gVar != null ? gVar.f10308c : null;
            this.f10299o = null;
        }
        if (jVar == null) {
            this.f10292h.f(arrayList, null, null);
        } else {
            jVar.success(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(String str) {
        q.j<List<String>> jVar;
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            jVar = gVar != null ? gVar.f10308c : null;
            this.f10299o = null;
        }
        if (jVar != null) {
            jVar.success(arrayList);
        } else if (arrayList.isEmpty()) {
        } else {
            this.f10292h.f(arrayList, null, null);
        }
    }

    private ArrayList<e> t(Intent intent, boolean z9) {
        String e10;
        ArrayList<e> arrayList = new ArrayList<>();
        Uri data = intent.getData();
        if (data != null) {
            String e11 = this.f10295k.e(this.f10290f, data);
            if (e11 == null) {
                return null;
            }
            arrayList.add(new e(e11, null));
        } else if (intent.getClipData() == null) {
            return null;
        } else {
            for (int i10 = 0; i10 < intent.getClipData().getItemCount(); i10++) {
                Uri uri = intent.getClipData().getItemAt(i10).getUri();
                if (uri == null || (e10 = this.f10295k.e(this.f10290f, uri)) == null) {
                    return null;
                }
                arrayList.add(new e(e10, z9 ? this.f10290f.getContentResolver().getType(uri) : null));
            }
        }
        return arrayList;
    }

    private String u(String str, q.h hVar) {
        return this.f10291g.j(str, hVar.c(), hVar.b(), hVar.d().intValue());
    }

    private void v(Intent intent, Uri uri) {
        PackageManager packageManager = this.f10290f.getPackageManager();
        for (ResolveInfo resolveInfo : Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)) : S(packageManager, intent)) {
            this.f10290f.grantUriPermission(resolveInfo.activityInfo.packageName, uri, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void H(int i10) {
        if (i10 != -1) {
            s(null);
            return;
        }
        Uri uri = this.f10298n;
        d dVar = this.f10294j;
        if (uri == null) {
            uri = Uri.parse(this.f10292h.c());
        }
        dVar.b(uri, new f() { // from class: io.flutter.plugins.imagepicker.j
            @Override // io.flutter.plugins.imagepicker.l.f
            public final void a(String str) {
                l.this.E(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void K(int i10) {
        if (i10 != -1) {
            s(null);
            return;
        }
        Uri uri = this.f10298n;
        d dVar = this.f10294j;
        if (uri == null) {
            uri = Uri.parse(this.f10292h.c());
        }
        dVar.b(uri, new f() { // from class: io.flutter.plugins.imagepicker.k
            @Override // io.flutter.plugins.imagepicker.l.f
            public final void a(String str) {
                l.this.s(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void F(int i10, Intent intent) {
        if (i10 != -1 || intent == null) {
            s(null);
            return;
        }
        ArrayList<e> t9 = t(intent, false);
        if (t9 == null) {
            q("no_valid_image_uri", "Cannot find the selected image.");
        } else {
            D(t9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public void I(int i10, Intent intent) {
        if (i10 != -1 || intent == null) {
            s(null);
            return;
        }
        ArrayList<e> t9 = t(intent, true);
        if (t9 == null) {
            q("no_valid_media_uri", "Cannot find the selected media.");
        } else {
            D(t9);
        }
    }

    void C(String str, boolean z9) {
        q.h hVar;
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            hVar = gVar != null ? gVar.f10306a : null;
        }
        if (hVar == null) {
            s(str);
            return;
        }
        String u9 = u(str, hVar);
        if (u9 != null && !u9.equals(str) && z9) {
            new File(str).delete();
        }
        s(u9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q.b T() {
        Map<String, Object> b10 = this.f10292h.b();
        if (b10.isEmpty()) {
            return null;
        }
        q.b.a aVar = new q.b.a();
        q.c cVar = (q.c) b10.get("type");
        if (cVar != null) {
            aVar.d(cVar);
        }
        aVar.b((q.a) b10.get("error"));
        ArrayList arrayList = (ArrayList) b10.get("pathList");
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Double d10 = (Double) b10.get("maxWidth");
                Double d11 = (Double) b10.get("maxHeight");
                Integer num = (Integer) b10.get("imageQuality");
                arrayList2.add(this.f10291g.j(str, d10, d11, num == null ? 100 : num.intValue()));
            }
            aVar.c(arrayList2);
        }
        this.f10292h.a();
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U() {
        synchronized (this.f10300p) {
            g gVar = this.f10299o;
            if (gVar == null) {
                return;
            }
            q.h hVar = gVar.f10306a;
            this.f10292h.g(hVar != null ? c.b.IMAGE : c.b.VIDEO);
            if (hVar != null) {
                this.f10292h.d(hVar);
            }
            Uri uri = this.f10298n;
            if (uri != null) {
                this.f10292h.e(uri);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(c cVar) {
        this.f10297m = cVar;
    }

    public void X(q.h hVar, q.j<List<String>> jVar) {
        if (!W(hVar, null, jVar)) {
            p(jVar);
        } else if (!R() || this.f10293i.b("android.permission.CAMERA")) {
            P();
        } else {
            this.f10293i.a("android.permission.CAMERA", 2345);
        }
    }

    public void Y(q.n nVar, q.j<List<String>> jVar) {
        if (!W(null, nVar, jVar)) {
            p(jVar);
        } else if (!R() || this.f10293i.b("android.permission.CAMERA")) {
            Q();
        } else {
            this.f10293i.a("android.permission.CAMERA", 2355);
        }
    }

    public void i(q.h hVar, boolean z9, q.j<List<String>> jVar) {
        if (W(hVar, null, jVar)) {
            M(Boolean.valueOf(z9));
        } else {
            p(jVar);
        }
    }

    public void j(q.i iVar, q.e eVar, q.j<List<String>> jVar) {
        if (W(iVar.b(), null, jVar)) {
            N(eVar);
        } else {
            p(jVar);
        }
    }

    public void k(q.h hVar, boolean z9, int i10, q.j<List<String>> jVar) {
        if (W(hVar, null, jVar)) {
            L(Boolean.valueOf(z9), i10);
        } else {
            p(jVar);
        }
    }

    public void l(q.n nVar, boolean z9, q.j<List<String>> jVar) {
        if (W(null, nVar, jVar)) {
            O(Boolean.valueOf(z9));
        } else {
            p(jVar);
        }
    }

    @Override // f7.m
    public boolean onActivityResult(int i10, final int i11, final Intent intent) {
        Runnable runnable;
        if (i10 == 2342) {
            runnable = new Runnable() { // from class: io.flutter.plugins.imagepicker.d
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.F(i11, intent);
                }
            };
        } else if (i10 == 2343) {
            runnable = new Runnable() { // from class: io.flutter.plugins.imagepicker.f
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.H(i11);
                }
            };
        } else if (i10 == 2346) {
            runnable = new Runnable() { // from class: io.flutter.plugins.imagepicker.e
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.G(i11, intent);
                }
            };
        } else if (i10 == 2347) {
            runnable = new Runnable() { // from class: io.flutter.plugins.imagepicker.g
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.I(i11, intent);
                }
            };
        } else if (i10 == 2352) {
            runnable = new Runnable() { // from class: io.flutter.plugins.imagepicker.h
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.J(i11, intent);
                }
            };
        } else if (i10 != 2353) {
            return false;
        } else {
            runnable = new Runnable() { // from class: io.flutter.plugins.imagepicker.i
                @Override // java.lang.Runnable
                public final void run() {
                    l.this.K(i11);
                }
            };
        }
        this.f10296l.execute(runnable);
        return true;
    }

    @Override // f7.p
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        boolean z9 = iArr.length > 0 && iArr[0] == 0;
        if (i10 != 2345) {
            if (i10 != 2355) {
                return false;
            }
            if (z9) {
                Q();
            }
        } else if (z9) {
            P();
        }
        if (!z9 && (i10 == 2345 || i10 == 2355)) {
            q("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }
}
