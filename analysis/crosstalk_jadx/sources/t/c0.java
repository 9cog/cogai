package t;

import android.os.Build;
import androidx.camera.core.impl.a2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public class c0 implements a2 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f15439a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return "Google".equals(Build.MANUFACTURER) && f15439a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
