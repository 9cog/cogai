package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.os.Process;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: cfv  reason: default package */
/* loaded from: classes.dex */
public final class cfv implements cfc {
    public static final lph a = flc.a;
    static final lhz b = new lmy("com.viber.voip");
    static final lhz c = new lmy("org.telegram.messenger");
    private static final lgy n = lgy.l(1, chv.AUDIO_SOURCE_MEDIA, 0, chv.AUDIO_SOURCE_MEDIA, 2, chv.AUDIO_SOURCE_VOIP_CALL);
    public final AudioManager d;
    public final cji e;
    public final cew g;
    public boolean h;
    public final Executor j;
    public map k;
    final AudioManager.AudioPlaybackCallback l;
    final cey m;
    private final PackageManager o;
    private final mar p;
    private final cez q;
    private final int r;
    private cfa t;
    private final cjh v;
    public final Object f = new Object();
    private Optional s = Optional.empty();
    public volatile boolean i = false;
    private int u = 2;

    public cfv(Context context, cji cjiVar, mar marVar, cez cezVar, cew cewVar) {
        cfm cfmVar = new cfm(this);
        this.v = cfmVar;
        this.l = new cfo(this);
        this.m = new cfp(this);
        this.d = (AudioManager) context.getSystemService(AudioManager.class);
        this.o = context.getPackageManager();
        this.e = cjiVar;
        this.h = c(cjiVar);
        cjiVar.A(cfmVar);
        this.p = marVar;
        this.j = new mbb(marVar);
        this.r = 300;
        this.q = cezVar;
        this.g = cewVar;
    }

