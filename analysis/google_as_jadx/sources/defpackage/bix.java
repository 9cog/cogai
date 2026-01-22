package defpackage;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.as.R;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: bix  reason: default package */
/* loaded from: classes.dex */
public final class bix {
    public static final /* synthetic */ int a = 0;
    private static final Map b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(".grey200", Integer.valueOf((int) R.color.settingslib_color_grey800));
        hashMap.put(".grey600", Integer.valueOf((int) R.color.settingslib_color_grey400));
        hashMap.put(".grey800", Integer.valueOf((int) R.color.settingslib_color_grey300));
        hashMap.put(".grey900", Integer.valueOf((int) R.color.settingslib_color_grey50));
        Integer valueOf = Integer.valueOf((int) R.color.settingslib_color_red500);
        hashMap.put(".red100", valueOf);
        hashMap.put(".red200", valueOf);
        hashMap.put(".red400", Integer.valueOf((int) R.color.settingslib_color_red600));
        hashMap.put(".black", 17170443);
        hashMap.put(".blue200", Integer.valueOf((int) R.color.settingslib_color_blue700));
        hashMap.put(".blue400", Integer.valueOf((int) R.color.settingslib_color_blue600));
        Integer valueOf2 = Integer.valueOf((int) R.color.settingslib_color_green500);
        hashMap.put(".green100", valueOf2);
        hashMap.put(".green200", valueOf2);
        hashMap.put(".green400", Integer.valueOf((int) R.color.settingslib_color_green600));
        hashMap.put(".cream", Integer.valueOf((int) R.color.settingslib_color_charcoal));
        b = DesugarCollections.unmodifiableMap(hashMap);
    }

    public static void a(Context context, LottieAnimationView lottieAnimationView) {
        if ((context.getResources().getConfiguration().uiMode & 48) != 32) {
            for (String str : b.keySet()) {
                int color = context.getColor(((Integer) b.get(str)).intValue());
                lottieAnimationView.d.f(new bce("**", str, "**"), baa.K, new azf(new biw(color)));
            }
        }
    }
}
