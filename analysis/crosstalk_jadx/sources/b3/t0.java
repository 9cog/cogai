package b3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f5686a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5687b;

    /* renamed from: c  reason: collision with root package name */
    private static String f5688c;

    /* renamed from: d  reason: collision with root package name */
    private static int f5689d;

    public static int a(Context context) {
        b(context);
        return f5689d;
    }

    private static void b(Context context) {
        Bundle bundle;
        synchronized (f5686a) {
            if (f5687b) {
                return;
            }
            f5687b = true;
            try {
                bundle = j3.d.a(context).a(context.getPackageName(), RecognitionOptions.ITF).metaData;
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("MetadataValueReader", "This should never happen.", e10);
            }
            if (bundle == null) {
                return;
            }
            f5688c = bundle.getString("com.google.app.id");
            f5689d = bundle.getInt("com.google.android.gms.version");
        }
    }
}