    public static boolean c(cji cjiVar) {
        if (cjiVar.J() && !cjiVar.D()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x035f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final cfu a(List list) {
        lhz f;
        boolean z;
        boolean z2;
        int i;
        Iterator it;
        chv chvVar;
        chv chvVar2;
        lhz lmyVar;
        int myUid = Process.myUid();
        Iterator it2 = list.iterator();
        lgl lglVar = null;
        lhx lhxVar = null;
        boolean z3 = false;
        boolean z4 = false;
        while (it2.hasNext()) {
            AudioPlaybackConfiguration audioPlaybackConfiguration = (AudioPlaybackConfiguration) it2.next();
            if (audioPlaybackConfiguration.getClientUid() == myUid) {
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 269, "AudioPlaybackSourceObserverImpl.java")).t("getMediaStreamInfo(): Skipping as same uid (%d)", myUid);
            } else {
                int usage = audioPlaybackConfiguration.getAudioAttributes().getUsage();
                int contentType = audioPlaybackConfiguration.getAudioAttributes().getContentType();
                int clientUid = audioPlaybackConfiguration.getClientUid();
                if (contentType != 4) {
                    if (usage != 1) {
                        if (usage == 0) {
                            usage = 0;
                        }
                        String nameForUid = this.o.getNameForUid(clientUid);
                        if (usage == 2) {
                            if (!this.h) {
                                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 299, "AudioPlaybackSourceObserverImpl.java")).s("getMediaStreamInfo(): Skipping USAGE_VOICE_COMMUNICATION - captions for calls is disabled.");
                            } else {
                                if (this.d.getMode() != 3) {
                                    if (b.contains(nameForUid)) {
                                        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 307, "AudioPlaybackSourceObserverImpl.java")).t("getMediaStreamInfo(): Audio mode (%d) differs from MODE_IN_COMMUNICATION. Skipping USAGE_VOICE_COMMUNICATION.", this.d.getMode());
                                        this.g.b(new pac(this));
                                    } else {
                                        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 326, "AudioPlaybackSourceObserverImpl.java")).z("getMediaStreamInfo(): Audio mode (%d) differs from MODE_IN_COMMUNICATION. Not skipping for package '%s'.", this.d.getMode(), nameForUid);
                                    }
                                }
                                usage = 2;
                            }
                        }
                        chvVar = (chv) n.get(Integer.valueOf(usage));
                        if (chvVar == null) {
                            if (chvVar == chv.AUDIO_SOURCE_VOIP_CALL) {
                                final int clientUid2 = audioPlaybackConfiguration.getClientUid();
                                String nameForUid2 = this.o.getNameForUid(clientUid2);
                                lph lphVar = a;
                                i = myUid;
                                it = it2;
                                z2 = z4;
                                z = z3;
                                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isFakeVoipStartEvent", 596, "AudioPlaybackSourceObserverImpl.java")).x("isFakeVoipStartEvent(): State: %d. Playback UID: %d", audioPlaybackConfiguration.getPlayerState(), clientUid2);
                                if (audioPlaybackConfiguration.getPlayerState() != 2) {
                                    chvVar2 = chvVar;
                                } else {
                                    lgq a2 = this.q.a();
                                    chvVar2 = chvVar;
                                    ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isFakeVoipStartEvent", 606, "AudioPlaybackSourceObserverImpl.java")).t("isFakeVoipStartEvent(): Recordings list size: %d", a2.size());
                                    if (this.e.C()) {
                                        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isFakeVoipStartEvent", 610, "AudioPlaybackSourceObserverImpl.java")).s("isFakeVoipStartEvent(): This audio recording configuration is not our target.");
                                        if (!a2.isEmpty() && Collection.EL.stream(a2).filter(new Predicate() { // from class: cfj
                                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                                return Predicate$CC.$default$and(this, predicate);
                                            }

                                            public final /* synthetic */ Predicate negate() {
                                                return Predicate$CC.$default$negate(this);
                                            }

                                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                                return Predicate$CC.$default$or(this, predicate);
                                            }

                                            @Override // java.util.function.Predicate
                                            public final boolean test(Object obj) {
                                                lph lphVar2 = cfv.a;
                                                if (((cex) obj).b == clientUid2) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                        }).allMatch(new Predicate() { // from class: cfk
                                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                                return Predicate$CC.$default$and(this, predicate);
                                            }

                                            public final /* synthetic */ Predicate negate() {
                                                return Predicate$CC.$default$negate(this);
                                            }

                                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                                return Predicate$CC.$default$or(this, predicate);
                                            }

                                            @Override // java.util.function.Predicate
                                            public final boolean test(Object obj) {
                                                lph lphVar2 = cfv.a;
                                                if (((cex) obj).a != 7) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                        })) {
                                            lph lphVar2 = a;
                                            ((lpe) ((lpe) lphVar2.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 341, "AudioPlaybackSourceObserverImpl.java")).v("getMediaStreamInfo(): Fake VOIP start event detected for package: '%s' - skipping playback configuration.", nameForUid);
                                            ((lpe) ((lpe) lphVar2.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 346, "AudioPlaybackSourceObserverImpl.java")).t("getMediaStreamInfo(): Fake VOIP start event detected for uid: '%s' - skipping playback configuration.", clientUid);
                                            it2 = it;
                                            myUid = i;
                                            z4 = z2;
                                            z3 = z;
                                        }
                                    } else {
                                        int size = a2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < size) {
                                                cex cexVar = (cex) a2.get(i2);
                                                lgq lgqVar = a2;
                                                if (cexVar.a == 7 && cexVar.b == clientUid2) {
                                                    break;
                                                }
                                                i2++;
                                                a2 = lgqVar;
                                            } else if (!this.s.isEmpty()) {
                                                cfr cfrVar = (cfr) this.s.get();
                                                if (cfrVar.e == chv.AUDIO_SOURCE_VOIP_CALL) {
                                                    if (c.contains(nameForUid2)) {
                                                        if (cfrVar.d.contains(nameForUid2)) {
                                                            if (cfrVar.b != 0) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (audioPlaybackConfiguration.getPlayerState() == 2) {
                                    if (Objects.equals(this.o.getNameForUid(audioPlaybackConfiguration.getClientUid()), "com.google.android.ims")) {
                                        Iterator it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            AudioPlaybackConfiguration audioPlaybackConfiguration2 = (AudioPlaybackConfiguration) it3.next();
                                            if (audioPlaybackConfiguration2.getAudioAttributes().getUsage() == 15 && Objects.equals(this.o.getNameForUid(audioPlaybackConfiguration2.getClientUid()), "com.google.android.dialer")) {
                                                lph lphVar3 = a;
                                                ((lpe) ((lpe) lphVar3.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isFakeFiVoipStartEvent", 664, "AudioPlaybackSourceObserverImpl.java")).s("isFakeVoipStartEvent(): Fi VOIP and Dialer is capturing voip");
                                                ((lpe) ((lpe) lphVar3.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 354, "AudioPlaybackSourceObserverImpl.java")).s("getMediaStreamInfo() : Fake Fi VOIP start event detected - skipping playback configuration.");
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                i = myUid;
                                it = it2;
                                z = z3;
                                z2 = z4;
                                chvVar2 = chvVar;
                            }
                            if (audioPlaybackConfiguration.getAudioAttributes().getAllowedCapturePolicy() == 3 || (nameForUid != null && this.e.y().contains(nameForUid))) {
                                if (audioPlaybackConfiguration.getPlayerState() == 2) {
                                    ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 364, "AudioPlaybackSourceObserverImpl.java")).x("getMediaStreamInfo(): found opted out stream for pid %d, uid %d.", audioPlaybackConfiguration.getClientPid(), audioPlaybackConfiguration.getClientUid());
                                    if (nameForUid != null) {
                                        if (lhxVar == null) {
                                            lhxVar = new lhx();
                                        }
                                        lhxVar.c(nameForUid);
                                    }
                                    it2 = it;
                                    myUid = i;
                                    z4 = z2;
                                    z3 = true;
                                } else {
                                    it2 = it;
                                    myUid = i;
                                    z4 = z2;
                                    z3 = z;
                                }
                            } else {
                                int playerState = audioPlaybackConfiguration.getPlayerState();
                                if (playerState != 2) {
                                    if (playerState == 3) {
                                        it2 = it;
                                        myUid = i;
                                        z3 = z;
                                        z4 = true;
                                    }
                                } else {
                                    ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 383, "AudioPlaybackSourceObserverImpl.java")).t("getMediaStreamInfo(): found PLAYER_STATE_STARTED for uid %d", audioPlaybackConfiguration.getClientUid());
                                    if (lglVar == null) {
                                        int i3 = lgq.d;
                                        lglVar = new lgl();
                                    }
                                    int streamVolume = this.d.getStreamVolume(audioPlaybackConfiguration.getAudioAttributes().getVolumeControlStream());
                                    cfq a3 = cfr.a();
                                    a3.c(clientUid);
                                    a3.e(0);
                                    a3.b(chvVar2);
                                    a3.f(streamVolume);
                                    if (nameForUid == null) {
                                        lmyVar = lmi.a;
                                    } else {
                                        lmyVar = new lmy(nameForUid);
                                    }
                                    a3.d(lmyVar);
                                    lglVar.h(a3.a());
                                }
                                it2 = it;
                                myUid = i;
                                z4 = z2;
                                z3 = z;
                            }
                        }
                    }
                    if (this.h && this.d.getMode() != 0) {
                        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "getMediaStreamInfo", 285, "AudioPlaybackSourceObserverImpl.java")).K("getMediaStreamInfo(): clientUid: %s, Audio mode (%d) differs from MODE_NORMAL - skipping media usage (%d)", Integer.valueOf(clientUid), Integer.valueOf(this.d.getMode()), Integer.valueOf(usage));
                    }
                    String nameForUid3 = this.o.getNameForUid(clientUid);
                    if (usage == 2) {
                    }
                    chvVar = (chv) n.get(Integer.valueOf(usage));
                    if (chvVar == null) {
                    }
                }
            }
            i = myUid;
            it = it2;
            z = z3;
            z2 = z4;
            it2 = it;
            myUid = i;
            z4 = z2;
            z3 = z;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        cft cftVar = new cft();
        int i4 = lgq.d;
        cftVar.b(lmc.a);
        if (lglVar != null) {
            cftVar.c(0);
            cftVar.b(lglVar.f());
            return cftVar.a();
        } else if (z5) {
            cftVar.c(3);
            cfq a4 = cfr.a();
            a4.c(0);
            a4.e(3);
            a4.b(chv.AUDIO_SOURCE_MEDIA);
            if (lhxVar == null) {
                f = lmi.a;
            } else {
                f = lhxVar.f();
            }
            a4.d(f);
            cftVar.b(lgq.m(a4.a()));
            return cftVar.a();
        } else if (z6) {
            cftVar.c(1);
            return cftVar.a();
        } else {
            cftVar.c(2);
            return cftVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(List list, boolean z) {
        Optional of;
        boolean z2;
        boolean z3;
        int i;
        cfr cfrVar;
        cfu a2 = a(list);
        int i2 = a2.a;
        Optional a3 = a2.a();
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "handlePlaybackConfigChanged", 454, "AudioPlaybackSourceObserverImpl.java")).A("handlePlaybackConfigChanged() - handling state: %s. Can schedule: %s", a2.a, z);
        if (z) {
            if (this.d.getMode() != 3) {
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isUncertainVoipStopEvent", 699, "AudioPlaybackSourceObserverImpl.java")).s("isUncertainVoipStopEvent(): audio mode condition not met, returning false");
            } else if (this.u == 0 && !this.s.isEmpty() && ((cfr) this.s.get()).e == chv.AUDIO_SOURCE_VOIP_CALL) {
                if (i2 == 0 && a3.isPresent() && ((cfr) a3.get()).e == chv.AUDIO_SOURCE_VOIP_CALL) {
                    ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isUncertainVoipStopEvent", 722, "AudioPlaybackSourceObserverImpl.java")).s("isUncertainVoipStopEvent(): current stream state is VOIP and PLAYING, returning false");
                } else {
                    z2 = true;
                    if (!z2 && !a3.isEmpty()) {
                        cfrVar = (cfr) a3.get();
                        if (cfrVar.b == 0 && cfrVar.e == chv.AUDIO_SOURCE_VOIP_CALL) {
                            z3 = cfrVar.d.contains("com.google.android.ims");
                            if (z2 && !z3) {
                                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "maybeSchedulePlaybackConfigChanged", 523, "AudioPlaybackSourceObserverImpl.java")).s("maybeSchedulePlaybackConfigChanged(): uncertain stop event condition not met, returning false");
                            } else {
                                if (!z2) {
                                    i = this.r;
                                } else {
                                    i = 2000;
                                }
                                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "maybeSchedulePlaybackConfigChanged", 530, "AudioPlaybackSourceObserverImpl.java")).t("maybeSchedulePlaybackConfigChanged(): scheduling with delay of %s", i);
                                synchronized (this.f) {
                                    if (this.i) {
                                        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "schedulePlaybackConfigChanged", 555, "AudioPlaybackSourceObserverImpl.java")).s("schedulePlaybackConfigChanged(): already scheduled");
                                    } else {
                                        this.i = true;
                                        this.k = this.p.e(new Callable() { // from class: cfi
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                cfv cfvVar = cfv.this;
                                                synchronized (cfvVar.f) {
                                                    if (cfvVar.k == null) {
                                                        ((lpe) ((lpe) cfv.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "schedulePlaybackConfigChanged", 564, "AudioPlaybackSourceObserverImpl.java")).s("schedulePlaybackConfigChanged(): exiting callback since future was already cancelled");
                                                        return null;
                                                    }
                                                    cfvVar.j.execute(new cfl(cfvVar, 1));
                                                    return null;
                                                }
                                            }
                                        }, i, TimeUnit.MILLISECONDS);
                                    }
                                }
                                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "handlePlaybackConfigChanged", 461, "AudioPlaybackSourceObserverImpl.java")).s("handlePlaybackConfigChanged() - scheduled playbackConfigChanged, returning");
                                return;
                            }
                        }
                    }
                    z3 = false;
                    if (z2) {
                    }
                    if (!z2) {
                    }
                    ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "maybeSchedulePlaybackConfigChanged", 530, "AudioPlaybackSourceObserverImpl.java")).t("maybeSchedulePlaybackConfigChanged(): scheduling with delay of %s", i);
                    synchronized (this.f) {
                    }
                }
            } else {
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "isUncertainVoipStopEvent", 712, "AudioPlaybackSourceObserverImpl.java")).s("isUncertainVoipStopEvent(): no active current stream, returning false");
            }
            z2 = false;
            if (!z2) {
                cfrVar = (cfr) a3.get();
                if (cfrVar.b == 0) {
                    z3 = cfrVar.d.contains("com.google.android.ims");
                    if (z2) {
                    }
                    if (!z2) {
                    }
                    ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "maybeSchedulePlaybackConfigChanged", 530, "AudioPlaybackSourceObserverImpl.java")).t("maybeSchedulePlaybackConfigChanged(): scheduling with delay of %s", i);
                    synchronized (this.f) {
                    }
                }
            }
            z3 = false;
            if (z2) {
            }
            if (!z2) {
            }
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "maybeSchedulePlaybackConfigChanged", 530, "AudioPlaybackSourceObserverImpl.java")).t("maybeSchedulePlaybackConfigChanged(): scheduling with delay of %s", i);
            synchronized (this.f) {
            }
        }
        if (i2 == this.u && (this.s.isEmpty() || a3.isEmpty() || ((cfr) this.s.get()).e == ((cfr) a3.get()).e)) {
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "handlePlaybackConfigChanged", 474, "AudioPlaybackSourceObserverImpl.java")).s("handlePlaybackConfigChanged() - same state, returning");
            return;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    this.t.c(((cfr) a2.b.get(0)).d);
                } else {
                    this.t.e();
                }
            } else {
                this.t.d();
            }
        } else {
            cfa cfaVar = this.t;
            if (((cfr) a3.get()).d.isEmpty()) {
                of = Optional.empty();
            } else {
                of = Optional.of((String) ((cfr) a3.get()).d.iterator().next());
            }
            cfaVar.b(of, ((cfr) a3.get()).c, ((cfr) a3.get()).e, ((cfr) a3.get()).a);
        }
        this.u = i2;
        this.s = a3;
    }

    @Override // defpackage.cfc
    public final void f() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "destroy", 245, "AudioPlaybackSourceObserverImpl.java")).s("destroy(): Stopping listening to audio playback events");
        if (this.h) {
            this.q.d(this.m);
        }
        this.d.unregisterAudioPlaybackCallback(this.l);
        synchronized (this.f) {
            if (this.k != null) {
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "maybeCancelScheduledPlaybackConfigChanged", 751, "AudioPlaybackSourceObserverImpl.java")).s("maybeCancelScheduledPlaybackConfigChanged: cancelling future");
                hgz.at(this.k);
                this.k.cancel(false);
                this.k = null;
                this.i = false;
            }
        }
        this.g.a();
    }

    @Override // defpackage.cfc
    public final void g(cfa cfaVar) {
        Optional of;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioPlaybackSourceObserverImpl", "start", 200, "AudioPlaybackSourceObserverImpl.java")).J("AudioPlaybackSourceObserverImpl.start(): Start listening to audio playback events. Calls enabled: %s. Voip calls enabled: %s", this.h, !this.e.D());
        cfu a2 = a(this.d.getActivePlaybackConfigurations());
        this.t = cfaVar;
        this.u = a2.a;
        Optional a3 = a2.a();
        this.s = a3;
        if (this.h) {
            this.q.b(this.m, this.p);
        }
        this.d.registerAudioPlaybackCallback(this.l, null);
        if (a2.a == 0) {
            if (((cfr) a3.get()).d.isEmpty()) {
                of = Optional.empty();
            } else {
                of = Optional.of((String) ((cfr) a3.get()).d.iterator().next());
            }
            cfaVar.b(of, ((cfr) a3.get()).c, ((cfr) a3.get()).e, ((cfr) a3.get()).a);
        }
    }

    @Override // defpackage.cfc
    public final boolean h() {
        if (a(this.d.getActivePlaybackConfigurations()).a == 0) {
            return true;
        }
        return false;
    }
}
