package g2;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import f7.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class b implements p {

    /* renamed from: h  reason: collision with root package name */
    private static b f8963h;

    /* renamed from: e  reason: collision with root package name */
    private Activity f8964e;

    /* renamed from: f  reason: collision with root package name */
    private e2.a f8965f;

    /* renamed from: g  reason: collision with root package name */
    private c f8966g;

    private b() {
    }

    public static synchronized b b() {
        b bVar;
        synchronized (b.class) {
            if (f8963h == null) {
                f8963h = new b();
            }
            bVar = f8963h;
        }
        return bVar;
    }

    private static List<String> c(Context context) {
        boolean b10 = d.b(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean b11 = d.b(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (b10 || b11) {
            ArrayList arrayList = new ArrayList();
            if (b10) {
                arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            }
            if (b11) {
                arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
            }
            return arrayList;
        }
        throw new e2.c();
    }

    private boolean d(String[] strArr, int[] iArr) {
        int f10 = f(strArr, "android.permission.ACCESS_BACKGROUND_LOCATION");
        return f10 >= 0 && iArr[f10] == 0;
    }

    private static <T> int f(T[] tArr, T t9) {
        return Arrays.asList(tArr).indexOf(t9);
    }

    public a a(Context context) {
        char c10;
        List<String> c11 = c(context);
        if (Build.VERSION.SDK_INT < 23) {
            return a.always;
        }
        Iterator<String> it = c11.iterator();
        while (true) {
            if (!it.hasNext()) {
                c10 = 65535;
                break;
            } else if (androidx.core.content.a.a(context, it.next()) == 0) {
                c10 = 0;
                break;
            }
        }
        if (c10 == 65535) {
            return a.denied;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return a.always;
        }
        if (d.b(context, "android.permission.ACCESS_BACKGROUND_LOCATION") && androidx.core.content.a.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
            return a.always;
        }
        return a.whileInUse;
    }

    public boolean e(Context context) {
        a a10 = a(context);
        return a10 == a.whileInUse || a10 == a.always;
    }

    public void g(Activity activity, c cVar, e2.a aVar) {
        if (activity == null) {
            aVar.a(e2.b.activityMissing);
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            cVar.a(a.always);
            return;
        }
        List<String> c10 = c(activity);
        if (i10 >= 29 && d.b(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == a.whileInUse) {
            c10.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f8965f = aVar;
        this.f8966g = cVar;
        this.f8964e = activity;
        androidx.core.app.b.u(activity, (String[]) c10.toArray(new String[0]), R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
    }

    @Override // f7.p
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 != 109) {
            return false;
        }
        Activity activity = this.f8964e;
        if (activity == null) {
            Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
            e2.a aVar = this.f8965f;
            if (aVar != null) {
                aVar.a(e2.b.activityMissing);
            }
            return false;
        }
        try {
            List<String> c10 = c(activity);
            if (iArr.length == 0) {
                Log.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                return false;
            }
            a aVar2 = a.denied;
            char c11 = 65535;
            boolean z9 = false;
            boolean z10 = false;
            for (String str : c10) {
                int f10 = f(strArr, str);
                if (f10 >= 0) {
                    z9 = true;
                }
                if (iArr[f10] == 0) {
                    c11 = 0;
                }
                if (androidx.core.app.b.x(this.f8964e, str)) {
                    z10 = true;
                }
            }
            if (!z9) {
                Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                return false;
            }
            if (c11 == 0) {
                aVar2 = (Build.VERSION.SDK_INT < 29 || d(strArr, iArr)) ? a.always : a.whileInUse;
            } else if (!z10) {
                aVar2 = a.deniedForever;
            }
            c cVar = this.f8966g;
            if (cVar != null) {
                cVar.a(aVar2);
            }
            return true;
        } catch (e2.c unused) {
            e2.a aVar3 = this.f8965f;
            if (aVar3 != null) {
                aVar3.a(e2.b.permissionDefinitionsNotFound);
            }
            return false;
        }
    }
}
