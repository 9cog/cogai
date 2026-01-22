package e0;

import android.os.Build;
import androidx.camera.core.impl.a2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
/* loaded from: classes.dex */
public class g implements a2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f8357a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return f8357a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
