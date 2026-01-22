package defpackage;

import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cqk  reason: default package */
/* loaded from: classes.dex */
public final class cqk implements cpy {
    private static final lph a = flc.a;
    private static final int b;

    static {
        cps cpsVar = cpv.a;
        b = R.string.captions_settings_enable_typed_input_for_calls_key;
    }

    @Override // defpackage.cpy
    public final Optional a(SharedPreferences sharedPreferences, Resources resources) {
        String string = sharedPreferences.getString(resources.getString(R.string.captions_settings_preferred_tts_voice_key), null);
        if (string != null && Collection.EL.stream(dgm.n).map(new Function() { // from class: cqj
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dgm) obj).name();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).anyMatch(Predicate$CC.isEqual(string))) {
            return Optional.of(dgm.a(string));
        }
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/prefs/multiprocess/callimpl/typingimpl/TypingSettingsReaderImpl", "readPreferredTtsVoice", 54, "TypingSettingsReaderImpl.java")).v("readPreferredTtsVoice: Saved value of %s not set or obsolete, returning empty()", string);
        return Optional.empty();
    }

    @Override // defpackage.cpy
    public final boolean b(SharedPreferences sharedPreferences, Resources resources) {
        int i = b;
        lph lphVar = ekv.b;
        return doz.n(sharedPreferences, resources, i, R.bool.captions_settings_enable_typed_input_for_calls_default, true);
    }
}
