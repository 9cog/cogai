package defpackage;

import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;
import java.util.zip.ZipEntry;
/* compiled from: PG */
/* renamed from: irn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class irn implements lzc {
    public final /* synthetic */ ily a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    private final /* synthetic */ int g;

    public /* synthetic */ irn(osh oshVar, ily ilyVar, ily ilyVar2, iru iruVar, ily ilyVar3, ino inoVar, int i) {
        this.g = i;
        this.b = oshVar;
        this.a = ilyVar;
        this.c = ilyVar2;
        this.d = iruVar;
        this.f = ilyVar3;
        this.e = inoVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Iterator, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                Void r1 = (Void) obj;
                iru iruVar = (iru) this.f;
                ((ilb) iruVar.c).a();
                ?? r5 = this.b;
                if (r5.hasNext()) {
                    ily ilyVar = this.a;
                    Object obj2 = this.d;
                    return ((osh) this.e).g(r5, (ino) this.c, (File) obj2, ilyVar, iruVar);
                }
                return mgb.I(null);
            }
            Void r12 = (Void) obj;
            String str = ((ikq) this.c).b;
            ilh.a();
            ((ilb) ((iru) this.d).c).a();
            Object obj3 = this.e;
            Object obj4 = this.f;
            ((osh) this.b).h(this.a, (ily) obj4, (ino) obj3);
            return mgb.I(null);
        }
        Void r13 = (Void) obj;
        final iru iruVar2 = (iru) this.d;
        Object obj5 = iruVar2.a;
        final osh oshVar = (osh) this.b;
        Object obj6 = oshVar.e;
        ily ilyVar2 = this.a;
        ips ipsVar = (ips) obj6;
        final File f = ipsVar.f(ilyVar2);
        final ily ilyVar3 = (ily) this.c;
        final File f2 = ipsVar.f(ilyVar3);
        irl irlVar = (irl) obj5;
        itd f3 = irlVar.f();
        hgz.at(f3);
        final String str2 = irlVar.b().b;
        ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "unpack", 510, "FetchPipeline.java")).K("Unpacking fetched file %s to staged file %s with unpacker %s", ina.g(f), ina.g(f2), hfc.p(f3));
        final ino f4 = irlVar.d().f();
        ily o = f4.o();
        String str3 = ((ikq) o).b;
        ilh.a();
        hgz.at(str2);
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/ZipUnpacker", "unpack", 75, "ZipUnpacker.java")).K("Unzipping %s from %s to %s", f4, ina.g(f), ina.g(f2));
        if (itd.f(str2)) {
            Object obj7 = this.f;
            final ino inoVar = (ino) this.e;
            final ily ilyVar4 = (ily) obj7;
            return lys.h(mgb.J(lys.h(lxz.h(f3.a.v(f4.o(), new imw() { // from class: isy
                /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
                    if (r1.equals("zip") != false) goto L20;
                 */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #5 {all -> 0x00bb, blocks: (B:3:0x000d, B:40:0x009f, B:4:0x0012, B:39:0x009c, B:14:0x0035, B:8:0x0023, B:11:0x002b, B:15:0x0042, B:17:0x0050, B:19:0x0059, B:34:0x0081, B:38:0x0099, B:35:0x008c, B:36:0x0093, B:37:0x0094, B:18:0x0053), top: B:63:0x000d }] */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: all -> 0x00a7, TryCatch #5 {all -> 0x00bb, blocks: (B:3:0x000d, B:40:0x009f, B:4:0x0012, B:39:0x009c, B:14:0x0035, B:8:0x0023, B:11:0x002b, B:15:0x0042, B:17:0x0050, B:19:0x0059, B:34:0x0081, B:38:0x0099, B:35:0x008c, B:36:0x0093, B:37:0x0094, B:18:0x0053), top: B:63:0x000d }] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[Catch: all -> 0x00a7, TryCatch #5 {all -> 0x00bb, blocks: (B:3:0x000d, B:40:0x009f, B:4:0x0012, B:39:0x009c, B:14:0x0035, B:8:0x0023, B:11:0x002b, B:15:0x0042, B:17:0x0050, B:19:0x0059, B:34:0x0081, B:38:0x0099, B:35:0x008c, B:36:0x0093, B:37:0x0094, B:18:0x0053), top: B:63:0x000d }] */
                /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x0094 A[Catch: all -> 0x00a7, TryCatch #5 {all -> 0x00bb, blocks: (B:3:0x000d, B:40:0x009f, B:4:0x0012, B:39:0x009c, B:14:0x0035, B:8:0x0023, B:11:0x002b, B:15:0x0042, B:17:0x0050, B:19:0x0059, B:34:0x0081, B:38:0x0099, B:35:0x008c, B:36:0x0093, B:37:0x0094, B:18:0x0053), top: B:63:0x000d }] */
                @Override // defpackage.imw
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object a(ilb ilbVar) {
                    int intValue;
                    InputStream ltyVar;
                    final Set set;
                    kzk kzkVar;
                    int hashCode;
                    itc itaVar;
                    FileInputStream fileInputStream = new FileInputStream(f);
                    String str4 = str2;
                    File file = f2;
                    ino inoVar2 = f4;
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                        Object obj8 = inoVar2.n().b.get("padding_bytes");
                        char c = 0;
                        if (obj8 != null) {
                            try {
                                intValue = ((Integer) obj8).intValue();
                            } catch (ClassCastException e) {
                                ilx.d("padding_bytes", "Integer", e);
                            }
                            if (intValue != 0) {
                                ltyVar = bufferedInputStream;
                            } else {
                                long c2 = inoVar2.c() - intValue;
                                int i2 = ltz.a;
                                ltyVar = new lty(bufferedInputStream, c2);
                            }
                            set = (Set) inoVar2.n().a("slice_prefixes_to_keep");
                            if (set != null) {
                                kzkVar = kzl.ALWAYS_TRUE;
                            } else {
                                kzkVar = new kzk() { // from class: isw
                                    @Override // defpackage.kzk
                                    public final boolean a(Object obj9) {
                                        final ZipEntry zipEntry = (ZipEntry) obj9;
                                        return Collection.EL.stream(set).anyMatch(new Predicate() { // from class: isx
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
                                            public final boolean test(Object obj10) {
                                                try {
                                                    return itd.b(zipEntry).startsWith((String) obj10);
                                                } catch (IOException unused) {
                                                    return false;
                                                }
                                            }
                                        });
                                    }
                                };
                            }
                            hashCode = str4.hashCode();
                            if (hashCode == -281254653) {
                                if (hashCode == 120609) {
                                }
                                c = 65535;
                            } else {
                                if (str4.equals("zip_zip")) {
                                    c = 1;
                                }
                                c = 65535;
                            }
                            if (c == 0) {
                                if (c == 1) {
                                    itaVar = new itb(new ita());
                                } else {
                                    throw new IllegalArgumentException("Unsupported scheme.");
                                }
                            } else {
                                itaVar = new ita();
                            }
                            itd.e(ltyVar, file, itaVar, ilbVar, kzkVar);
                            ltyVar.close();
                            bufferedInputStream.close();
                            fileInputStream.close();
                            return null;
                        }
                        intValue = 0;
                        if (intValue != 0) {
                        }
                        set = (Set) inoVar2.n().a("slice_prefixes_to_keep");
                        if (set != null) {
                        }
                        hashCode = str4.hashCode();
                        if (hashCode == -281254653) {
                        }
                        if (c == 0) {
                        }
                        itd.e(ltyVar, file, itaVar, ilbVar, kzkVar);
                        ltyVar.close();
                        bufferedInputStream.close();
                        fileInputStream.close();
                        return null;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }), Throwable.class, new iro(oshVar, ilyVar2, o, f4, 2), oshVar.a), new irn(oshVar, ilyVar2, o, iruVar2, ilyVar3, f4, 1), oshVar.a)), new lzc() { // from class: irs
                @Override // defpackage.lzc
                public final man a(Object obj8) {
                    Void r3 = (Void) obj8;
                    ((ilb) iruVar2.c).a();
                    osh oshVar2 = osh.this;
                    ino inoVar2 = inoVar;
                    oshVar2.i(inoVar2, ilyVar3, ilyVar4);
                    return osh.k(inoVar2);
                }
            }, oshVar.a);
        }
        throw new IllegalArgumentException("Scheme not supported: ".concat(str2));
    }

    public /* synthetic */ irn(osh oshVar, ily ilyVar, ily ilyVar2, iru iruVar, ino inoVar, ily ilyVar3, int i) {
        this.g = i;
        this.b = oshVar;
        this.a = ilyVar;
        this.c = ilyVar2;
        this.d = iruVar;
        this.e = inoVar;
        this.f = ilyVar3;
    }

    public /* synthetic */ irn(osh oshVar, iru iruVar, Iterator it, ino inoVar, File file, ily ilyVar, int i) {
        this.g = i;
        this.e = oshVar;
        this.f = iruVar;
        this.b = it;
        this.c = inoVar;
        this.d = file;
        this.a = ilyVar;
    }
}
