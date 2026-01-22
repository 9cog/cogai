package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.audiopolicy.AudioPolicy;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.TtsVoicesSelectionActivity;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ftc  reason: default package */
/* loaded from: classes.dex */
public final class ftc {
    public final Object a;

    public ftc(frw frwVar) {
        this.a = frwVar;
    }

    public static final int G(TextView textView) {
        if (!textView.getIncludeFontPadding()) {
            Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
            return (int) ((fontMetrics.bottom - fontMetrics.descent) + 0.5f);
        }
        return 0;
    }

    public static final int H(TextView textView) {
        if (textView.getLineCount() > 0) {
            Rect rect = new Rect();
            textView.getLineBounds(textView.getLineCount() - 1, rect);
            return rect.bottom - rect.top;
        }
        return textView.getLineHeight();
    }

    public static final int I(dkb dkbVar, TextView textView) {
        return lxl.a((H(textView) * dkbVar.b) + G(textView), RoundingMode.FLOOR);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, java.lang.Object] */
    public static /* synthetic */ void M(ftc ftcVar, Map map, boolean z, int i) {
        boolean z2;
        for (Map.Entry entry : map.entrySet()) {
            if ((i & 4) != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            ftcVar.a.add(new efl(entry.getKey(), entry.getValue(), z2 & z));
        }
    }

    public static ftc N(Context context) {
        return new ftc((AudioManager) context.getSystemService(AudioManager.class));
    }

    private static int ad(View view) {
        int height = view.getHeight();
        if (height == 0) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            view.measure(makeMeasureSpec, makeMeasureSpec);
            return view.getMeasuredHeight();
        }
        return height;
    }

