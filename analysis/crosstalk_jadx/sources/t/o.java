package t;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.m2;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes.dex */
public class o implements a2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, Range<Integer>> f15447a;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15448a;

        static {
            int[] iArr = new int[m2.b.values().length];
            f15448a = iArr;
            try {
                iArr[m2.b.PRIV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15448a[m2.b.YUV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15448a[m2.b.JPEG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f15447a = hashMap;
        hashMap.put("SM-T580", null);
        hashMap.put("SM-J710MN", new Range(21, 26));
        hashMap.put("SM-A320FL", null);
        hashMap.put("SM-G570M", null);
        hashMap.put("SM-G610F", null);
        hashMap.put("SM-G610M", new Range(21, 26));
    }

    private static boolean b() {
        if ("samsung".equalsIgnoreCase(Build.BRAND) && f15447a.containsKey(Build.MODEL.toUpperCase(Locale.US))) {
            Range<Integer> range = f15447a.get(Build.MODEL.toUpperCase(Locale.US));
            if (range == null) {
                return true;
            }
            return range.contains((Range<Integer>) Integer.valueOf(Build.VERSION.SDK_INT));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        return b();
    }

    public Size a(m2.b bVar) {
        if (b()) {
            int i10 = a.f15448a[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return new Size(3264, 1836);
                }
                return new Size(1280, 720);
            }
            return new Size(1920, 1080);
        }
        return null;
    }
}
