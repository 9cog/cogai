package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private Context f577a;

    private a(Context context) {
        this.f577a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f577a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f577a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f577a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 <= 960 || i11 <= 720) {
            if (i10 <= 720 || i11 <= 960) {
                if (i10 < 500) {
                    if (i10 <= 640 || i11 <= 480) {
                        if (i10 <= 480 || i11 <= 640) {
                            return i10 >= 360 ? 3 : 2;
                        }
                        return 4;
                    }
                    return 4;
                }
                return 4;
            }
            return 5;
        }
        return 5;
    }

    public int e() {
        return this.f577a.getResources().getDimensionPixelSize(h.d.f9151b);
    }

    public int f() {
        TypedArray obtainStyledAttributes = this.f577a.obtainStyledAttributes(null, h.j.f9254a, h.a.f9117c, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(h.j.f9299j, 0);
        Resources resources = this.f577a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(h.d.f9150a));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f577a.getResources().getBoolean(h.b.f9141a);
    }

    public boolean h() {
        return true;
    }
}
