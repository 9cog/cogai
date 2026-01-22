package t;

import android.os.Build;
import androidx.camera.core.impl.a2;
/* loaded from: classes.dex */
public class d0 implements a2 {
    public static boolean a() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b() {
        return a();
    }
}
