package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowInsets;
import androidx.window.extensions.embedding.ActivityStack;
import com.google.android.as.R;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: ws  reason: default package */
/* loaded from: classes.dex */
public class ws {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CharSequence b(View view) {
        return view.getStateDescription();
    }

    public static void c(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }

    public static void d(View view) {
        Iterator a = new oie(new ofa(view, null)).a();
        while (a.hasNext()) {
            y((View) a.next()).s();
        }
    }

    public static /* synthetic */ void e() {
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public static amk f(ActivityStack activityStack) {
        List activities;
        boolean isEmpty;
        ogo.e(activityStack, "activityStack");
        activities = activityStack.getActivities();
        ogo.d(activities, "getActivities(...)");
        isEmpty = activityStack.isEmpty();
        ogo.e(activities, "activitiesInProcess");
        return new amk(activities, isEmpty, null);
    }

    public static void g(int i) {
        if ((i >>> 24) == 255) {
            return;
        }
        throw new IllegalArgumentException("Divider color must be opaque. Got: ".concat(String.valueOf(Integer.toHexString(i))));
    }

    public static void h(int i) {
        if (i != -1 && i < 0) {
            throw new IllegalArgumentException(a.ak(i, "widthDp must be greater than or equal to 0 or WIDTH_SYSTEM_DEFAULT. Got: "));
        }
    }

    public static anf i(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        ogo.b(bundle2);
        String string = bundle2.getString("androidx.window.embedding.EmbeddingBounds.dimension_type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1939100487:
                    if (string.equals("expanded")) {
                        return anf.b;
                    }
                    break;
                case 99283243:
                    if (string.equals("hinge")) {
                        return anf.c;
                    }
                    break;
                case 106680966:
                    if (string.equals("pixel")) {
                        anf anfVar = anf.b;
                        return new and(bundle2.getInt("androidx.window.embedding.EmbeddingBounds.dimension_value"));
                    }
                    break;
                case 108285963:
                    if (string.equals("ratio")) {
                        anf anfVar2 = anf.b;
                        return new ane(bundle2.getFloat("androidx.window.embedding.EmbeddingBounds.dimension_value"));
                    }
                    break;
            }
        }
        throw new IllegalArgumentException("Illegal type ".concat(String.valueOf(string)));
    }

    public static man k(Optional optional, cji cjiVar, ExecutorService executorService) {
        optional.isPresent();
        if (cjiVar.T()) {
            return lys.g(maf.q(((clq) optional.get()).a()), new kza() { // from class: cmb
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    lhz a = clu.a((lgy) obj);
                    if (a.isEmpty()) {
                        return new lmy(cly.a);
                    }
                    return a;
                }
            }, executorService);
        }
        return mgb.I(new lmy(Locale.US));
    }

    public static float l(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i, typedValue, true);
        return typedValue.getFloat();
    }

    public static float m(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.getDimension(context.getResources().getDisplayMetrics());
    }

    public static int n(int i) {
        return i & (-855638017);
    }

    public static int o(int i) {
        return i & Integer.MAX_VALUE;
    }

    public static int p(Context context, int i) {
        int i2;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        if (typedValue.resourceId != 0) {
            i2 = typedValue.resourceId;
        } else {
            i2 = typedValue.data;
        }
        return context.getColor(i2);
    }

    public static Rect q(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    public static String r(View view) {
        int id = view.getId();
        if (id == -1) {
            return String.format("%s(no android:id)", view.getClass().getSimpleName());
        }
        return view.getResources().getResourceName(id);
    }

    public static Resources s(Context context, Locale locale) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        Locale e = clu.e(locale);
        configuration.setLocale(new Locale.Builder().setLanguage(e.getLanguage()).setRegion(e.getCountry()).build());
        return context.createConfigurationContext(configuration).getResources();
    }

    public static String t(Context context, Locale locale, int i) {
        return s(context, locale).getString(i);
    }

    public static String u(Context context, Locale locale, int i, Object... objArr) {
        return s(context, locale).getString(i, objArr);
    }

    public static Intent v() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setClassName("com.google.audio.hearing.visualization.accessibility.scribe", "com.google.audio.hearing.visualization.accessibility.scribe.MainActivity");
        intent.putExtra("android.intent.extra.PACKAGE_NAME", "com.google.android.as");
        intent.addFlags(872415232);
        return intent;
    }

    public static void w(Activity activity, String str) {
        Intent intent = new Intent(str);
        intent.setClassName("com.google.android.as", "com.google.android.apps.miphone.aiai.captions.ui.impl.multilang.ActivitiesLifecycleUpdateReceiver");
        intent.putExtra("extra_activity_name", activity.getClass().getSimpleName());
        activity.sendBroadcast(intent);
    }

    public static boolean x(Context context) {
        if (!context.getPackageManager().queryIntentActivities(v(), 131072).isEmpty()) {
            return true;
        }
        return false;
    }

    public static bdx y(View view) {
        bdx bdxVar = (bdx) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (bdxVar == null) {
            bdx bdxVar2 = new bdx((byte[]) null, (char[]) null);
            view.setTag(R.id.pooling_container_listener_holder_tag, bdxVar2);
            return bdxVar2;
        }
        return bdxVar;
    }

    public void j() {
    }
}
