package s8;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import io.flutter.view.m;
import java.io.InputStream;
/* loaded from: classes.dex */
public class d extends k9.b {
    d() {
    }

    public static void o() {
        k9.b bVar = k9.b.f11427b;
        if (bVar == null || bVar.getClass() != d.class) {
            k9.b.f11427b = new d();
        }
    }

    @Override // k9.b
    public Bitmap e(Context context, String str) {
        InputStream createInputStream;
        String a10 = a(str);
        if (a10 == null) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                AssetManager assets = context.getAssets();
                createInputStream = assets.open("flutter_assets/" + a10);
            } else {
                createInputStream = context.getAssets().openFd(m.a(a10)).createInputStream();
            }
            return BitmapFactory.decodeStream(createInputStream);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
