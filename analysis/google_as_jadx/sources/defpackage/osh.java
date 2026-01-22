package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.as.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.scheduling.Task;
/* compiled from: PG */
/* renamed from: osh  reason: default package */
/* loaded from: classes.dex */
public final class osh {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public osh(Context context, avg avgVar, ava avaVar, avg avgVar2, avg avgVar3) {
        ogo.e(context, "context");
        this.d = context;
        this.a = avgVar;
        this.e = avaVar;
        this.c = avgVar2;
        this.b = avgVar3;
    }

    public static final man k(ino inoVar) {
        ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "complete", 736, "FetchPipeline.java")).v("Successfully fetched pack %s", inoVar.o());
        return mgb.I(null);
    }

    private final man o(ino inoVar, File file, ily ilyVar, iru iruVar) {
        Object obj = this.e;
        ily o = inoVar.o();
        if (((ips) obj).a(ilyVar) > 2) {
            return mgb.H(new ink(String.format(Locale.US, "Validation for pack %s has failed more times than maximum allowed of %d", o, 2)));
        }
        return g(((irl) iruVar.a).e().entrySet().iterator(), inoVar, file, ilyVar, iruVar);
    }

    public final int a() {
        return ((oja) this.c).b - ((oja) this.d).b;
    }

    public final Task b(Task task) {
        if (a() == 127) {
            return task;
        }
        if (task.h) {
            ((oja) this.e).b();
        }
        int i = ((oja) this.c).b & 127;
        while (((AtomicReferenceArray) this.a).get(i) != null) {
            Thread.yield();
        }
        ((AtomicReferenceArray) this.a).lazySet(i, task);
        ((oja) this.c).b();
        return null;
    }

    public final Task c() {
        Task task;
        while (true) {
            Object obj = this.d;
            Object obj2 = this.c;
            int i = ((oja) obj).b;
            if (i - ((oja) obj2).b == 0) {
                return null;
            }
            int i2 = i & 127;
            if (((oja) this.d).c(i, i + 1) && (task = (Task) ((AtomicReferenceArray) this.a).getAndSet(i2, null)) != null) {
                if (task.h) {
                    ((oja) this.e).a();
                    boolean z = okk.a;
                }
                return task;
            }
        }
    }

    public final Task d(int i, boolean z) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = i & 127;
        Task task = (Task) ((AtomicReferenceArray) this.a).get(i2);
        if (task == null || task.h != z) {
            return null;
        }
        Object obj = this.a;
        do {
            atomicReferenceArray = (AtomicReferenceArray) obj;
            if (atomicReferenceArray.compareAndSet(i2, task, null)) {
                if (z) {
                    ((oja) this.e).a();
                }
                return task;
            }
        } while (atomicReferenceArray.get(i2) == task);
        return null;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man e(ily ilyVar, ily ilyVar2, ily ilyVar3, iru iruVar) {
        irl irlVar = (irl) iruVar.a;
        ino f = irlVar.d().f();
        File f2 = ((ips) this.e).f(ilyVar);
        if (irlVar.b().b == null) {
            ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "continueWithFetchedFile", 466, "FetchPipeline.java")).v("Pack %s does not require unpacking", f.i());
            return lys.h(o(f, f2, ilyVar, iruVar), new iro(this, f, ilyVar, ilyVar3, 1), this.a);
        }
        return lys.h(o(f, f2, ilyVar, iruVar), new irn(this, ilyVar, ilyVar2, iruVar, f, ilyVar3, 0), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0116  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.concurrent.Executor, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final man f(final iru iruVar) {
        irl irlVar;
        man k;
        irl irlVar2 = (irl) iruVar.a;
        final ino f = irlVar2.d().f();
        final ily o = f.o();
        ing b = irlVar2.b();
        int i = iln.a;
        File f2 = ((ips) this.e).f(o);
        long d = f.d();
        final boolean m = f.m();
        if (m) {
            long a = ((ips) this.e).g.a(f2);
            if (d == a) {
                ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 359, "FetchPipeline.java")).v("Final file %s is already available", o);
                k = k(f);
            } else {
                if (f2.exists()) {
                    irlVar = irlVar2;
                    ((lpe) ((lpe) ilj.c.h()).j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 365, "FetchPipeline.java")).K("Final file %s is found with %d bytes, expected: %d", o.e(), Long.valueOf(a), Long.valueOf(d));
                } else {
                    irlVar = irlVar2;
                }
                final ily b2 = iln.b(o);
                File f3 = ((ips) this.e).f(b2);
                if (m) {
                    long a2 = ((ips) this.e).g.a(f3);
                    if (a2 == d) {
                        ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 389, "FetchPipeline.java")).v("Staged file %s is already available", b2);
                        i(f, b2, o);
                        k = k(f);
                    } else if (f3.exists()) {
                        ((lpe) ((lpe) ilj.c.f()).j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 395, "FetchPipeline.java")).K("Staged file %s is found with %d bytes, expected: %d, will ignore it and re-fetch it.", b2.e(), Long.valueOf(a2), Long.valueOf(d));
                    }
                }
                final ily a3 = iln.a(o, b.b);
                final File f4 = ((ips) this.e).f(a3);
                if (m) {
                    long a4 = ((ips) this.e).g.a(f4);
                    long m2 = hgz.m(f);
                    if (a4 == m2) {
                        ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 414, "FetchPipeline.java")).v("Fetched file %s is available", a3);
                        k = e(a3, b2, o, iruVar);
                    } else if (f4.exists()) {
                        ((lpe) ((lpe) ilj.c.f()).j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 419, "FetchPipeline.java")).K("Fetched file %s is found with %d bytes, expected: %d, will resume fetching with  partial file.", a3.e(), Long.valueOf(a4), Long.valueOf(m2));
                    }
                }
                inj c = irlVar.c();
                ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 429, "FetchPipeline.java")).K("Fetching pack %s to file %s with fetcher %s", f.i(), ina.g(f4), hfc.p(c));
                k = lys.h(mgb.J(c.d(f, irlVar.g(), f4)), new lzc() { // from class: irp
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        iru iruVar2 = iruVar;
                        ini iniVar = (ini) obj;
                        ((ilb) iruVar2.c).a();
                        hgz.at(iniVar);
                        ily ilyVar = a3;
                        String str = iniVar.a;
                        osh oshVar = osh.this;
                        ((ips) oshVar.e).p(ilyVar, str);
                        ino inoVar = f;
                        inc e = inoVar.e();
                        if (e != null) {
                            ((ips) oshVar.e).q(ilyVar, e);
                        }
                        if (m) {
                            oshVar.j(f4, hgz.m(inoVar));
                        }
                        return oshVar.e(ilyVar, b2, o, iruVar2);
                    }
                }, this.a);
            }
        } else {
            irlVar = irlVar2;
            if (f2.exists()) {
                ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 375, "FetchPipeline.java")).v("Final file %s is already available (size verification is off)", o);
                k = k(f);
            }
            final ily b22 = iln.b(o);
            File f32 = ((ips) this.e).f(b22);
            if (m) {
            }
            final ily a32 = iln.a(o, b.b);
            final File f42 = ((ips) this.e).f(a32);
            if (m) {
            }
            inj c2 = irlVar.c();
            ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePack", 429, "FetchPipeline.java")).K("Fetching pack %s to file %s with fetcher %s", f.i(), ina.g(f42), hfc.p(c2));
            k = lys.h(mgb.J(c2.d(f, irlVar.g(), f42)), new lzc() { // from class: irp
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    iru iruVar2 = iruVar;
                    ini iniVar = (ini) obj;
                    ((ilb) iruVar2.c).a();
                    hgz.at(iniVar);
                    ily ilyVar = a32;
                    String str = iniVar.a;
                    osh oshVar = osh.this;
                    ((ips) oshVar.e).p(ilyVar, str);
                    ino inoVar = f;
                    inc e = inoVar.e();
                    if (e != null) {
                        ((ips) oshVar.e).q(ilyVar, e);
                    }
                    if (m) {
                        oshVar.j(f42, hgz.m(inoVar));
                    }
                    return oshVar.e(ilyVar, b22, o, iruVar2);
                }
            }, this.a);
        }
        return lxz.h(k, ink.class, new lzc() { // from class: irq
            @Override // defpackage.lzc
            public final man a(Object obj) {
                iru iruVar2 = iruVar;
                ink inkVar = (ink) obj;
                ino f5 = ((irl) iruVar2.a).d().f();
                ily o2 = f5.o();
                ily a5 = iln.a(o2, f5.k());
                osh oshVar = osh.this;
                int a6 = ((ips) oshVar.e).a(a5);
                if (a6 <= 2) {
                    ((lpe) ((lpe) ilj.c.f()).j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePackMaybeRetry", 319, "FetchPipeline.java")).K("Retrying fetching pack %s after validation failure, counts: %d, maxAllowed: %d", o2.e(), Integer.valueOf(a6), 2);
                    ((ips) oshVar.e).r(a5, its.INVALID_PACK, false);
                    return oshVar.f(iruVar2);
                }
                ((lpe) ((lpe) ilj.c.f()).j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "fetchOnePackMaybeRetry", 334, "FetchPipeline.java")).z("Max validation retry count of %d met for pack %s, failing fetch", a6, o2.e());
                return mgb.H(inkVar);
            }
        }, this.a);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man g(Iterator it, final ino inoVar, final File file, ily ilyVar, iru iruVar) {
        if (!it.hasNext()) {
            return mgb.I(null);
        }
        ily o = inoVar.o();
        Map.Entry entry = (Map.Entry) it.next();
        iqn iqnVar = (iqn) entry.getValue();
        final String str = (String) entry.getKey();
        ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "runValidators", 633, "FetchPipeline.java")).K("Validating fetched file %s with validator %s and scheme %s", ina.g(file), hfc.p(iqnVar), str);
        hgz.at(str);
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/ChecksumValidator", "validate", 114, "ChecksumValidator.java")).G("Validating checksum for pack %s using scheme %s", inoVar.o().e(), str);
        return mgb.J(lys.h(lxz.h(iqnVar.a.v(inoVar.o(), new imw() { // from class: iqm
            /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
                if (r4.isEmpty() == false) goto L8;
             */
            @Override // defpackage.imw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a(ilb ilbVar) {
                String substring;
                ino inoVar2 = ino.this;
                Set c = inoVar2.n().c();
                String str2 = str;
                if (c.contains(iqn.b(str2))) {
                    String b = iqn.b(str2);
                    substring = inoVar2.n().b(b, null);
                    if (substring == null) {
                        throw new ili(String.format(Locale.US, "Manifest for pack %s is missing expected extra '%s'", inoVar2, b));
                    }
                } else {
                    int i = iqe.a;
                    String i2 = inoVar2.i();
                    int indexOf = i2.indexOf(95);
                    if (indexOf > 0) {
                        substring = i2.substring(indexOf + 1);
                    }
                    throw new ili(String.format(Locale.US, "The pack name '%s' does not contain a checksum.", i2));
                }
                iqo p = hgz.p(str2);
                if (p != null) {
                    File file2 = file;
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        String a = p.a(fileInputStream, ilbVar);
                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/Checksummers", "calculate", 64, "Checksummers.java")).K("Calculated checksum of file %s using %s: %s", ina.g(file2), p, a);
                        fileInputStream.close();
                        if (ina.n(a).equalsIgnoreCase(ina.n(substring))) {
                            return null;
                        }
                        String format = String.format(Locale.US, "Pack %s checksum validation failed, expected: %s, actual: %s", inoVar2, substring, a);
                        inoVar2.o();
                        throw new ink(format);
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                throw new IllegalStateException(String.format(Locale.US, "Unsupported validation scheme %s for pack %s", str2, inoVar2));
            }
        }), Throwable.class, new iro(this, ilyVar, o, inoVar, 0), this.a), new irn(this, iruVar, it, inoVar, file, ilyVar, 2), this.a));
    }

    public final void h(ily ilyVar, ily ilyVar2, ino inoVar) {
        ips ipsVar = (ips) this.e;
        File f = ipsVar.f(ilyVar);
        File f2 = ipsVar.f(ilyVar2);
        ipsVar.p(ilyVar2, ipsVar.i(ilyVar));
        inc e = inoVar.e();
        if (e != null) {
            ((ips) this.e).q(ilyVar2, e);
        }
        if (inoVar.m()) {
            j(f2, inoVar.d());
        }
        if (!ilyVar.equals(ilyVar2) && f.exists()) {
            Object obj = this.e;
            ips ipsVar2 = (ips) obj;
            ipsVar2.g.b(((ikq) ilyVar).a, ipsVar2.g(ilyVar), its.DELETE_FETCHED);
        }
    }

    public final void i(ino inoVar, ily ilyVar, ily ilyVar2) {
        ips ipsVar = (ips) this.e;
        File f = ipsVar.f(ilyVar2);
        File f2 = ipsVar.f(ilyVar);
        h(iln.a(inoVar.o(), inoVar.k()), ilyVar, inoVar);
        ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "unstage", 683, "FetchPipeline.java")).K("Unstaging pack %s from staged file %s to final file %s", inoVar.o(), ina.g(f2), ina.g(f));
        ((ips) this.e).r(ilyVar2, its.INVALID_UNSTAGED_FILE, false);
        ips ipsVar2 = (ips) this.e;
        ipsVar2.p(ilyVar2, ipsVar2.i(ilyVar));
        inc e = inoVar.e();
        if (e != null) {
            ((ips) this.e).q(ilyVar2, e);
        }
        if (f2.renameTo(f)) {
            synchronized (this) {
            }
            return;
        }
        String obj = f2.toString();
        String obj2 = f.toString();
        throw new IOException("Failed to rename staged file " + obj + " to " + obj2);
    }

    public final void j(File file, long j) {
        if (file.exists()) {
            long a = ((ips) this.e).g.a(file);
            if (a == j) {
                return;
            }
            String obj = file.toString();
            throw new irw("File " + obj + " does not have the expected size: " + j + ", actual: " + a);
        }
        throw new irw(bfn.c(file, "File ", " does not exist"));
    }

    public final String l(EnumMap enumMap, chz chzVar, Locale locale) {
        Integer num = (Integer) enumMap.get(chzVar);
        if (num == null) {
            return "";
        }
        return ws.t((Context) this.e, locale, num.intValue());
    }

    public final String m(chz chzVar, Locale locale, boolean z) {
        if (z) {
            return l((EnumMap) this.b, chzVar, locale);
        }
        return l((EnumMap) this.c, chzVar, locale);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    public final void n(String str, Object obj) {
        ogo.e(str, "key");
        this.b.put(str, obj);
        ope opeVar = (ope) this.e.get(str);
        if (opeVar != null) {
            opeVar.d(obj);
        }
        ope opeVar2 = (ope) this.a.get(str);
        if (opeVar2 == null) {
            return;
        }
        opeVar2.d(obj);
    }

    public osh(bci bciVar, bcj bcjVar, bcj bcjVar2, bcj bcjVar3, bcj bcjVar4) {
        this.e = bciVar;
        this.c = bcjVar;
        this.a = bcjVar2;
        this.d = bcjVar3;
        this.b = bcjVar4;
    }

    public osh(Context context) {
        EnumMap enumMap = new EnumMap(chz.class);
        this.d = enumMap;
        EnumMap enumMap2 = new EnumMap(chz.class);
        this.a = enumMap2;
        EnumMap enumMap3 = new EnumMap(chz.class);
        this.c = enumMap3;
        EnumMap enumMap4 = new EnumMap(chz.class);
        this.b = enumMap4;
        this.e = context;
        enumMap.put((EnumMap) chz.APPLAUSE, (chz) Integer.valueOf((int) R.string.captions_sound_event_applause));
        enumMap.put((EnumMap) chz.CHEERING, (chz) Integer.valueOf((int) R.string.captions_sound_event_cheering));
        enumMap.put((EnumMap) chz.CLAPPING, (chz) Integer.valueOf((int) R.string.captions_sound_event_clapping));
        enumMap.put((EnumMap) chz.LAUGHTER, (chz) Integer.valueOf((int) R.string.captions_sound_event_laughter));
        enumMap.put((EnumMap) chz.MUSIC, (chz) Integer.valueOf((int) R.string.captions_sound_event_music));
        enumMap2.put((EnumMap) chz.MUSIC, (chz) Integer.valueOf((int) R.string.captions_ambient_sound_event_music));
        enumMap2.put((EnumMap) chz.CHEERING, (chz) Integer.valueOf((int) R.string.captions_ambient_sound_event_cheering));
        enumMap2.put((EnumMap) chz.SCREAMING, (chz) Integer.valueOf((int) R.string.captions_ambient_sound_event_screaming));
        enumMap2.put((EnumMap) chz.SINGING, (chz) Integer.valueOf((int) R.string.captions_ambient_sound_event_singing));
        enumMap2.put((EnumMap) chz.APPLAUSE, (chz) Integer.valueOf((int) R.string.captions_ambient_sound_event_applause));
        enumMap2.put((EnumMap) chz.CLAPPING, (chz) Integer.valueOf((int) R.string.captions_ambient_sound_event_clapping));
        enumMap3.put((EnumMap) chz.LAUGHTER, (chz) Integer.valueOf((int) R.string.captions_sound_event_laughter_vocal_burst));
        enumMap3.put((EnumMap) chz.COUGH, (chz) Integer.valueOf((int) R.string.captions_sound_event_cough_vocal_burst));
        enumMap3.put((EnumMap) chz.CRY, (chz) Integer.valueOf((int) R.string.captions_sound_event_crying_vocal_burst));
        enumMap3.put((EnumMap) chz.GASP, (chz) Integer.valueOf((int) R.string.captions_sound_event_gasp_vocal_burst));
        enumMap3.put((EnumMap) chz.GROAN, (chz) Integer.valueOf((int) R.string.captions_sound_event_groan_vocal_burst));
        enumMap3.put((EnumMap) chz.PANT, (chz) Integer.valueOf((int) R.string.captions_sound_event_pant_vocal_burst));
        enumMap3.put((EnumMap) chz.SIGH, (chz) Integer.valueOf((int) R.string.captions_sound_event_sigh_vocal_burst));
        enumMap3.put((EnumMap) chz.SNORT, (chz) Integer.valueOf((int) R.string.captions_sound_event_snort_vocal_burst));
        enumMap4.put((EnumMap) chz.LAUGHTER, (chz) Integer.valueOf((int) R.string.captions_sound_event_laughter_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.COUGH, (chz) Integer.valueOf((int) R.string.captions_sound_event_cough_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.CRY, (chz) Integer.valueOf((int) R.string.captions_sound_event_crying_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.GASP, (chz) Integer.valueOf((int) R.string.captions_sound_event_gasp_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.GROAN, (chz) Integer.valueOf((int) R.string.captions_sound_event_groan_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.PANT, (chz) Integer.valueOf((int) R.string.captions_sound_event_pant_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.SIGH, (chz) Integer.valueOf((int) R.string.captions_sound_event_sigh_vocal_burst_plural));
        enumMap4.put((EnumMap) chz.SNORT, (chz) Integer.valueOf((int) R.string.captions_sound_event_snort_vocal_burst_plural));
    }

    public osh(Map map) {
        ogo.e(map, "initialState");
        this.b = obr.H(map);
        this.c = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.a = new LinkedHashMap();
        this.d = new aje() { // from class: acl
            /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map, java.lang.Object] */
            @Override // defpackage.aje
            public final Bundle a() {
                ocb[] ocbVarArr;
                osh oshVar = osh.this;
                for (Map.Entry entry : obr.G(oshVar.a).entrySet()) {
                    oshVar.n((String) entry.getKey(), ((ope) entry.getValue()).c());
                }
                for (Map.Entry entry2 : obr.G(oshVar.c).entrySet()) {
                    oshVar.n((String) entry2.getKey(), ((aje) entry2.getValue()).a());
                }
                ?? r5 = oshVar.b;
                if (r5.isEmpty()) {
                    ocbVarArr = new ocb[0];
                } else {
                    ArrayList arrayList = new ArrayList(r5.size());
                    for (Map.Entry entry3 : r5.entrySet()) {
                        arrayList.add(new ocb((String) entry3.getKey(), entry3.getValue()));
                    }
                    ocbVarArr = (ocb[]) arrayList.toArray(new ocb[0]);
                }
                Bundle z = wl.z((ocb[]) Arrays.copyOf(ocbVarArr, ocbVarArr.length));
                ajh.a(z);
                return z;
            }
        };
    }

    public /* synthetic */ osh(byte[] bArr, byte[] bArr2) {
        this(odd.a);
    }

    public osh(Collection collection, ede edeVar, efu efuVar) {
        int i = lgq.d;
        lgl lglVar = new lgl();
        lhx lhxVar = new lhx();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            gbc gbcVar = (gbc) it.next();
            if (gbcVar.i.isEmpty() || gbcVar.i.contains(efuVar.a)) {
                lglVar.h(new fhq(gbcVar, edeVar));
                lhxVar.i(gbcVar.e);
                Set f = dor.f(dor.o(gbcVar.c, edeVar));
                hashSet.addAll(f);
                if (gbcVar.f) {
                    hashSet2.addAll(f);
                }
                hashSet3.addAll(dor.f(dor.o(gbcVar.d, edeVar)));
            }
        }
        this.e = lglVar.f();
        this.c = lhxVar.f();
        this.b = lgq.j(hashSet);
        this.d = lgq.j(hashSet2);
        this.a = lgq.j(hashSet3);
    }

    public osh(ips ipsVar, maq maqVar, pac pacVar) {
        this.c = new HashMap();
        this.d = new ilm(lzj.a);
        this.e = ipsVar;
        this.a = maqVar;
        this.b = pacVar;
    }

    public osh(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5, byte[] bArr) {
        obtVar.getClass();
        this.b = obtVar;
        obtVar2.getClass();
        this.a = obtVar2;
        obtVar3.getClass();
        this.e = obtVar3;
        obtVar4.getClass();
        this.c = obtVar4;
        obtVar5.getClass();
        this.d = obtVar5;
    }

    public osh(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5) {
        obtVar.getClass();
        this.e = obtVar;
        obtVar2.getClass();
        this.d = obtVar2;
        obtVar3.getClass();
        this.c = obtVar3;
        obtVar4.getClass();
        this.b = obtVar4;
        obtVar5.getClass();
        this.a = obtVar5;
    }

    public osh() {
        this.a = new AtomicReferenceArray(128);
        this.b = new ojc(null, ojd.a);
        this.c = new oja(0, ojd.a);
        ojd ojdVar = ojd.a;
        this.d = new oja(0, ojdVar);
        this.e = new oja(0, ojdVar);
    }
}
