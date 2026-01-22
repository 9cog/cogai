package defpackage;

import android.content.Context;
import j$.util.Collection;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: juo  reason: default package */
/* loaded from: classes.dex */
public final class juo implements juq {
    public static final lob a = lob.m("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer");
    public final jtf b;
    public final mar c;
    public final mar d;
    public final hqe e;
    public final kzi f;
    public final mnj g;
    public final boolean h;
    public final int i;
    public final mxk j;
    public final jut k;
    public final jur l;
    public final lhz m;
    public final kzi n;
    public final kzi o;
    public final kzi p;
    public final kzi q;
    public final kzi r;
    public final jtg s;
    public final Context t;
    public int u;
    public final AtomicBoolean v = new AtomicBoolean(false);
    public hqd w;
    public final ggp x;
    public final bdy y;
    public final par z;

    static {
        mra.a(10L);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, hdy] */
    public juo(Context context, ggp ggpVar, jtf jtfVar, mar marVar, mar marVar2, hqe hqeVar, kzi kziVar, par parVar, Map map, Map map2, kzi kziVar2, kzi kziVar3, kzi kziVar4, kzi kziVar5, jut jutVar, jur jurVar, jtg jtgVar) {
        lhz lhzVar;
        String str;
        this.t = context;
        this.x = ggpVar;
        this.h = ((git) ggpVar.a.f()).k;
        mns createBuilder = mnj.a.createBuilder();
        long j = ((git) ggpVar.a.f()).j;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((mnj) createBuilder.b).b = j;
        this.g = (mnj) createBuilder.m();
        this.i = ((git) ggpVar.a.f()).t;
        this.j = ((git) ggpVar.a.f()).m;
        this.b = jtfVar;
        this.y = new bdy((char[]) null, (byte[]) null);
        this.c = marVar;
        this.d = marVar2;
        this.e = hqeVar;
        this.f = kziVar;
        this.z = parVar;
        if (!jutVar.s && !c(jutVar)) {
            lhzVar = lmi.a;
        } else {
            lhzVar = (lhz) Collection.EL.stream(map.values()).map(new jud(0)).collect(led.b);
        }
        this.m = lhzVar;
        if (c(jutVar)) {
            str = "smart_dictation";
        } else {
            str = jutVar.s ? "ANDROID_SPEECH_API" : "";
        }
        this.n = kzi.g((obt) map2.get(str)).a(new jue(0));
        this.o = kziVar2;
        this.p = kziVar3;
        this.q = kziVar4;
        this.r = kziVar5;
        this.k = jutVar;
        this.l = jurVar;
        this.s = jtgVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(man manVar, String str, Object[] objArr) {
        try {
            mgb.P(manVar);
        } catch (CancellationException unused) {
        } catch (ExecutionException e) {
            ((lnz) ((lnz) ((lnz) a.g()).i(e.getCause())).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer", "logFutureOnFailure", 1038, "SodaSpeechRecognizer.java")).R(str, objArr);
        }
    }

    public static void b(final man manVar, final String str, final Object... objArr) {
        manVar.c(new Runnable() { // from class: jtz
            @Override // java.lang.Runnable
            public final void run() {
                juo.a(man.this, str, objArr);
            }
        }, lzj.a);
    }

    public static boolean c(jut jutVar) {
        d(jutVar);
        if (jutVar.q.equals("smart_dictation")) {
            return true;
        }
        return false;
    }

    public static int d(jut jutVar) {
        if (jutVar.A != 0) {
            return 21;
        }
        throw null;
    }
}
