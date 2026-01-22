package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.as.R;
import j$.util.Objects;
import j$.util.function.IntConsumer$CC;
import j$.util.stream.IntStream;
import java.nio.CharBuffer;
import java.util.Locale;
import java.util.function.IntConsumer;
/* compiled from: PG */
/* renamed from: dbp  reason: default package */
/* loaded from: classes.dex */
public final class dbp extends lk {
    public final TextView s;
    public final ImageButton t;
    public final ImageView u;
    public final View v;
    public final dbn w;
    public boolean x;

    public dbp(View view, dbn dbnVar, final dbo dboVar) {
        super(view);
        this.x = false;
        this.w = dbnVar;
        this.u = (ImageView) view.findViewById(R.id.typing_voices_list_selected_image);
        this.s = (TextView) view.findViewById(R.id.typing_voices_list_voice_name);
        this.t = (ImageButton) view.findViewById(R.id.typing_voices_list_play_button);
        this.v = view.findViewById(R.id.typing_voices_list_playback_progress);
        view.findViewById(R.id.typing_voices_list_play_button_container).setOnClickListener(new dbl(this, 0));
        E();
        view.findViewById(R.id.typing_voices_list_voice_name_container).setOnClickListener(new View.OnClickListener() { // from class: dbm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String f;
                dax daxVar = (dax) dboVar;
                dbp dbpVar = daxVar.j;
                dbp dbpVar2 = dbp.this;
                if (dbpVar2 != dbpVar && (f = daxVar.f(dbpVar2)) != null) {
                    dbp dbpVar3 = daxVar.j;
                    if (dbpVar3 != null) {
                        dbpVar3.D(false);
                    } else {
                        ((lpe) ((lpe) dax.d.g()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter", "onVoiceSelected", 98, "TtsVoicesListAdapter.java")).s("TypingVoicesListAdapter::onVoiceSelected(). There was no selected voice...");
                    }
                    dbpVar2.D(true);
                    daxVar.j = dbpVar2;
                    dbv dbvVar = daxVar.g;
                    Locale locale = daxVar.h;
                    ((lpe) ((lpe) dhf.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "setDefaultVoiceForLocale", 73, "TtsVoicesManagerNonPersistentImpl.java")).G("TtsVoicesManagerNonPersistentImpl::setDefaultVoiceForLocale(): Locale: %s. Voice: %s", locale, f);
                    dhf dhfVar = (dhf) dbvVar.f;
                    if (!dhfVar.c.e()) {
                        ((lpe) ((lpe) dhf.a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "setDefaultVoiceForLocale", 78, "TtsVoicesManagerNonPersistentImpl.java")).s("TtsVoicesManagerNonPersistentImpl::setDefaultVoiceForLocale(): synthesizer is not initialized.");
                    } else {
                        lgq lgqVar = (lgq) dhfVar.c.a(new lmy(locale), Integer.MAX_VALUE).get(locale);
                        if (lgqVar != null && !lgqVar.isEmpty() && lgqVar.contains(f)) {
                            dhfVar.b.q(locale, f);
                        } else {
                            ((lpe) ((lpe) dhf.a.g()).j("com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsVoicesManagerNonPersistentImpl", "setDefaultVoiceForLocale", 88, "TtsVoicesManagerNonPersistentImpl.java")).G("TtsVoicesManagerNonPersistentImpl::setDefaultVoiceForLocale(): Voice %s is not valid for locale: %s!", f, locale);
                        }
                    }
                    cnt cntVar = daxVar.f;
                    String string = daxVar.e.getString(R.string.captions_settings_typing_voice_chooser_key);
                    Locale locale2 = daxVar.h;
                    String str = (String) daxVar.i.get(dbpVar2.b());
                    String str2 = clu.e(locale2).getLanguage().toUpperCase(Locale.ENGLISH) + "-" + str.charAt(str.length() - 1);
                    final StringBuilder sb = new StringBuilder();
                    IntStream convert = IntStream.VivifiedWrapper.convert(CharBuffer.wrap(str2).chars());
                    Objects.requireNonNull(sb);
                    convert.forEach(new IntConsumer() { // from class: cyi
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            sb.append(i);
                        }

                        public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                            return IntConsumer$CC.$default$andThen(this, intConsumer);
                        }
                    });
                    cntVar.w(string, Integer.parseInt(sb.toString()));
                    ((lpe) ((lpe) dax.d.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter", "onVoiceSelected", 112, "TtsVoicesListAdapter.java")).G("TypingVoicesListAdapter::onVoiceSelected(). New default voice: %s, Locale: %s", f, daxVar.h);
                }
            }
        });
    }

    private final void E() {
        this.t.setOnClickListener(new dbl(this, 1));
    }

    public final void C() {
        Context context = this.t.getContext();
        this.t.setImageDrawable(context.getDrawable(R.drawable.gs_play_arrow_vd_theme_24));
        this.t.setBackground(null);
        this.t.setContentDescription(context.getString(R.string.captions_settings_typing_voice_play_button));
        this.t.setOnClickListener(null);
        this.x = false;
        E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void D(boolean z) {
        Context context = this.u.getContext();
        if (z) {
            this.u.setVisibility(0);
            this.u.setContentDescription(context.getString(R.string.captions_settings_typing_voice_selected));
            return;
        }
        this.u.setVisibility(4);
        this.u.setContentDescription(null);
    }
}
