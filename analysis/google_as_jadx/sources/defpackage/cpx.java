package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.concurrent.Executor;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cpx  reason: default package */
/* loaded from: classes.dex */
public final class cpx extends ekv {
    private static final lph a = flc.a;
    private static final int c;
    private static final int d;
    private static final int e;
    private static final int f;
    private static final int g;
    private final Optional h;

    static {
        cps cpsVar = cpv.a;
        c = R.string.captions_settings_enable_for_calls_key;
        d = R.string.captions_settings_did_use_calls_key;
        e = R.string.captions_last_confirmation_dialog_choice_type_key;
        f = R.string.captions_last_confirmation_dialog_choice_time_key;
        g = R.string.captions_last_confirmation_dialog_choice_package_key;
    }

    public cpx(Context context, Executor executor, Optional optional) {
        super(context, executor);
        this.h = optional;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, cpy] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, cpy] */
    @Override // defpackage.ekv
    protected final /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        cpl cplVar = new cpl(null);
        cplVar.e(sharedPreferences.getBoolean("captions_settings_profanity_switch_key", false));
        cplVar.j(sharedPreferences.getBoolean("captions_settings_sound_labels_switch_key", true));
        cplVar.f(sharedPreferences.getBoolean("captions_settings_lang_id_switch_key", true));
        cplVar.h(sharedPreferences.getBoolean("captions_settings_ec_effects_switch_key", true));
        cplVar.i(sharedPreferences.getBoolean("captions_settings_emotion_intensity_switch_key", true));
        cplVar.c((cps) Enum.valueOf(cps.class, e(sharedPreferences, resources, c, R.string.captions_settings_enable_for_calls_default, cpv.b)));
        this.h.isPresent();
        cplVar.d(this.h.get().b(sharedPreferences, resources));
        this.h.isPresent();
        cplVar.g(this.h.get().a(sharedPreferences, resources));
        cplVar.b(doz.n(sharedPreferences, resources, d, R.bool.captions_settings_did_use_calls_default, false));
        cpm cpmVar = new cpm((byte[]) null);
        cpmVar.b((cpn) Enum.valueOf(cpn.class, sharedPreferences.getString(resources.getString(e), cpv.d)));
        cpmVar.d(sharedPreferences.getLong(resources.getString(f), 0L));
        cpmVar.c(Optional.ofNullable(sharedPreferences.getString(resources.getString(g), null)));
        cplVar.a = cpmVar.a();
        cpp a2 = cplVar.a();
        lpe lpeVar = (lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/prefs/multiprocess/callimpl/CaptionsSettingsReader", "fromSharedPreferences", 120, "CaptionsSettingsReader.java");
        boolean z = a2.a;
        boolean z2 = a2.b;
        boolean z3 = a2.c;
        boolean z4 = a2.d;
        boolean z5 = a2.e;
        cps cpsVar = a2.f;
        boolean z6 = a2.g;
        Optional optional = a2.h;
        Boolean valueOf = Boolean.valueOf(z);
        Boolean valueOf2 = Boolean.valueOf(z2);
        Boolean valueOf3 = Boolean.valueOf(z3);
        Boolean valueOf4 = Boolean.valueOf(z4);
        Boolean valueOf5 = Boolean.valueOf(z5);
        Boolean valueOf6 = Boolean.valueOf(z6);
        Object orElse = optional.map(new Function() { // from class: cpw
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dgm) obj).o;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse("null");
        boolean z7 = a2.i;
        lpeVar.W(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, cpsVar, valueOf6, orElse, Boolean.valueOf(z7), a2.j.b, Long.valueOf(a2.j.d), a2.j.c);
        return a2;
    }

    @Override // defpackage.ekv
    protected final /* bridge */ /* synthetic */ Object b(Resources resources) {
        cpl cplVar = new cpl(null);
        cplVar.e(false);
        cplVar.j(true);
        cplVar.f(true);
        cplVar.h(true);
        cplVar.i(true);
        cplVar.c(cpv.a);
        cplVar.g(Optional.empty());
        cplVar.b(false);
        cpm cpmVar = new cpm((byte[]) null);
        cpmVar.b(cpo.a);
        cpmVar.c(Optional.ofNullable(null));
        cpmVar.d(0L);
        cplVar.a = cpmVar.a();
        cplVar.d(true);
        return cplVar.a();
    }
}
