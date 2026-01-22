package defpackage;
/* compiled from: PG */
/* renamed from: dgb  reason: default package */
/* loaded from: classes.dex */
public final class dgb implements dch {
    public static final lph a = flc.a;
    final maq b;
    private man c;
    private final csx d;

    public dgb(maq maqVar, csx csxVar) {
        this.b = maqVar;
        this.d = csxVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [obt, java.lang.Object] */
    @Override // defpackage.dch
    public final synchronized void a(lgq lgqVar, dcg dcgVar) {
        if (this.c != null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl", "start", 49, "VoiceCallAudioTeeImpl.java")).s("start(): Asked to start VoiceCallAudioTee, but was already running");
            return;
        }
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl", "start", 53, "VoiceCallAudioTeeImpl.java")).s("start(): Starting AudioTee for voice calls");
        dfz dfzVar = new dfz(this);
        maq maqVar = this.b;
        csx csxVar = this.d;
        ((dor) csxVar.a.a()).getClass();
        Integer num = (Integer) csxVar.b.a();
        num.getClass();
        man b = maqVar.b(new dga(new dfy(num.intValue()), lgqVar, dcgVar));
        this.c = b;
        mgb.Q(b, dfzVar, this.b);
    }

    @Override // defpackage.dch
    public final synchronized void b() {
        man manVar = this.c;
        if (manVar == null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl", "stop", 83, "VoiceCallAudioTeeImpl.java")).s("stop(): Asked to stop AudioTee, but was not running");
            return;
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl", "stop", 87, "VoiceCallAudioTeeImpl.java")).s("stop(): Stopping AudioTee");
        manVar.cancel(true);
        this.c = null;
    }
}
