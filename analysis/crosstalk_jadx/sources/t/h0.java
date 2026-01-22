package t;

import android.os.Build;
import androidx.camera.core.impl.a2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public class h0 implements a2 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f15444a = Arrays.asList("mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi 6 pro");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return f15444a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
