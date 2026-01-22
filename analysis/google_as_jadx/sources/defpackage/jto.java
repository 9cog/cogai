package defpackage;

import android.content.Context;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jto  reason: default package */
/* loaded from: classes.dex */
public final class jto {
    public static final lob a = lob.m("com/google/android/libraries/speech/transcription/recognition/RecognitionClient");
    public final mar b;
    public final jut c;
    public final jtg d;
    public final jur e;
    public final juu f;
    public final juq g;
    public final icq h;

    /* JADX WARN: Type inference failed for: r1v1, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [obt, java.lang.Object] */
    public jto(icq icqVar, mar marVar, bdy bdyVar, nzn nznVar, jut jutVar, jtg jtgVar, jur jurVar) {
        this.h = icqVar;
        this.b = marVar;
        this.c = jutVar;
        this.d = jtgVar;
        this.e = jurVar;
        jtn jtnVar = new jtn(this);
        csx csxVar = (csx) nznVar.c.a();
        csxVar.getClass();
        mar marVar2 = (mar) nznVar.a.a();
        marVar2.getClass();
        mar marVar3 = (mar) nznVar.b.a();
        marVar3.getClass();
        this.f = new gil(csxVar, marVar2, marVar3, jutVar, jtnVar);
        jup jupVar = (jup) bdyVar.a;
        Context context = (Context) jupVar.a.a();
        context.getClass();
        ggp ggpVar = (ggp) jupVar.b.a();
        ggpVar.getClass();
        jtf jtfVar = (jtf) jupVar.c.a();
        jtfVar.getClass();
        mar marVar4 = (mar) jupVar.d.a();
        marVar4.getClass();
        mar marVar5 = (mar) jupVar.e.a();
        marVar5.getClass();
        hqe hqeVar = (hqe) jupVar.f.a();
        hqeVar.getClass();
        ((gmy) jupVar.g.a()).getClass();
        par parVar = (par) jupVar.i.a();
        parVar.getClass();
        Map map = (Map) jupVar.k.a();
        map.getClass();
        this.g = new juo(context, ggpVar, jtfVar, marVar4, marVar5, hqeVar, (kzi) ((nee) jupVar.h).a, parVar, (Map) ((nee) jupVar.j).a, map, (kzi) ((nee) jupVar.l).a, (kzi) ((nee) jupVar.m).a, (kzi) ((nee) jupVar.n).a, (kzi) ((nee) jupVar.o).a, jutVar, jtnVar, jtnVar);
    }

    public static boolean b(jsz jszVar) {
        if (jszVar.c.size() != 0 && !((String) jszVar.c.get(0)).isEmpty()) {
            return false;
        }
        return true;
    }

    public final void a() {
        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient", "cancel", 90, "RecognitionClient.java")).s("#cancel");
        this.f.d();
        juq juqVar = this.g;
        jum jumVar = new jum(juqVar, 1);
        juo juoVar = (juo) juqVar;
        juo.b(juoVar.y.o(jumVar, juoVar.c), "Failed call #cancel", new Object[0]);
    }

    public final boolean c() {
        if (this.c.h.isEmpty() && !this.c.n) {
            return true;
        }
        return false;
    }
}
