package defpackage;

import android.content.Context;
import android.graphics.Rect;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.libraries.mdi.download.workmanager.workers.PeriodicWorker;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: icq  reason: default package */
/* loaded from: classes.dex */
public final class icq {
    public final Object a;
    public final Object b;

    public icq() {
        throw null;
    }

    public static final gvq i(bqq bqqVar, hdg hdgVar) {
        mfm e = grx.e(bqqVar, hdgVar);
        gvq gvqVar = gvq.a;
        nqj nqjVar = new nqj(null, null, null);
        nqjVar.i(Optional.of(hdgVar));
        nqjVar.k((String) grx.g(hdgVar).orElse(""));
        nqjVar.j(Optional.of(e));
        return nqjVar.h();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void a(String str) {
        int i = iey.a;
        ask askVar = (ask) aaw.c((Context) this.a);
        xm xmVar = askVar.c.i;
        ?? r1 = askVar.j.d;
        ogo.d(r1, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        aaw.f(xmVar, "CancelWorkByName_".concat(str), r1, new axp(str, askVar, 0));
    }

    public final void b(final String str, final long j, final int i, kzi kziVar) {
        int i2 = iey.a;
        kza kzaVar = new kza() { // from class: ihh
            @Override // defpackage.kza
            public final Object a(Object obj) {
                long j2;
                boolean z;
                ihg ihgVar = (ihg) obj;
                mpf mpfVar = ihgVar.b;
                String str2 = str;
                if (mpfVar.containsKey(str2)) {
                    j2 = ((Long) mpfVar.get(str2)).longValue();
                } else {
                    j2 = -1;
                }
                int i3 = i;
                long j3 = j;
                icq icqVar = icq.this;
                if (j3 != j2) {
                    z = true;
                } else {
                    z = false;
                }
                icqVar.c(str2, j3, i3, z);
                if (z) {
                    mns builder = ihgVar.toBuilder();
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    ((ihg) builder.b).a().remove(str2);
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    ((ihg) builder.b).a().put(str2, Long.valueOf(j3));
                    return (ihg) builder.m();
                }
                return ihgVar;
            }
        };
        knj.E(((kas) this.b).b(kzaVar, lzj.a), new ihi(this, str, j, i), lzj.a);
    }

    public final void c(String str, long j, int i, boolean z) {
        apu apuVar;
        aqe aqeVar = new aqe(PeriodicWorker.class, j, TimeUnit.SECONDS);
        aqeVar.b(str);
        String str2 = axv.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i2 = i - 1;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 != 2) {
                apuVar = apu.UNMETERED;
            } else {
                apuVar = apu.NOT_REQUIRED;
            }
        } else {
            apuVar = apu.CONNECTED;
        }
        ogo.e(apuVar, "networkType");
        aqeVar.c(xm.g(true, new axv((byte[]) null), apuVar, false, linkedHashSet));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xm.f("MDD_TASK_TAG_KEY", str, linkedHashMap);
        aqeVar.b.e = xm.d(linkedHashMap);
        nzn d = aqeVar.d();
        Object obj = this.a;
        if (true == z) {
            i3 = 3;
        }
        aaw.c((Context) obj).b(str, i3, d);
    }

    public final boolean d() {
        for (boolean z : (boolean[]) this.b) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map, java.lang.Object] */
    public final void e(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.b) {
            hashMap = new HashMap((Map) this.b);
        }
        synchronized (this.a) {
            hashMap2 = new HashMap((Map) this.a);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).D();
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((ico) entry2.getKey()).e(new hjp(status));
            }
        }
    }

    public final long f(hdg hdgVar, hdg hdgVar2) {
        Optional of;
        final List h = h(hdgVar);
        final List h2 = h(hdgVar2);
        int size = h.size();
        int size2 = h2.size();
        int min = Math.min(size, size2);
        int i = 0;
        int i2 = 1;
        while (i2 <= min) {
            int i3 = (((min - i2) + 1) / 2) + i2;
            if (Objects.equals(h.get(size - i3), h2.get(size2 - i3))) {
                i2 = i3 + 1;
                i = i3;
            } else {
                min = i3 - 1;
            }
        }
        if (i == 0) {
            of = Optional.empty();
        } else {
            of = Optional.of((hdg) h.get(size - i));
        }
        return ((Long) of.map(new Function() { // from class: gzo
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                hdg hdgVar3 = (hdg) obj;
                return Long.valueOf(h.indexOf(hdgVar3) + h2.indexOf(hdgVar3));
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(Long.MAX_VALUE)).longValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [bra, java.lang.Object] */
    public final hdg g(String str) {
        return this.a.c(str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [bra, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public final List h(hdg hdgVar) {
        if (!this.b.containsKey(hdgVar)) {
            ArrayList arrayList = new ArrayList();
            hdg hdgVar2 = hdgVar;
            while (hdgVar2 != null && !arrayList.contains(hdgVar2)) {
                arrayList.add(hdgVar2);
                String c = hdgVar2.c();
                if (c != null) {
                    hdgVar2 = this.a.c(c);
                } else {
                    hdgVar2 = null;
                }
            }
            this.b.put(hdgVar, lgq.j(arrayList));
        }
        return (List) this.b.get(hdgVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map, java.lang.Object] */
    public final synchronized Optional j(String str) {
        if (!hgz.ay(str) && this.b.containsKey(str)) {
            return Optional.ofNullable((bpp) this.a.get((String) this.b.get(str)));
        }
        return Optional.empty();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map, java.lang.Object] */
    public final synchronized void k(String str, String str2) {
        if (!hgz.ay(str) && !hgz.ay(str2)) {
            this.b.put(str, str2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
    public final synchronized void l(bpp bppVar) {
        Optional map = Optional.ofNullable(bppVar.a).map(new Function() { // from class: gpb
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((CharSequence) obj).toString();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (map.isPresent()) {
            this.a.put((String) map.get(), bppVar);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, mar] */
    public final glx m(ni niVar) {
        return (glx) new acj(niVar, new glu((oan) this.a, this.b)).a(glx.class);
    }

    public icq(Object obj, Object obj2) {
        this.b = obj;
        this.a = obj2;
    }

    public icq(String str, hie hieVar) {
        this.a = "Phenotype.API";
        this.b = hieVar;
    }

    public icq(String str, boolean[] zArr) {
        this.a = str;
        this.b = zArr;
    }

    public icq(Set set, ftc ftcVar) {
        ogo.e(set, "downstreamListeners");
        ogo.e(ftcVar, "flags");
        this.a = set;
        this.b = ftcVar;
    }

    public icq(oan oanVar, mar marVar) {
        this.a = oanVar;
        this.b = marVar;
    }

    public icq(jsb jsbVar) {
        this.b = new AtomicBoolean();
        this.a = jsbVar;
    }

    public icq(byte[] bArr) {
        this.b = new Rect();
        this.a = new Rect();
    }

    public icq(byte[] bArr, byte[] bArr2) {
        this.b = new gpc();
        this.a = new gpc();
    }

    public icq(char[] cArr) {
        this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
        this.a = DesugarCollections.synchronizedMap(new WeakHashMap());
    }

    public icq(Context context) {
        this.b = new jxv();
        hfc.B(context != null, "Context cannot be null", new Object[0]);
        this.a = context.getApplicationContext();
    }

    public icq(bra braVar) {
        this.b = new HashMap();
        this.a = braVar;
    }

    public icq(kzi kziVar, lab labVar) {
        this.a = kziVar;
        this.b = hgz.W(labVar);
    }

    public icq(Context context, kas kasVar) {
        this.a = context.getApplicationContext();
        this.b = kasVar;
    }
}
