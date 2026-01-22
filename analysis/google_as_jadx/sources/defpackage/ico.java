package defpackage;

import android.content.AttributionSource;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.media.AudioManager;
import android.os.Process;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: ico  reason: default package */
/* loaded from: classes.dex */
public final class ico {
    public final Object a;

    public ico(AttributionSource attributionSource) {
        this.a = attributionSource;
    }

    public static man h(hpd hpdVar) {
        final huc hucVar = new huc(hpdVar);
        hpdVar.d(lzj.a, new hpb() { // from class: hub
            @Override // defpackage.hpb
            public final void a(hpd hpdVar2) {
                boolean z = ((hph) hpdVar2).c;
                huc hucVar2 = huc.this;
                if (z) {
                    hucVar2.cancel(false);
                } else if (hpdVar2.c()) {
                    hucVar2.d(hpdVar2.b());
                } else {
                    Exception a = hpdVar2.a();
                    if (a != null) {
                        hucVar2.n(a);
                        return;
                    }
                    throw new IllegalStateException();
                }
            }
        });
        return lxz.h(hucVar, hjp.class, new lzc() { // from class: jhh
            @Override // defpackage.lzc
            public final man a(Object obj) {
                hjp hjpVar = (hjp) obj;
                throw new jhg(hjpVar.a.a, hjpVar.getMessage(), hjpVar);
            }
        }, lzj.a);
    }

    private final List k(izd izdVar) {
        List N = obr.N(izdVar);
        for (izd izdVar2 : izdVar.c) {
            N = obr.am(N, k(izdVar2));
        }
        return N;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, lab] */
    public final hve a() {
        return (hve) this.a.a();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    public final hss b(hsm hsmVar) {
        hst hstVar = new hst(hsmVar);
        this.a.put(hsmVar, hstVar);
        return hstVar;
    }

    public final int c() {
        return ((AtomicInteger) this.a).getAndIncrement();
    }

    public final void d(Exception exc) {
        ((hph) this.a).f(exc);
    }

    public final void e(Exception exc) {
        a.x(exc, "Exception must not be null");
        Object obj = this.a;
        hph hphVar = (hph) obj;
        synchronized (hphVar.a) {
            if (((hph) obj).b) {
                return;
            }
            ((hph) obj).b = true;
            ((hph) obj).e = exc;
            hphVar.f.d((hpd) obj);
        }
    }

    public final ApplicationInfo f(String str, int i) {
        return ((Context) this.a).getPackageManager().getApplicationInfo(str, i);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.lang.Object] */
    public final synchronized void g(String str, jis jisVar) {
        this.a.add(new jjh(str, jisVar));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [oot, java.lang.Object] */
    public final Object i(List list, oei oeiVar) {
        Object a = this.a.a(list, oeiVar);
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    public final /* synthetic */ ooa j() {
        return new ont(new jfq(this, null));
    }

    public ico(Object obj) {
        this.a = obj;
    }

    public ico(byte[] bArr, byte[] bArr2) {
        this.a = "Chronicle";
    }

    public ico(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.a = new ooz();
    }

    public ico(char[] cArr) {
        this.a = new hph();
    }

    public ico(byte[] bArr) {
        this.a = new AtomicInteger(1);
    }

    public ico(short[] sArr) {
        this.a = new ArrayList();
    }

    public ico() {
        this.a = new ConcurrentHashMap();
        b(new hsm("Main", 1, true, hso.a)).d(Process.myPid());
    }

    public ico(final huz huzVar) {
        this.a = hgz.W(new lab() { // from class: ibg
            @Override // defpackage.lab
            public final Object a() {
                hve d = huz.this.d();
                if (d == hve.UNDEFINED) {
                    return hve.SHARED_PREFERENCES_ONLY;
                }
                return d;
            }
        });
    }

    public ico(Context context) {
        this.a = context.getApplicationContext();
    }

    public ico(Context context, char[] cArr) {
        this.a = (AudioManager) context.getSystemService("audio");
    }

    public ico(Set set) {
        izd izdVar;
        ogo.e(set, "dtds");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<izd> arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            obr.aA(arrayList, k((izd) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (izd izdVar2 : arrayList) {
            if (linkedHashMap.containsKey(izdVar2.a) && ((izdVar = (izd) linkedHashMap.get(izdVar2.a)) == null || !izdVar.equals(izdVar2))) {
                String str = izdVar2.a;
                throw new IllegalArgumentException("DataTypeDescriptor " + str + " must be unique.");
            }
            linkedHashMap.put(izdVar2.a, izdVar2);
            arrayList2.add(ocn.a);
        }
        this.a = linkedHashMap;
        Collection values = linkedHashMap.values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ogl.i(obr.B(obr.aC(values)), 16));
        for (Object obj : values) {
            linkedHashMap2.put(((izd) obj).d, obj);
        }
    }

    public ico(byte[] bArr, char[] cArr) {
        this.a = new ojc(ode.a, ojd.a);
    }

    public ico(char[] cArr, byte[] bArr) {
        this.a = new ojc(odd.a, ojd.a);
    }
}
