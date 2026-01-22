package io.flutter.plugins.pathprovider;

import android.content.Context;
import android.util.Log;
import io.flutter.plugins.pathprovider.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import x6.a;
/* loaded from: classes.dex */
public class j implements x6.a, a.b {

    /* renamed from: e  reason: collision with root package name */
    private Context f10609e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10610a;

        static {
            int[] iArr = new int[a.c.values().length];
            f10610a = iArr;
            try {
                iArr[a.c.ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10610a[a.c.MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10610a[a.c.PODCASTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10610a[a.c.RINGTONES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10610a[a.c.ALARMS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10610a[a.c.NOTIFICATIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10610a[a.c.PICTURES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10610a[a.c.MOVIES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10610a[a.c.DOWNLOADS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10610a[a.c.DCIM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10610a[a.c.DOCUMENTS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private String h() {
        return m7.b.d(this.f10609e);
    }

    private String i() {
        return m7.b.c(this.f10609e);
    }

    private List<String> j() {
        File[] externalCacheDirs;
        ArrayList arrayList = new ArrayList();
        for (File file : this.f10609e.getExternalCacheDirs()) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    private List<String> k(a.c cVar) {
        File[] externalFilesDirs;
        ArrayList arrayList = new ArrayList();
        for (File file : this.f10609e.getExternalFilesDirs(n(cVar))) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    private String l() {
        File externalFilesDir = this.f10609e.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        return externalFilesDir.getAbsolutePath();
    }

    private String m() {
        return this.f10609e.getCacheDir().getPath();
    }

    private String n(a.c cVar) {
        switch (a.f10610a[cVar.ordinal()]) {
            case 1:
                return null;
            case 2:
                return "music";
            case 3:
                return "podcasts";
            case 4:
                return "ringtones";
            case 5:
                return "alarms";
            case 6:
                return "notifications";
            case 7:
                return "pictures";
            case 8:
                return "movies";
            case 9:
                return "downloads";
            case 10:
                return "dcim";
            case 11:
                return "documents";
            default:
                throw new RuntimeException("Unrecognized directory: " + cVar);
        }
    }

    private void o(f7.c cVar, Context context) {
        try {
            i.i(cVar, this);
        } catch (Exception e10) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e10);
        }
        this.f10609e = context;
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public List<String> a() {
        return j();
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public String b() {
        return l();
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public String c() {
        return m();
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public String d() {
        return this.f10609e.getCacheDir().getPath();
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public String e() {
        return i();
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public String f() {
        return h();
    }

    @Override // io.flutter.plugins.pathprovider.a.b
    public List<String> g(a.c cVar) {
        return k(cVar);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        o(bVar.b(), bVar.a());
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        i.i(bVar.b(), null);
    }
}