    private static int ae(View view) {
        int width = view.getWidth();
        if (width == 0) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            view.measure(makeMeasureSpec, makeMeasureSpec);
            return view.getMeasuredWidth();
        }
        return width;
    }

    public static final String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "null_session_id";
        }
        return str;
    }

    public static final boolean f(foc focVar) {
        fod fodVar;
        fok fokVar;
        fnw fnwVar;
        fol folVar;
        int i = focVar.c;
        int ad = dor.ad(i);
        if (ad != 0) {
            int i2 = ad - 1;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 4) {
                            return false;
                        }
                        if (i == 10) {
                            folVar = (fol) focVar.d;
                        } else {
                            folVar = fol.a;
                        }
                        if ((folVar.b & 2) == 0) {
                            return false;
                        }
                        return true;
                    }
                    if (i == 8) {
                        fnwVar = (fnw) focVar.d;
                    } else {
                        fnwVar = fnw.a;
                    }
                    if ((fnwVar.b & 64) == 0) {
                        return false;
                    }
                    return true;
                }
                if (i == 7) {
                    fokVar = (fok) focVar.d;
                } else {
                    fokVar = fok.a;
                }
                if ((fokVar.b & 32) == 0) {
                    return false;
                }
                return true;
            }
            if (i == 6) {
                fodVar = (fod) focVar.d;
            } else {
                fodVar = fod.a;
            }
            if ((fodVar.b & 16) == 0) {
                return false;
            }
            return true;
        }
        throw null;
    }

    public static final fnf g(foj fojVar) {
        mns createBuilder = fnf.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fnf fnfVar = (fnf) createBuilder.b;
        fnfVar.c = 1;
        fnfVar.b |= 1;
        if ((fojVar.b & 1) != 0) {
            mns createBuilder2 = fng.a.createBuilder();
            boolean z = fojVar.c;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar = createBuilder2.b;
            fng fngVar = (fng) mnzVar;
            fngVar.b |= 1;
            fngVar.c = z;
            int i = fojVar.f;
            if (!mnzVar.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar2 = createBuilder2.b;
            fng fngVar2 = (fng) mnzVar2;
            fngVar2.b |= 2;
            fngVar2.d = i;
            int i2 = fojVar.g;
            if (!mnzVar2.isMutable()) {
                createBuilder2.o();
            }
            fng fngVar3 = (fng) createBuilder2.b;
            fngVar3.b |= 4;
            fngVar3.e = i2;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnf fnfVar2 = (fnf) createBuilder.b;
            fng fngVar4 = (fng) createBuilder2.m();
            fngVar4.getClass();
            fnfVar2.d = fngVar4;
            fnfVar2.b |= 2;
        }
        if ((fojVar.b & 2) != 0) {
            mns createBuilder3 = fng.a.createBuilder();
            boolean z2 = fojVar.d;
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar3 = createBuilder3.b;
            fng fngVar5 = (fng) mnzVar3;
            fngVar5.b = 1 | fngVar5.b;
            fngVar5.c = z2;
            int i3 = fojVar.h;
            if (!mnzVar3.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar4 = createBuilder3.b;
            fng fngVar6 = (fng) mnzVar4;
            fngVar6.b |= 2;
            fngVar6.d = i3;
            int i4 = fojVar.i;
            if (!mnzVar4.isMutable()) {
                createBuilder3.o();
            }
            fng fngVar7 = (fng) createBuilder3.b;
            fngVar7.b |= 4;
            fngVar7.e = i4;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnf fnfVar3 = (fnf) createBuilder.b;
            fng fngVar8 = (fng) createBuilder3.m();
            fngVar8.getClass();
            fnfVar3.e = fngVar8;
            fnfVar3.b |= 4;
        }
        return (fnf) createBuilder.m();
    }

    public static final fnd h(fnq fnqVar) {
        mns createBuilder = fnd.a.createBuilder();
        for (fnp fnpVar : fnqVar.e) {
            mns createBuilder2 = fms.a.createBuilder();
            int size = fnpVar.c.size();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fms fmsVar = (fms) createBuilder2.b;
            fmsVar.b |= 2;
            fmsVar.c = size;
            int size2 = fnpVar.d.size();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fms fmsVar2 = (fms) createBuilder2.b;
            fmsVar2.b |= 4;
            fmsVar2.d = size2;
            fms fmsVar3 = (fms) createBuilder2.m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fnd fndVar = (fnd) createBuilder.b;
            fmsVar3.getClass();
            moo mooVar = fndVar.b;
            if (!mooVar.c()) {
                fndVar.b = mnz.mutableCopy(mooVar);
            }
            fndVar.b.add(fmsVar3);
        }
        return (fnd) createBuilder.m();
    }

    public static int j(DisplayMetrics displayMetrics, int i) {
        return (int) ((i * displayMetrics.density) + 0.5d);
    }

    public static int k(int i, View view) {
        int i2 = wt.a;
        int layoutDirection = view.getLayoutDirection();
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i != 3) {
            if (i == 4) {
                if (layoutDirection == 1) {
                    return 5;
                }
                return 6;
            }
            throw new IllegalArgumentException();
        } else if (layoutDirection != 1) {
            return 5;
        } else {
            return 6;
        }
    }

    public static boolean m(int i) {
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void A(gaw gawVar) {
        ogo.e(gawVar, "value");
        mns mnsVar = (mns) this.a;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gav gavVar = (gav) mnsVar.b;
        gav gavVar2 = gav.a;
        gawVar.getClass();
        gavVar.c = gawVar;
        gavVar.b |= 1;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void B(int i, String str, boolean z) {
        ogo.e(str, "key");
        ekh ekhVar = (ekh) this.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekb)) {
                ekhVar = null;
            }
            ekb ekbVar = (ekb) ekhVar;
            if (ekbVar != null) {
                ekbVar.b(str, z);
                return;
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekb.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void C(int i, String str, long j) {
        ogo.e(str, "key");
        ekh ekhVar = (ekh) this.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekg)) {
                ekhVar = null;
            }
            ekg ekgVar = (ekg) ekhVar;
            if (ekgVar != null) {
                ekgVar.g(str, j);
                return;
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekg.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void D(int i, String str, String str2) {
        ogo.e(str, "key");
        ekh ekhVar = (ekh) this.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekk)) {
                ekhVar = null;
            }
            ekk ekkVar = (ekk) ekhVar;
            if (ekkVar != null) {
                ekkVar.k(str, str2);
                return;
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekk.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.lang.Object] */
    public final void E() {
        this.a.add(new efi());
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    public final void F(String str) {
        this.a.add(new efj(2, str));
    }

    public final int J(AudioPolicy audioPolicy) {
        return ((AudioManager) this.a).registerAudioPolicy(audioPolicy);
    }

    public final void K(AudioPolicy audioPolicy) {
        ((AudioManager) this.a).unregisterAudioPolicyAsync(audioPolicy);
    }

    public final ocn L(SettingsFragment settingsFragment, final Activity activity) {
        Preference a = settingsFragment.a(activity.getResources().getString(R.string.captions_settings_preferred_tts_voice_key));
        if (a != null) {
            a.M(false);
        }
        Preference a2 = settingsFragment.a(activity.getResources().getString(R.string.captions_settings_typing_voice_chooser_key));
        if (a2 != null) {
            a2.M(true);
            a2.n = new aed() { // from class: dbx
                @Override // defpackage.aed
                public final void a(Preference preference) {
                    Activity activity2 = activity;
                    activity2.startActivity(new Intent(activity2, TtsVoicesSelectionActivity.class));
                }
            };
        }
        final SwitchPreference switchPreference = (SwitchPreference) settingsFragment.a(activity.getResources().getString(R.string.captions_settings_enable_typed_input_for_calls_key));
        if (switchPreference != null) {
            switchPreference.m = new aec() { // from class: dby
                /* JADX WARN: Type inference failed for: r1v2, types: [cnt, java.lang.Object] */
                @Override // defpackage.aec
                public final boolean a(Preference preference, Object obj) {
                    switchPreference.j(((Boolean) obj).booleanValue());
                    ftc.this.a.w(preference.q, dor.u(preference));
                    return true;
                }
            };
        }
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Set, java.lang.Object] */
    public final synchronized void O(otv otvVar) {
        ogo.e(otvVar, "route");
        this.a.remove(otvVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Set, java.lang.Object] */
    public final synchronized void P(otv otvVar) {
        ogo.e(otvVar, "failedRoute");
        this.a.add(otvVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set, java.lang.Object] */
    public final synchronized boolean Q(otv otvVar) {
        return this.a.contains(otvVar);
    }

    public final void R(Runnable runnable) {
        ogo.e(runnable, "runnable");
        ((ThreadPoolExecutor) this.a).execute(runnable);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List, java.lang.Object] */
    public final String S(String str) {
        int size = this.a.size() - 2;
        int C = ogl.C(size, 0, -2);
        if (C <= size) {
            while (!ogy.A(str, (String) this.a.get(size))) {
                if (size != C) {
                    size -= 2;
                } else {
                    return null;
                }
            }
            return (String) this.a.get(size + 1);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection, java.lang.Object] */
    public final oth T() {
        return new oth((String[]) this.a.toArray(new String[0]));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.lang.Object] */
    public final void U(String str, String str2) {
        ogo.e(str, "name");
        ogo.e(str2, "value");
        this.a.add(str);
        this.a.add(ogy.p(str2).toString());
    }

    public final void V(String str, String str2) {
        ogo.e(str2, "value");
        nxl.P(str);
        nxl.Q(str2, str);
        X(str);
        U(str, str2);
    }

    public final void W(String str, String str2) {
        ogo.e(str2, "value");
        nxl.P(str);
        nxl.Q(str2, str);
        U(str, str2);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List, java.lang.Object] */
    public final void X(String str) {
        int i = 0;
        while (i < this.a.size()) {
            if (ogy.A(str, (String) this.a.get(i))) {
                this.a.remove(i);
                this.a.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public final int Y() {
        long j = ((ork) ((ojc) this.a).a).b.b;
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object Z() {
        while (true) {
            ork orkVar = (ork) ((ojc) this.a).a;
            Object b = orkVar.b();
            if (b != ork.a) {
                return b;
            }
            ((ojc) this.a).d(orkVar, orkVar.c());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, nco] */
    public final synchronized fto a() {
        return (fto) this.a.a();
    }

    public final void aa() {
        while (true) {
            ork orkVar = (ork) ((ojc) this.a).a;
            if (orkVar.d()) {
                return;
            }
            ((ojc) this.a).d(orkVar, orkVar.c());
        }
    }

    public final boolean ab(Object obj) {
        while (true) {
            ork orkVar = (ork) ((ojc) this.a).a;
            int a = orkVar.a(obj);
            if (a == 0) {
                return true;
            }
            if (a != 1) {
                return false;
            }
            ((ojc) this.a).d(orkVar, orkVar.c());
        }
    }

    public final ojc ac(int i) {
        return ((ojc[]) this.a)[i];
    }

    public final fml b(fou fouVar) {
        fml G = ((nzn) this.a).G(fouVar.c);
        String str = fouVar.d;
        if (G != null) {
            if ((fouVar.b & 2) != 0 && knj.u(G.c, str)) {
                return G;
            }
            mns builder = G.toBuilder();
            String s = knj.s(fouVar.d);
            if (!builder.b.isMutable()) {
                builder.o();
            }
            fml fmlVar = (fml) builder.b;
            s.getClass();
            fmlVar.b |= 2;
            fmlVar.c = s;
            return (fml) builder.m();
        }
        mns createBuilder = fml.a.createBuilder();
        String str2 = fouVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fml fmlVar2 = (fml) createBuilder.b;
        str2.getClass();
        fmlVar2.b |= 2;
        fmlVar2.c = str2;
        return (fml) createBuilder.m();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014c, code lost:
        if (r6 == null) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fmu c(foz fozVar) {
        fml fmlVar;
        moo mooVar;
        boolean z;
        mns createBuilder = fmu.a.createBuilder();
        try {
            int d = mgb.d(fozVar.h);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmu fmuVar = (fmu) createBuilder.b;
            fmuVar.d = d - 1;
            fmuVar.b |= 2;
        } catch (IllegalArgumentException | NullPointerException unused) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmu fmuVar2 = (fmu) createBuilder.b;
            fmuVar2.d = 0;
            fmuVar2.b |= 2;
        }
        try {
            String str = fozVar.g;
            int i = 6;
            switch (str.hashCode()) {
                case -1738460993:
                    if (str.equals("WEBREF")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case -1727678274:
                    if (str.equals("DATE_TIME")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case -1432095240:
                    if (str.equals("FLIGHT_NUMBER")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case -429709356:
                    if (str.equals("ADDRESS")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 66081660:
                    if (str.equals("EMAIL")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 76105038:
                    if (str.equals("PHONE")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                case 608929845:
                    if (str.equals("UNKNOWN_ANNOTATION_TYPE")) {
                        z = false;
                        break;
                    }
                    z = true;
                    break;
                case 1942687172:
                    if (str.equals("WEB_URL")) {
                        z = true;
                        break;
                    }
                    z = true;
                    break;
                default:
                    z = true;
                    break;
            }
            switch (z) {
                case false:
                    i = 1;
                    break;
                case true:
                    i = 2;
                    break;
                case true:
                    i = 3;
                    break;
                case true:
                    i = 4;
                    break;
                case true:
                    i = 5;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    break;
                case Barcode.SMS /* 6 */:
                    i = 7;
                    break;
                case Barcode.TEXT /* 7 */:
                    i = 8;
                    break;
                default:
                    throw new IllegalArgumentException();
            }
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmu fmuVar3 = (fmu) createBuilder.b;
            fmuVar3.c = i - 1;
            fmuVar3.b |= 1;
        } catch (IllegalArgumentException | NullPointerException unused2) {
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmu fmuVar4 = (fmu) createBuilder.b;
            fmuVar4.c = 0;
            fmuVar4.b |= 1;
        }
        try {
            mfa c = mfa.c(fozVar.i);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmu fmuVar5 = (fmu) createBuilder.b;
            fmuVar5.f = c.Q;
            fmuVar5.b |= 32;
        } catch (IllegalArgumentException | NullPointerException unused3) {
            mfa mfaVar = mfa.UNKNOWN_VERTICAL_TYPE;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fmu fmuVar6 = (fmu) createBuilder.b;
            fmuVar6.f = mfaVar.Q;
            fmuVar6.b |= 32;
        }
        for (fov fovVar : fozVar.d) {
            mns createBuilder2 = fml.a.createBuilder();
            if ((fovVar.b & 4) != 0) {
                Object obj = this.a;
                fou fouVar = fovVar.e;
                if (fouVar == null) {
                    fouVar = fou.a;
                }
                fmlVar = ((nzn) obj).G(fouVar.c);
            }
            fou fouVar2 = fovVar.e;
            if (fouVar2 == null) {
                fouVar2 = fou.a;
            }
            if ((fouVar2.b & 2) != 0) {
                fou fouVar3 = fovVar.e;
                if (fouVar3 == null) {
                    fouVar3 = fou.a;
                }
                if (!fouVar3.d.isEmpty()) {
                    fou fouVar4 = fovVar.e;
                    if (fouVar4 == null) {
                        fouVar4 = fou.a;
                    }
                    String str2 = fouVar4.d;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    fml fmlVar2 = (fml) createBuilder2.b;
                    str2.getClass();
                    fmlVar2.b |= 2;
                    fmlVar2.c = str2;
                    fmlVar = (fml) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    fmu fmuVar7 = (fmu) createBuilder.b;
                    fmlVar.getClass();
                    mooVar = fmuVar7.e;
                    if (mooVar.c()) {
                        fmuVar7.e = mnz.mutableCopy(mooVar);
                    }
                    fmuVar7.e.add(fmlVar);
                }
            }
            if ((fovVar.b & 2) != 0) {
                String str3 = fovVar.d;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                fml fmlVar3 = (fml) createBuilder2.b;
                str3.getClass();
                fmlVar3.b |= 2;
                fmlVar3.c = str3;
            }
            fmlVar = (fml) createBuilder2.m();
            if (!createBuilder.b.isMutable()) {
            }
            fmu fmuVar72 = (fmu) createBuilder.b;
            fmlVar.getClass();
            mooVar = fmuVar72.e;
            if (mooVar.c()) {
            }
            fmuVar72.e.add(fmlVar);
        }
        String str4 = fozVar.c;
        String c2 = gng.c(str4);
        if (c2.equals("aiaiaugmentedtc") || c2.equals("aiaiwebreftc")) {
            String str5 = (String) hgz.u(gng.a(str4), "");
            if (!str5.isEmpty()) {
                fna aa = dor.aa(str5, gng.d(str4));
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                fmu fmuVar8 = (fmu) createBuilder.b;
                aa.getClass();
                fmuVar8.g = aa;
                fmuVar8.b |= 64;
            }
        }
        return (fmu) createBuilder.m();
    }

    public final fne d(foy foyVar) {
        mns createBuilder = fne.a.createBuilder();
        for (foz fozVar : foyVar.e) {
            fmu c = c(fozVar);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            fne fneVar = (fne) createBuilder.b;
            c.getClass();
            moo mooVar = fneVar.b;
            if (!mooVar.c()) {
                fneVar.b = mnz.mutableCopy(mooVar);
            }
            fneVar.b.add(c);
        }
        return (fne) createBuilder.m();
    }

    public final fmu i(foz fozVar, int i) {
        fmu c = c(fozVar);
        if (i == 3 && (c.b & 32) != 0) {
            mfa b = mfa.b(c.f);
            if (b == null) {
                b = mfa.UNKNOWN_VERTICAL_TYPE;
            }
            if (b == mfa.UNKNOWN_VERTICAL_TYPE) {
                mns builder = c.toBuilder();
                mfa mfaVar = mfa.IMAGE;
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                fmu fmuVar = (fmu) builder.b;
                fmuVar.f = mfaVar.Q;
                fmuVar.b |= 32;
                return (fmu) builder.m();
            }
            return c;
        }
        return c;
    }

    public final boolean l() {
        if (((eqi) this.a).isAttachedToWindow() && ((eqi) this.a).isShown()) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ gbc n() {
        mnz m = ((mns) this.a).m();
        ogo.d(m, "build(...)");
        return (gbc) m;
    }

    public final void o(gbe gbeVar) {
        ogo.e(gbeVar, "value");
        mns mnsVar = (mns) this.a;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gbc gbcVar = (gbc) mnsVar.b;
        gbc gbcVar2 = gbc.a;
        gbcVar.g = gbeVar.B;
        gbcVar.b |= 4;
    }

    public final /* synthetic */ void p(Iterable iterable) {
        ogo.e(iterable, "values");
        ((mns) this.a).M(iterable);
    }

    public final /* synthetic */ void q(String str) {
        ((mns) this.a).P(str);
    }

    public final /* synthetic */ void r() {
        mns mnsVar = (mns) this.a;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gbc gbcVar = (gbc) mnsVar.b;
        gbc gbcVar2 = gbc.a;
        moo mooVar = gbcVar.i;
        if (!mooVar.c()) {
            gbcVar.i = mnz.mutableCopy(mooVar);
        }
        gbcVar.i.add("en");
    }

    public final /* synthetic */ void s() {
        List unmodifiableList = DesugarCollections.unmodifiableList(((gbc) ((mns) this.a).b).d);
        ogo.d(unmodifiableList, "getDestinationList(...)");
        new mqx(unmodifiableList);
    }

    public final void t() {
        List unmodifiableList = DesugarCollections.unmodifiableList(((gbc) ((mns) this.a).b).e);
        ogo.d(unmodifiableList, "getEntityTypeList(...)");
        new mqx(unmodifiableList);
    }

    public final void u() {
        List unmodifiableList = DesugarCollections.unmodifiableList(((gbc) ((mns) this.a).b).i);
        ogo.d(unmodifiableList, "getLanguagesSupportedList(...)");
        new mqx(unmodifiableList);
    }

    public final /* synthetic */ gba v() {
        mnz m = ((mns) this.a).m();
        ogo.d(m, "build(...)");
        return (gba) m;
    }

    public final /* synthetic */ void w(Iterable iterable) {
        ogo.e(iterable, "values");
        ((mns) this.a).L(iterable);
    }

    public final /* synthetic */ void x() {
        new mqx(new moh(((gba) ((mns) this.a).b).d, gba.a));
    }

    public final /* synthetic */ gav y() {
        mnz m = ((mns) this.a).m();
        ogo.d(m, "build(...)");
        return (gav) m;
    }

    public final void z(gba gbaVar) {
        ogo.e(gbaVar, "value");
        mns mnsVar = (mns) this.a;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        gav gavVar = (gav) mnsVar.b;
        gav gavVar2 = gav.a;
        gbaVar.getClass();
        gavVar.d = gbaVar;
        gavVar.b |= 4;
    }

    public ftc(Object obj) {
        this.a = obj;
    }

    public ftc(lqs lqsVar) {
        ogo.e(lqsVar, "factory");
        this.a = lqsVar;
    }

    public ftc(lxu lxuVar) {
        ogo.e(lxuVar, "timeSource");
        this.a = lxuVar;
    }

    public ftc() {
        this.a = new ArrayList();
    }

    public ftc(int i) {
        ojc[] ojcVarArr = new ojc[i];
        for (int i2 = 0; i2 < i; i2++) {
            ojcVarArr[i2] = new ojc(null, ojd.a);
        }
        this.a = ojcVarArr;
    }

    public ftc(Set set) {
        ArrayList arrayList = new ArrayList(obr.aC(set));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ekh ekhVar = (ekh) it.next();
            arrayList.add(new ocb(Integer.valueOf(ekhVar.a()), ekhVar));
        }
        this.a = obr.F(arrayList);
    }

    public ftc(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.a = new ojc(new ork(8, false), ojd.a);
    }

    public ftc(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this((byte[]) null, (byte[]) null, (byte[]) null, (byte[]) null);
    }

    public ftc(View view, int i, View view2, int i2) {
        eqi eqiVar = new eqi(view2.getContext());
        this.a = eqiVar;
        eqiVar.f = view;
        eqiVar.d = new PopupWindow(eqiVar);
        eqiVar.addView(view);
        if (m(i)) {
            if (m(i)) {
                int[] iArr = new int[2];
                view2.getLocationInWindow(iArr);
                int ad = ad(eqiVar);
                int i3 = view2.getResources().getDisplayMetrics().heightPixels;
                int ad2 = ad(view2);
                if (i != 1 ? ad >= (i3 - ad2) - iArr[1] : ad >= iArr[1]) {
                    i = i == 1 ? 2 : 1;
                }
            }
        } else if (!m(i)) {
            int k = k(i, view2);
            int[] iArr2 = new int[2];
            view2.getLocationInWindow(iArr2);
            int ae = ae(eqiVar);
            int i4 = view2.getResources().getDisplayMetrics().widthPixels;
            int ae2 = ae(view2);
            if (k != 5 ? ae >= (i4 - ae2) - iArr2[0] : ae >= iArr2[0]) {
                i = 3;
            }
        }
        eqiVar.h = view2;
        eqiVar.g = i;
        eqiVar.j = 2;
        int[] iArr3 = eqiVar.a;
        View view3 = eqiVar.h;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        view3.measure(makeMeasureSpec, makeMeasureSpec);
        view3.getLocationInWindow(iArr3);
        int measuredWidth = view3.getWidth() == 0 ? view3.getMeasuredWidth() : view3.getWidth();
        int measuredHeight = view3.getHeight() == 0 ? view3.getMeasuredHeight() : view3.getHeight();
        int i5 = iArr3[0];
        int i6 = iArr3[1];
        eqiVar.i = new Rect(i5, i6, measuredWidth + i5, measuredHeight + i6);
        int i7 = eqiVar.g;
        if (i7 == 1) {
            eqiVar.i.top -= eqiVar.c;
            eqiVar.i.bottom -= eqiVar.c;
        } else if (i7 == 2) {
            eqiVar.i.top += eqiVar.c + eqiVar.i.height();
            eqiVar.i.bottom += eqiVar.c + eqiVar.i.height();
        }
        eqiVar.b.setColor(i2);
    }

    public ftc(char[] cArr) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        ogo.e(timeUnit, "timeUnit");
        this.a = new our(oue.a, timeUnit);
    }

    public ftc(byte[] bArr, byte[] bArr2) {
        this.a = new ArrayList(20);
    }

    public ftc(ThreadFactory threadFactory) {
        this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
    }

    public ftc(byte[] bArr) {
        this.a = new LinkedHashSet();
    }
}
