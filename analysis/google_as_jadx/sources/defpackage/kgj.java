package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.UiModeManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: kgj  reason: default package */
/* loaded from: classes.dex */
public final class kgj {
    private static void A(Spannable spannable, String str, ClickableSpan clickableSpan) {
        int indexOf = spannable.toString().indexOf(str);
        int length = str.length() + indexOf;
        if (indexOf >= 0) {
            spannable.setSpan(clickableSpan, indexOf, length, 0);
        }
    }

    private static final kqe B(XmlPullParser xmlPullParser, Context context) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        while (true) {
            try {
                int next = xmlPullParser.next();
                if (next != 2) {
                    if (next == 1) {
                        String positionDescription = xmlPullParser.getPositionDescription();
                        throw new InflateException(positionDescription + ": No start tag found!");
                    }
                } else if (xmlPullParser.getName().equals("FooterButton")) {
                    return new kqe(context, asAttributeSet);
                } else {
                    String positionDescription2 = xmlPullParser.getPositionDescription();
                    throw new InflateException(positionDescription2 + ": not a FooterButton");
                }
            } catch (IOException e) {
                String positionDescription3 = xmlPullParser.getPositionDescription();
                String message = e.getMessage();
                throw new InflateException(positionDescription3 + ": " + message, e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        }
    }

    public static String a(Context context, String str) {
        AssetManager assets = context.getAssets();
        String[] list = assets.list(str);
        if (list != null) {
            if (list.length == 0) {
                kgk kgkVar = kgk.a;
                Object[] objArr = new Object[0];
                if (kgkVar.d(5)) {
                    Log.w(kgkVar.b, kgkVar.b("Attempted to copy files from empty asset subfolder: %s.", str, objArr));
                }
            }
            for (String str2 : list) {
                String str3 = str + "/" + str2;
                if (assets.list(str3).length > 0) {
                    a(context, str3);
                } else {
                    AssetManager assets2 = context.getAssets();
                    if (str3.startsWith("file:///android_asset/")) {
                        str3 = str3.substring(22);
                    }
                    kgk.a.c(kgj.class, "Asset to copy: %s", str3);
                    String str4 = context.getFilesDir().getAbsolutePath() + "/" + str3;
                    InputStream open = assets2.open(str3);
                    try {
                        File file = new File(str4);
                        file.exists();
                        new File(file.getParent()).mkdirs();
                        file.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(str4);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = open.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        if (open != null) {
                            open.close();
                        }
                        kgk.a.c(kgj.class, "Copied asset to %s", str4);
                    } catch (Throwable th) {
                        if (open != null) {
                            try {
                                open.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
            }
            return context.getFilesDir().getAbsolutePath() + "/" + str;
        }
        throw new FileNotFoundException("No assets exist in this folder: ".concat(str));
    }

    public static void b(AnimatorSet animatorSet, List list) {
        int size = list.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) list.get(i);
            j = Math.max(j, animator.getStartDelay() + animator.getDuration());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j);
        list.add(0, ofInt);
        animatorSet.playTogether(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(int i, mwn mwnVar, kbo kboVar) {
        mxd mxdVar;
        lgq f;
        mwd mwdVar;
        mvz mvzVar;
        mwb mwbVar;
        mwl mwlVar;
        mwv mwvVar;
        if (i >= mwnVar.g.size()) {
            return false;
        }
        mwt mwtVar = (mwt) mwnVar.g.get(i);
        if (!mwtVar.j) {
            return true;
        }
        int i2 = lgq.d;
        lgl lglVar = new lgl();
        int J = mic.J(mwtVar.i);
        if (J == 0) {
            J = 1;
        }
        int i3 = J - 2;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    if (mwtVar.c == 6) {
                        mwvVar = (mwv) mwtVar.d;
                    } else {
                        mwvVar = mwv.a;
                    }
                    f = lgq.j(mwvVar.d);
                    if (!f.isEmpty()) {
                        return false;
                    }
                    ArrayList arrayList = new ArrayList();
                    mwe mweVar = kboVar.a;
                    int i4 = mweVar.b;
                    int F = a.F(i4);
                    if (F != 0) {
                        int i5 = F - 1;
                        if (i5 != 0) {
                            if (i5 != 1) {
                                if (i5 == 2) {
                                    if (i4 == 4) {
                                        mwbVar = (mwb) mweVar.c;
                                    } else {
                                        mwbVar = mwb.a;
                                    }
                                    mwc mwcVar = mwbVar.c;
                                    if (mwcVar == null) {
                                        mwcVar = mwc.a;
                                    }
                                    arrayList.add(Integer.valueOf(mwcVar.c));
                                }
                            } else {
                                if (i4 == 3) {
                                    mvzVar = (mvz) mweVar.c;
                                } else {
                                    mvzVar = mvz.a;
                                }
                                for (mwc mwcVar2 : mvzVar.b) {
                                    arrayList.add(Integer.valueOf(mwcVar2.c));
                                }
                            }
                        } else {
                            if (i4 == 2) {
                                mwdVar = (mwd) mweVar.c;
                            } else {
                                mwdVar = mwd.a;
                            }
                            mwc mwcVar3 = mwdVar.c;
                            if (mwcVar3 == null) {
                                mwcVar3 = mwc.a;
                            }
                            arrayList.add(Integer.valueOf(mwcVar3.c));
                        }
                        if (Collections.disjoint(arrayList, f)) {
                            return false;
                        }
                        return true;
                    }
                    throw null;
                }
            } else {
                if (mwtVar.c == 5) {
                    mwlVar = (mwl) mwtVar.d;
                } else {
                    mwlVar = mwl.a;
                }
                mvl mvlVar = mwlVar.c;
                if (mvlVar == null) {
                    mvlVar = mvl.a;
                }
                for (mvk mvkVar : mvlVar.b) {
                    if (mvkVar.f) {
                        lglVar.h(Integer.valueOf(mvkVar.d));
                    }
                }
            }
        } else {
            if (mwtVar.c == 4) {
                mxdVar = (mxd) mwtVar.d;
            } else {
                mxdVar = mxd.a;
            }
            mvl mvlVar2 = mxdVar.c;
            if (mvlVar2 == null) {
                mvlVar2 = mvl.a;
            }
            for (mvk mvkVar2 : mvlVar2.b) {
                if (mvkVar2.f) {
                    lglVar.h(Integer.valueOf(mvkVar2.d));
                }
            }
        }
        f = lglVar.f();
        if (!f.isEmpty()) {
        }
    }

    public static boolean d(boolean z, mwn mwnVar, kbo kboVar) {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        if (!z || c(0, mwnVar, kboVar)) {
            return false;
        }
        return true;
    }

    public static msx e(mvl mvlVar) {
        mns createBuilder = msx.a.createBuilder();
        for (mvk mvkVar : mvlVar.b) {
            mns createBuilder2 = msw.a.createBuilder();
            int i = mvkVar.c;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar = createBuilder2.b;
            ((msw) mnzVar).b = i;
            int i2 = mvkVar.d;
            if (!mnzVar.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar2 = createBuilder2.b;
            ((msw) mnzVar2).c = i2;
            String str = mvkVar.e;
            if (!mnzVar2.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar3 = createBuilder2.b;
            str.getClass();
            ((msw) mnzVar3).d = str;
            boolean z = mvkVar.f;
            if (!mnzVar3.isMutable()) {
                createBuilder2.o();
            }
            ((msw) createBuilder2.b).e = z;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            msx msxVar = (msx) createBuilder.b;
            msw mswVar = (msw) createBuilder2.m();
            mswVar.getClass();
            moo mooVar = msxVar.b;
            if (!mooVar.c()) {
                msxVar.b = mnz.mutableCopy(mooVar);
            }
            msxVar.b.add(mswVar);
        }
        return (msx) createBuilder.m();
    }

    public static mtk f(mwc mwcVar) {
        mns createBuilder = mtk.a.createBuilder();
        int i = mwcVar.b;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        ((mtk) mnzVar).b = i;
        int i2 = mwcVar.c;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        ((mtk) mnzVar2).c = i2;
        String str = mwcVar.d;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        str.getClass();
        ((mtk) createBuilder.b).d = str;
        return (mtk) createBuilder.m();
    }

    public static void g(kcs kcsVar, Context context) {
        kgj kgjVar = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        lzt e = lzt.e();
        mns createBuilder = muy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).b = a.G(2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).c = mic.K(6);
        e.d((muy) createBuilder.m(), kcsVar.b(), kcsVar.a(), context);
    }

    public static void h(kcs kcsVar, Context context) {
        kgj kgjVar = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        lzt e = lzt.e();
        mns createBuilder = muy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).b = a.G(2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).c = mic.K(8);
        e.d((muy) createBuilder.m(), kcsVar.b(), kcsVar.a(), context);
    }

    public static void i(kcs kcsVar, Context context) {
        kgj kgjVar = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        lzt e = lzt.e();
        mns createBuilder = muy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).b = a.G(2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).c = mic.K(7);
        e.d((muy) createBuilder.m(), kcsVar.b(), kcsVar.a(), context);
    }

    public static void j(EditText editText, TextView textView) {
        wt.g(editText, new kcq(editText, textView));
    }

    public static Drawable k(Drawable drawable, Context context, int i) {
        Drawable mutate = drawable.getConstantState().newDrawable(context.getResources()).mutate();
        mutate.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        return mutate;
    }

    public static List l(Context context, String str, Bundle bundle) {
        boolean z;
        String str2;
        Resources resources = context.getResources();
        mvr d = kcu.d(context);
        mvp mvpVar = d.c;
        if (mvpVar == null) {
            mvpVar = mvp.a;
        }
        mnj mnjVar = mvpVar.e;
        if (mnjVar == null) {
            mnjVar = mnj.a;
        }
        mvn mvnVar = mvpVar.c;
        if (mvnVar == null) {
            mvnVar = mvn.a;
        }
        mvo mvoVar = mvpVar.d;
        if (mvoVar == null) {
            mvoVar = mvo.a;
        }
        mvq mvqVar = d.d;
        if (mvqVar == null) {
            mvqVar = mvq.a;
        }
        ArrayList arrayList = new ArrayList(15);
        long nanos = TimeUnit.SECONDS.toNanos(mnjVar.b) + mnjVar.c;
        z(R.string.survey_email_address, str, arrayList, resources);
        z(R.string.survey_timezone_offset, String.format("%02d:%02d:%02d", Long.valueOf(TimeUnit.NANOSECONDS.toHours(nanos)), Long.valueOf(TimeUnit.NANOSECONDS.toMinutes(nanos) - TimeUnit.HOURS.toMinutes(TimeUnit.NANOSECONDS.toHours(nanos))), Long.valueOf(TimeUnit.NANOSECONDS.toSeconds(nanos) - TimeUnit.MINUTES.toSeconds(TimeUnit.NANOSECONDS.toMinutes(nanos)))), arrayList, resources);
        z(R.string.survey_user_agent, mvnVar.b, arrayList, resources);
        z(R.string.survey_url, mvnVar.c, arrayList, resources);
        z(R.string.survey_device_model, mvoVar.b, arrayList, resources);
        z(R.string.survey_brand, mvoVar.c, arrayList, resources);
        z(R.string.survey_operating_system_version, mvoVar.e, arrayList, resources);
        z(R.string.survey_app_name, mvoVar.f, arrayList, resources);
        z(R.string.survey_app_id, mvoVar.g, arrayList, resources);
        z(R.string.survey_app_version, mvoVar.h, arrayList, resources);
        z(R.string.survey_google_play_services_version, mvoVar.i, arrayList, resources);
        int i = mvoVar.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        String str3 = "UNRECOGNIZED";
        if (!z) {
            str2 = "UNRECOGNIZED";
        } else if (!z) {
            if (!z) {
                str2 = "OS_TYPE_IOS";
            } else {
                str2 = "OS_TYPE_ANDROID";
            }
        } else {
            str2 = "OS_TYPE_UNKNOWN";
        }
        z(R.string.survey_operating_system, str2, arrayList, resources);
        int C = dor.C(mvqVar.b);
        if (C != 0) {
            if (C != 2) {
                if (C != 3) {
                    if (C != 4) {
                        if (C == 5) {
                            str3 = "PLATFORM_IOS";
                        }
                    } else {
                        str3 = "PLATFORM_ANDROID";
                    }
                } else {
                    str3 = "PLATFORM_WEB";
                }
            } else {
                str3 = "PLATFORM_UNKNOWN";
            }
        }
        z(R.string.survey_platform, str3, arrayList, resources);
        z(R.string.survey_library_version, mvqVar.c, arrayList, resources);
        StringBuilder sb = new StringBuilder();
        for (String str4 : bundle.keySet()) {
            sb.append(String.format("%s %s %s\n", str4, context.getString(R.string.survey_rightwards_arrow), bundle.get(str4)));
        }
        z(R.string.survey_application_data, sb.toString(), arrayList, resources);
        return arrayList;
    }

    public static void m(final Activity activity, TextView textView, String str, String str2, String str3, String str4, kcp kcpVar) {
        Resources resources = activity.getResources();
        long j = kcu.a;
        if (((UiModeManager) hgz.W(new lab() { // from class: kct
            @Override // defpackage.lab
            public final Object a() {
                long j2 = kcu.a;
                return (UiModeManager) activity.getSystemService("uimode");
            }
        }).a()).getCurrentModeType() == 3) {
            textView.setText(resources.getString(R.string.survey_legal_text_car));
        } else {
            String string = resources.getString(R.string.survey_account_and_system_info);
            String string2 = resources.getString(R.string.survey_privacy);
            String string3 = resources.getString(R.string.survey_terms);
            String string4 = resources.getString(R.string.survey_legal_text, string, string2, string3);
            if (str2 != null) {
                string4 = string4.replace("Google", str2);
            }
            SpannableString spannableString = new SpannableString(string4);
            A(spannableString, string, new kcm(kcpVar));
            A(spannableString, string2, new kcn(str3, activity, str));
            A(spannableString, string3, new kco(activity, str4));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannableString);
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        String packageName = activity.getPackageName();
        kgj kgjVar2 = kcr.c;
        Context context2 = kcr.b;
        if (kcu.j(packageName, "com.google.android.surveys.testapp,com.google.android.tvrecommendations,com.google.android.apps.tv.launcherx")) {
            wt.g(textView, new kcv(textView));
        }
    }

    public static void n(Context context, String str) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            ndp ndpVar = new ndp();
            ndpVar.g(Color.parseColor("#eeeeee"));
            bdx h = ndpVar.h();
            pi piVar = new pi();
            piVar.a = h.E();
            try {
                piVar.a().g(context, Uri.parse(str));
                return;
            } catch (ActivityNotFoundException unused) {
                Log.e("ResourceUtils", "No app found to open URL: ".concat(str));
                return;
            }
        }
        Toast.makeText(context, context.getString(R.string.survey_network_request_failed), 0).show();
    }

    public static void o(ImageView imageView, Context context, int i) {
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            imageView.setImageDrawable(k(drawable, context, i));
        }
    }

    public static Drawable p(Context context) {
        return k(context.getDrawable(R.drawable.survey_close_button_icon), context, context.getColor(R.color.survey_close_icon_color));
    }

    public static ct q(Context context) {
        return new kjr(new ContextThemeWrapper(context, (int) R.style.SurveyMaterialComponentsTheme), R.style.SurveyMaterialAlertDialogStyle);
    }

    public static void r(View view) {
        int paddingStart;
        int paddingEnd;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view != null) {
            Context context = view.getContext();
            boolean s = kpz.h(context).s(kpx.CONFIG_LAYOUT_MARGIN_START);
            boolean s2 = kpz.h(context).s(kpx.CONFIG_LAYOUT_MARGIN_END);
            if (kjt.x(view)) {
                if (!s) {
                    if (s2) {
                        s2 = true;
                    } else {
                        return;
                    }
                }
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.sudMarginStart, R.attr.sudMarginEnd});
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
                int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(1, 0);
                obtainStyledAttributes.recycle();
                if (s) {
                    paddingStart = ((int) kpz.h(context).a(context, kpx.CONFIG_LAYOUT_MARGIN_START)) - dimensionPixelSize;
                } else {
                    paddingStart = view.getPaddingStart();
                }
                if (s2) {
                    paddingEnd = ((int) kpz.h(context).a(context, kpx.CONFIG_LAYOUT_MARGIN_END)) - dimensionPixelSize2;
                    if (view.getId() == R.id.sud_layout_content) {
                        paddingEnd = ((int) kpz.h(context).a(context, kpx.CONFIG_LAYOUT_MARGIN_START)) - dimensionPixelSize2;
                    }
                } else {
                    paddingEnd = view.getPaddingEnd();
                    if (view.getId() == R.id.sud_layout_content) {
                        paddingEnd = view.getPaddingStart();
                    }
                }
                if (paddingStart != view.getPaddingStart() || paddingEnd != view.getPaddingEnd()) {
                    if (view.getId() == R.id.sud_layout_content) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        } else {
                            marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
                        }
                        marginLayoutParams.setMargins(paddingStart, view.getPaddingTop(), paddingEnd, view.getPaddingBottom());
                        return;
                    }
                    view.setPadding(paddingStart, view.getPaddingTop(), paddingEnd, view.getPaddingBottom());
                }
            }
        }
    }

    public static int s(Context context, kpx kpxVar, int i) {
        if (kpz.h(context).s(kpxVar)) {
            return (int) kpz.h(context).a(context, kpxVar);
        }
        return i;
    }

    public static void t(Spannable spannable, Object obj, Object... objArr) {
        int spanStart = spannable.getSpanStart(obj);
        int spanEnd = spannable.getSpanEnd(obj);
        spannable.removeSpan(obj);
        for (Object obj2 : objArr) {
            spannable.setSpan(obj2, spanStart, spanEnd, 0);
        }
    }

    public static boolean u(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.getBooleanExtra("isSetupFlow", false);
    }

    public static boolean v(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.keyboard != 1 && configuration.hardKeyboardHidden != 2) {
            return true;
        }
        return false;
    }

    public static final kqe w(int i, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            return B(xml, context);
        } finally {
            xml.close();
        }
    }

    public static void x(String str, String str2, int i, int i2) {
        knj.d(str, String.format("%s cannot be null.", str2));
        int length = str.length();
        boolean z = false;
        if (length <= i2 && length >= i) {
            z = true;
        }
        knj.b(z, String.format("Length of %s should be in the range [%s-%s]", str2, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static /* synthetic */ String y(int i) {
        switch (i) {
            case 1:
                return "NOT_STARTED";
            case 2:
                return "BIND_FAILED";
            case 3:
                return "BINDING";
            case 4:
                return "CONNECTED";
            case Barcode.PRODUCT /* 5 */:
                return "DISCONNECTED";
            case Barcode.SMS /* 6 */:
                return "SERVICE_NOT_USABLE";
            default:
                return "REBIND_REQUIRED";
        }
    }

    private static void z(int i, String str, List list, Resources resources) {
        if (!TextUtils.isEmpty(str)) {
            list.add(new vq(resources.getString(i), str));
        }
    }
}
