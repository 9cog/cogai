package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import com.google.android.as.R;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dbl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dbl implements View.OnClickListener {
    public final /* synthetic */ dbp a;
    private final /* synthetic */ int b;

    public /* synthetic */ dbl(dbp dbpVar, int i) {
        this.b = i;
        this.a = dbpVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.b != 0) {
            dbp dbpVar = this.a;
            dbpVar.x = !dbpVar.x;
            Context context = view.getContext();
            dbpVar.t.setImageDrawable(context.getDrawable(R.drawable.gs_stop_vd_theme_24));
            dbpVar.t.setBackground(null);
            dbpVar.t.setContentDescription(context.getString(R.string.captions_settings_typing_voice_pause_button));
            dbn dbnVar = dbpVar.w;
            if (dbpVar.x) {
                dax daxVar = (dax) dbnVar;
                final String f = daxVar.f(dbpVar);
                if (f != null) {
                    final dbv dbvVar = daxVar.g;
                    final Locale locale = daxVar.h;
                    Objects.requireNonNull(dbpVar);
                    final pac pacVar = new pac(dbpVar);
                    ((lpe) ((lpe) dbv.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel", "playVoiceSample", 120, "TtsVoicesViewModel.java")).G("TypingVoicesViewModel::playVoiceSample(): Language: %s. Voice: %s", locale, f);
                    dbvVar.g.execute(new Runnable() { // from class: dbr
                        /* JADX WARN: Type inference failed for: r11v2, types: [obt, java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r2v0, types: [obt, java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r2v2, types: [obt, java.lang.Object] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            dbv dbvVar2 = dbv.this;
                            dbe dbeVar = dbvVar2.l;
                            if (dbeVar != null) {
                                dbeVar.c();
                            }
                            pac pacVar2 = pacVar;
                            String str = f;
                            Locale locale2 = locale;
                            nzn nznVar = dbvVar2.n;
                            dgk dgkVar = dbvVar2.e;
                            mar marVar = dbvVar2.g;
                            locale2.getClass();
                            hnd hndVar = (hnd) nznVar.c.a();
                            hndVar.getClass();
                            Context context2 = (Context) nznVar.b.a();
                            context2.getClass();
                            Executor executor = (Executor) nznVar.a.a();
                            executor.getClass();
                            dbvVar2.l = new dbe(dgkVar, marVar, locale2, str, pacVar2, hndVar, context2, executor);
                            final dbe dbeVar2 = dbvVar2.l;
                            ((lpe) ((lpe) dbe.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "start", 96, "TtsVoicesSamplePlayer.java")).v("TtsVoicesSamplePlayer::start(). Voice: %s", dbeVar2.c);
                            cha chaVar = dbeVar2.g;
                            dgk dgkVar2 = dbeVar2.e;
                            dgg a = dgh.a();
                            a.f(dgm.CUSTOM_ENGINE_VOICE);
                            a.b(dbeVar2.c);
                            a.d(new File(dbeVar2.b.getCacheDir(), dep.a(dbeVar2.c).concat(".ogg")).getAbsolutePath());
                            a.e(dbeVar2.h);
                            a.c(dbeVar2.d);
                            chaVar.a(lys.g(maf.q(dgkVar2.d(a.a())), new kza() { // from class: dba
                                @Override // defpackage.kza
                                public final Object a(Object obj) {
                                    dgi dgiVar = (dgi) obj;
                                    final dbe dbeVar3 = dbe.this;
                                    try {
                                        ((lpe) ((lpe) dbe.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "start", 115, "TtsVoicesSamplePlayer.java")).v("TtsVoicesSamplePlayer::start(): Playing sample file for voice: %s", dbeVar3.c);
                                        synchronized (dbeVar3) {
                                            MediaPlayer mediaPlayer = dbeVar3.j;
                                            if (mediaPlayer == null) {
                                                ((lpe) ((lpe) dbe.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "start", 122, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::start(): Can't start - the player is released.");
                                            } else {
                                                dbeVar3.l = dgiVar.a.f;
                                                mediaPlayer.setDataSource(dbeVar3.l);
                                                mediaPlayer.prepare();
                                                mediaPlayer.start();
                                                dbeVar3.k = knj.x(new dbc(dbeVar3, 1), 0L, 30L, TimeUnit.MILLISECONDS, dbeVar3.f);
                                                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: daz
                                                    @Override // android.media.MediaPlayer.OnCompletionListener
                                                    public final void onCompletion(MediaPlayer mediaPlayer2) {
                                                        dbe dbeVar4 = dbe.this;
                                                        ((lpe) ((lpe) dbe.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "start", 138, "TtsVoicesSamplePlayer.java")).v("TtsVoicesSamplePlayer::setOnCompletionListener():  voice: %s", dbeVar4.c);
                                                        dbeVar4.a();
                                                    }
                                                });
                                            }
                                        }
                                        return null;
                                    } catch (IOException e) {
                                        ((lpe) ((lpe) ((lpe) dbe.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "start", 145, "TtsVoicesSamplePlayer.java")).v("TtsVoicesSamplePlayer::start(): Error preparing media player for voice %s", dbeVar3.c);
                                        return null;
                                    }
                                }
                            }, dbeVar2.f), "TtsVoicesSamplePlayer::start()", null, new Consumer() { // from class: dbb
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    ((lpe) ((lpe) ((lpe) dbe.a.g()).i((Throwable) obj)).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "start", 154, "TtsVoicesSamplePlayer.java")).s("Failed starting sample playback!");
                                }

                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                        }
                    });
                    return;
                }
                return;
            }
            final dbv dbvVar2 = ((dax) dbnVar).g;
            ((lpe) ((lpe) dbv.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel", "stopVoiceSample", 137, "TtsVoicesViewModel.java")).s("TypingVoicesViewModel::stopVoiceSample(): Stopping voice sample player...");
            dbvVar2.g.execute(new Runnable() { // from class: dbq
                @Override // java.lang.Runnable
                public final void run() {
                    dbv dbvVar3 = dbv.this;
                    dbe dbeVar = dbvVar3.l;
                    if (dbeVar != null) {
                        dbeVar.c();
                        dbvVar3.l = null;
                    }
                }
            });
            return;
        }
        this.a.t.performClick();
    }
}
