package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: hzv  reason: default package */
/* loaded from: classes.dex */
public final class hzv {
    public final Context a;
    public final iet b;
    public final hzw c;
    public final icb d;
    public final Executor e;
    public final kzi f;
    public final kzi g;
    public final huz h;
    public final hfc i;
    public final nzn j;
    public final ggp k = new ggp((byte[]) null, (byte[]) null);
    private final Executor l;

    public hzv(Context context, iet ietVar, hzw hzwVar, icb icbVar, hfc hfcVar, Executor executor, kzi kziVar, nzn nznVar, kzi kziVar2, huz huzVar, Executor executor2) {
        this.a = context;
        this.b = ietVar;
        this.c = hzwVar;
        this.d = icbVar;
        this.i = hfcVar;
        this.e = executor;
        this.l = executor2;
        this.f = kziVar;
        this.j = nznVar;
        this.g = kziVar2;
        this.h = huzVar;
    }

    public static void A(int i, iet ietVar, hvj hvjVar) {
        ietVar.l(i, hvjVar.d, hvjVar.f, hvjVar.s, hvjVar.t);
    }

    public static void B(iet ietVar, hvj hvjVar, hvh hvhVar, int i) {
        mns createBuilder = lwr.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        lwr lwrVar = (lwr) createBuilder.b;
        lwrVar.c = lre.r(i);
        lwrVar.b |= 1;
        String str = hvjVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwr lwrVar2 = (lwr) mnzVar;
        str.getClass();
        lwrVar2.b |= 2;
        lwrVar2.d = str;
        int i2 = hvjVar.f;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        lwr lwrVar3 = (lwr) mnzVar2;
        lwrVar3.b |= 4;
        lwrVar3.e = i2;
        long j = hvjVar.s;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwr lwrVar4 = (lwr) mnzVar3;
        lwrVar4.b |= 128;
        lwrVar4.i = j;
        String str2 = hvjVar.t;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        lwr lwrVar5 = (lwr) mnzVar4;
        str2.getClass();
        lwrVar5.b |= 256;
        lwrVar5.j = str2;
        String str3 = hvhVar.c;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        lwr lwrVar6 = (lwr) createBuilder.b;
        str3.getClass();
        lwrVar6.b |= 8;
        lwrVar6.f = str3;
        ietVar.e((lwr) createBuilder.m());
    }

    public static kzi a(hvj hvjVar, hvj hvjVar2) {
        if (hvjVar2.s == hvjVar.s) {
            if (hvjVar2.t.equals(hvjVar.t)) {
                if (hvjVar2.f != hvjVar.f) {
                    return kzi.h(lxj.NEW_VERSION_NUMBER);
                }
                if (s(hvjVar, hvjVar2)) {
                    mmm mmmVar = hvjVar2.h;
                    if (mmmVar == null) {
                        mmmVar = mmm.a;
                    }
                    mmm mmmVar2 = hvjVar.h;
                    if (mmmVar2 == null) {
                        mmmVar2 = mmm.a;
                    }
                    if (mmmVar.equals(mmmVar2)) {
                        if (hvjVar2.k == hvjVar.k) {
                            if (hvjVar2.l == hvjVar.l) {
                                hvl hvlVar = hvjVar2.m;
                                if (hvlVar == null) {
                                    hvlVar = hvl.a;
                                }
                                hvl hvlVar2 = hvjVar.m;
                                if (hvlVar2 == null) {
                                    hvlVar2 = hvl.a;
                                }
                                if (hvlVar.equals(hvlVar2)) {
                                    int C = a.C(hvjVar2.j);
                                    int i = 1;
                                    if (C == 0) {
                                        C = 1;
                                    }
                                    int C2 = a.C(hvjVar.j);
                                    if (C2 == 0) {
                                        C2 = 1;
                                    }
                                    if (C == C2) {
                                        int m = gsc.m(hvjVar2.r);
                                        if (m == 0) {
                                            m = 1;
                                        }
                                        int m2 = gsc.m(hvjVar.r);
                                        if (m2 != 0) {
                                            i = m2;
                                        }
                                        if (m == i) {
                                            osm osmVar = hvjVar2.v;
                                            if (osmVar == null) {
                                                osmVar = osm.a;
                                            }
                                            osm osmVar2 = hvjVar.v;
                                            if (osmVar2 == null) {
                                                osmVar2 = osm.a;
                                            }
                                            if (!osmVar.equals(osmVar2)) {
                                                return kzi.h(lxj.DIFFERENT_EXPERIMENT_INFO);
                                            }
                                            return kyi.a;
                                        }
                                        return kzi.h(lxj.DIFFERENT_DOWNLOAD_POLICY);
                                    }
                                    return kzi.h(lxj.DIFFERENT_ALLOWED_READERS);
                                }
                                return kzi.h(lxj.DIFFERENT_DOWNLOAD_CONDITIONS);
                            }
                            return kzi.h(lxj.DIFFERENT_EXPIRATION_DATE);
                        }
                        return kzi.h(lxj.DIFFERENT_STALE_LIFETIME);
                    }
                    return kzi.h(lxj.DIFFERENT_CUSTOM_METADATA);
                }
                return kzi.h(lxj.DIFFERENT_FILES);
            }
            return kzi.h(lxj.NEW_VARIANT_ID);
        }
        return kzi.h(lxj.NEW_BUILD_ID);
    }

    public static boolean s(hvj hvjVar, hvj hvjVar2) {
        return hvjVar.o.equals(hvjVar2.o);
    }

    public static boolean u(hvy hvyVar, long j) {
        if (j > hvyVar.f) {
            return true;
        }
        return false;
    }

    public static final lwo v(hvj hvjVar) {
        mns createBuilder = lwo.a.createBuilder();
        String str = hvjVar.d;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwo lwoVar = (lwo) mnzVar;
        str.getClass();
        lwoVar.b |= 1;
        lwoVar.c = str;
        String str2 = hvjVar.e;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        lwo lwoVar2 = (lwo) mnzVar2;
        str2.getClass();
        lwoVar2.b |= 4;
        lwoVar2.e = str2;
        int i = hvjVar.f;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwo lwoVar3 = (lwo) mnzVar3;
        lwoVar3.b |= 2;
        lwoVar3.d = i;
        long j = hvjVar.s;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar4 = createBuilder.b;
        lwo lwoVar4 = (lwo) mnzVar4;
        lwoVar4.b |= 64;
        lwoVar4.i = j;
        String str3 = hvjVar.t;
        if (!mnzVar4.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar5 = (lwo) createBuilder.b;
        str3.getClass();
        lwoVar5.b |= 128;
        lwoVar5.j = str3;
        return (lwo) createBuilder.m();
    }

    public static final void w(List list, hvs hvsVar) {
        iey.f("%s downloadFileGroup %s %s can't finish!", "FileGroupManager", hvsVar.c, hvsVar.d);
        huj.b(list, hvsVar.c);
        iey.d("%s: An unknown error has occurred during download", "FileGroupManager");
        kob a = huu.a();
        a.d = hut.UNKNOWN_ERROR;
        throw a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man C(hvs hvsVar, final hvj hvjVar, final lzc lzcVar, final ggp ggpVar) {
        final boolean z;
        int i = iey.a;
        mns builder = hvsVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        hvs hvsVar2 = (hvs) builder.b;
        hvsVar2.b |= 8;
        hvsVar2.f = true;
        final hvs hvsVar3 = (hvs) builder.m();
        mns builder2 = hvsVar.toBuilder();
        if (!builder2.b.isMutable()) {
            builder2.o();
        }
        hvs hvsVar4 = (hvs) builder2.b;
        hvsVar4.b |= 8;
        hvsVar4.f = false;
        final hvs hvsVar5 = (hvs) builder2.m();
        hvi hviVar = hvjVar.c;
        if (hviVar == null) {
            hviVar = hvi.a;
        }
        if ((hviVar.b & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        long j = hfc.j();
        hvi hviVar2 = hvjVar.c;
        if (hviVar2 == null) {
            hviVar2 = hvi.a;
        }
        mns builder3 = hviVar2.toBuilder();
        if (!builder3.b.isMutable()) {
            builder3.o();
        }
        hvi hviVar3 = (hvi) builder3.b;
        hviVar3.b |= 4;
        hviVar3.e = j;
        hvi hviVar4 = (hvi) builder3.m();
        mns builder4 = hvjVar.toBuilder();
        if (!builder4.b.isMutable()) {
            builder4.o();
        }
        hvj hvjVar2 = (hvj) builder4.b;
        hviVar4.getClass();
        hvjVar2.c = hviVar4;
        hvjVar2.b |= 1;
        final hvj hvjVar3 = (hvj) builder4.m();
        return ihe.d(h(hvjVar)).f(new lzc() { // from class: hzn
            @Override // defpackage.lzc
            public final man a(Object obj) {
                boolean z2;
                final ggp ggpVar2 = ggpVar;
                hvj hvjVar4 = hvjVar;
                hzu hzuVar = (hzu) obj;
                if (hzuVar == hzu.FAILED) {
                    ggpVar2.s(hvjVar4);
                    return mgb.I(hzu.FAILED);
                } else if (hzuVar == hzu.PENDING) {
                    ggpVar2.t(1007, hvjVar4);
                    return mgb.I(hzu.PENDING);
                } else {
                    final boolean z3 = z;
                    final hvj hvjVar5 = hvjVar3;
                    hvs hvsVar6 = hvsVar3;
                    lzc lzcVar2 = lzcVar;
                    hvs hvsVar7 = hvsVar5;
                    hzv hzvVar = hzv.this;
                    if (hzuVar == hzu.DOWNLOADED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hgz.aa(z2);
                    return ihe.d(lzcVar2.a(new icm(hvsVar7, hvjVar4))).f(new hza(hzvVar, ggpVar2, hvjVar4, hvsVar7, 6), hzvVar.e).f(new hyv((Object) hzvVar, (mnz) hvjVar4, 8), hzvVar.e).f(new hyq(hzvVar, hvsVar6, hvjVar5, 11), hzvVar.e).f(new hyv((Object) hzvVar, (mnz) hvsVar7, 9), hzvVar.e).f(new hyt(hzvVar, 7), hzvVar.e).e(new kza() { // from class: hzi
                        /* JADX WARN: Type inference failed for: r12v3, types: [iet, java.lang.Object] */
                        @Override // defpackage.kza
                        public final Object a(Object obj2) {
                            Void r13 = (Void) obj2;
                            if (!z3) {
                                hvj hvjVar6 = hvjVar5;
                                ggp ggpVar3 = ggpVar2;
                                ggpVar3.t(1009, hvjVar6);
                                mns createBuilder = lwo.a.createBuilder();
                                String str = hvjVar6.e;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar = createBuilder.b;
                                lwo lwoVar = (lwo) mnzVar;
                                str.getClass();
                                lwoVar.b |= 4;
                                lwoVar.e = str;
                                String str2 = hvjVar6.d;
                                if (!mnzVar.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar2 = createBuilder.b;
                                lwo lwoVar2 = (lwo) mnzVar2;
                                str2.getClass();
                                lwoVar2.b |= 1;
                                lwoVar2.c = str2;
                                int i2 = hvjVar6.f;
                                if (!mnzVar2.isMutable()) {
                                    createBuilder.o();
                                }
                                lwo lwoVar3 = (lwo) createBuilder.b;
                                lwoVar3.b |= 2;
                                lwoVar3.d = i2;
                                int size = hvjVar6.o.size();
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar3 = createBuilder.b;
                                lwo lwoVar4 = (lwo) mnzVar3;
                                lwoVar4.b |= 8;
                                lwoVar4.f = size;
                                long j2 = hvjVar6.s;
                                if (!mnzVar3.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar4 = createBuilder.b;
                                lwo lwoVar5 = (lwo) mnzVar4;
                                lwoVar5.b |= 64;
                                lwoVar5.i = j2;
                                String str3 = hvjVar6.t;
                                if (!mnzVar4.isMutable()) {
                                    createBuilder.o();
                                }
                                lwo lwoVar6 = (lwo) createBuilder.b;
                                str3.getClass();
                                lwoVar6.b |= 128;
                                lwoVar6.j = str3;
                                lwo lwoVar7 = (lwo) createBuilder.m();
                                hvi hviVar5 = hvjVar6.c;
                                if (hviVar5 == null) {
                                    hviVar5 = hvi.a;
                                }
                                long j3 = hviVar5.d;
                                long j4 = hviVar5.f;
                                long j5 = hviVar5.e;
                                mns createBuilder2 = lwt.a.createBuilder();
                                int i3 = hviVar5.g;
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                mnz mnzVar5 = createBuilder2.b;
                                lwt lwtVar = (lwt) mnzVar5;
                                lwtVar.b |= 1;
                                lwtVar.c = i3;
                                long j6 = j5 - j4;
                                if (!mnzVar5.isMutable()) {
                                    createBuilder2.o();
                                }
                                mnz mnzVar6 = createBuilder2.b;
                                lwt lwtVar2 = (lwt) mnzVar6;
                                lwtVar2.b |= 2;
                                lwtVar2.d = j6;
                                long j7 = j5 - j3;
                                if (!mnzVar6.isMutable()) {
                                    createBuilder2.o();
                                }
                                mnz mnzVar7 = createBuilder2.b;
                                lwt lwtVar3 = (lwt) mnzVar7;
                                lwtVar3.b |= 4;
                                lwtVar3.e = j7;
                                hvi hviVar6 = hvjVar6.c;
                                if (hviVar6 == null) {
                                    hviVar6 = hvi.a;
                                }
                                boolean z4 = hviVar6.i;
                                if (!mnzVar7.isMutable()) {
                                    createBuilder2.o();
                                }
                                lwt lwtVar4 = (lwt) createBuilder2.b;
                                lwtVar4.b |= 8;
                                lwtVar4.f = z4;
                                ggpVar3.a.f(lwoVar7, (lwt) createBuilder2.m());
                            }
                            return hzu.DOWNLOADED;
                        }
                    }, hzvVar.e);
                }
            }
        }, this.e).f(new hyt(this, 9), this.e);
    }

    public final lgy b(hvj hvjVar) {
        lgu lguVar = new lgu();
        Uri j = hjl.j(this.a, this.f, hvjVar);
        for (hvh hvhVar : hvjVar.o) {
            lguVar.h(hvhVar, hjl.i(j, hvhVar));
        }
        return lguVar.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final lgy c(lgy lgyVar, lgy lgyVar2) {
        lgu lguVar = new lgu();
        lnq it = lgyVar2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() != null && lgyVar.containsKey(entry.getKey())) {
                Uri uri = (Uri) lgyVar.get(entry.getKey());
                Uri uri2 = (Uri) entry.getValue();
                try {
                    if (!this.j.o(uri)) {
                        iey.f("%s verifyIsolatedFileUris isolated uri does not exist -- unable to verify it matches the expected target! %s %s", "FileGroupManager", uri, uri2);
                    } else {
                        try {
                            if (!igo.a(this.a, uri).toString().equals(uri2.toString())) {
                                iey.f("%s verifyIsolatedFileUris isolated file uri does match expected on-device uri! %s %s", "FileGroupManager", uri, uri2);
                            } else {
                                lguVar.h((hvh) entry.getKey(), uri);
                            }
                        } catch (IOException unused) {
                            iey.f("%s verifyIsolatedFileUris unable to read symlink using isolated file uri! %s %s", "FileGroupManager", uri, uri2);
                        }
                    }
                } catch (IOException unused2) {
                    iey.f("%s verifyIsolatedFileUris unable to check if isolated uri exists! %s %s", "FileGroupManager", uri, uri2);
                }
            }
        }
        return lguVar.d();
    }

    public final man d(hvj hvjVar) {
        kzi kziVar;
        if (!hvjVar.n) {
            return mai.a;
        }
        try {
            hjl.y(this.a, this.f, hvjVar, this.j);
            moo mooVar = hvjVar.o;
            kzk kzkVar = new kzk() { // from class: hyu
                @Override // defpackage.kzk
                public final boolean a(Object obj) {
                    int A = a.A(((hvh) obj).m);
                    if (A != 0 && A == 2) {
                        return true;
                    }
                    return false;
                }
            };
            Iterator<E> it = mooVar.iterator();
            hgz.at(it);
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (kzkVar.a(next)) {
                        kziVar = kzi.h(next);
                        break;
                    }
                } else {
                    kziVar = kyi.a;
                    break;
                }
            }
            if (kziVar.e()) {
                return mgb.H(new UnsupportedOperationException("Preserve File Paths is invalid with Android Blob Sharing"));
            }
            man D = knj.D(k(hvjVar), new hyq(this, (List) mooVar, (Object) b(hvjVar), 4), this.e);
            knj.E(D, new hzs(this, hvjVar), this.e);
            return D;
        } catch (IOException e) {
            kob a = huu.a();
            a.d = hut.UNABLE_TO_REMOVE_SYMLINK_STRUCTURE;
            a.c = "Unable to cleanup symlink structure";
            a.b = e;
            return mgb.H(a.a());
        }
    }

    public final man e(hvs hvsVar, hvl hvlVar, lzc lzcVar) {
        AtomicReference atomicReference = new AtomicReference();
        return knj.z(q(g(hvsVar, false), new hyy(this, hvsVar, atomicReference, hvlVar, lzcVar, 1)), Exception.class, new hyq(this, atomicReference, hvsVar, 3), this.e);
    }

    public final man f(hvy hvyVar, final hvh hvhVar, final hvj hvjVar) {
        if (!hvyVar.e) {
            if (hvhVar.o.isEmpty()) {
                return mgb.I(hzt.FILE_SHARING_CHECKSUM_NOT_PROVIDED);
            }
            final Context context = this.a;
            final String str = hvhVar.o;
            final nzn nznVar = this.j;
            return p(knj.B(new lzb() { // from class: igb
                /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
                @Override // defpackage.lzb
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final man a() {
                    int i;
                    boolean z;
                    String str2 = "";
                    Context context2 = context;
                    String str3 = str;
                    nzn nznVar2 = nznVar;
                    hvh hvhVar2 = hvhVar;
                    hvj hvjVar2 = hvjVar;
                    int i2 = 0;
                    try {
                        z = nznVar2.o(hie.d(context2, str3));
                    } catch (jxw unused) {
                        iey.f("%s: Malformed lease uri file %s, file group %s", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                        str2 = String.format("Malformed blob Uri for file %s, group %s", hvhVar2.c, hvjVar2.d);
                        i = 17;
                        i2 = i;
                        z = false;
                        if (i2 != 0) {
                        }
                    } catch (jxy e) {
                        if (!TextUtils.isEmpty(e.getMessage())) {
                            str2 = e.getMessage();
                        }
                        String str4 = hvhVar2.c;
                        String str5 = hvjVar2.d;
                        int i3 = iey.a;
                        str2 = "UnsupportedFileStorageOperation was thrown: ".concat(String.valueOf(str2));
                        i = 24;
                        i2 = i;
                        z = false;
                        if (i2 != 0) {
                        }
                    } catch (IOException unused2) {
                        iey.f("%s: Failed to check existence in the shared storage for file %s, file group %s", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                        str2 = String.format("Error while checking if file %s, group %s, exists in the shared blob storage.", hvhVar2.c, hvjVar2.d);
                        i = 19;
                        i2 = i;
                        z = false;
                        if (i2 != 0) {
                        }
                    }
                    if (i2 != 0) {
                        return mgb.I(Boolean.valueOf(z));
                    }
                    throw new igc(i2, str2);
                }
            }, this.l), new hzr(1));
        }
        return mgb.I(hzt.FILE_ALREADY_SHARED);
    }

    public final man g(hvs hvsVar, boolean z) {
        mns builder = hvsVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        hvs hvsVar2 = (hvs) builder.b;
        hvsVar2.b |= 8;
        hvsVar2.f = z;
        return this.c.g((hvs) builder.m());
    }

    public final man h(hvj hvjVar) {
        return i(hvjVar, false, false, 0, hvjVar.o.size());
    }

    public final man i(final hvj hvjVar, final boolean z, final boolean z2, final int i, final int i2) {
        if (i < i2) {
            final hvh hvhVar = (hvh) hvjVar.o.get(i);
            if (hjl.q(hvhVar)) {
                return i(hvjVar, z, z2, i + 1, i2);
            }
            return ihe.d(j(hvhVar, hvjVar)).f(new lzc() { // from class: hzp
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    hzv hzvVar = hzv.this;
                    hvj hvjVar2 = hvjVar;
                    boolean z3 = z;
                    boolean z4 = z2;
                    int i3 = i + 1;
                    hvh hvhVar2 = hvhVar;
                    int i4 = i2;
                    hvr hvrVar = (hvr) obj;
                    if (hvrVar == hvr.DOWNLOAD_COMPLETE) {
                        String str = hvhVar2.c;
                        int i5 = iey.a;
                        return hzvVar.i(hvjVar2, z3, z4, i3, i4);
                    } else if (hvrVar != hvr.SUBSCRIBED && hvrVar != hvr.DOWNLOAD_IN_PROGRESS) {
                        String str2 = hvhVar2.c;
                        int i6 = iey.a;
                        return hzvVar.i(hvjVar2, true, z4, i3, i4);
                    } else {
                        String str3 = hvhVar2.c;
                        int i7 = iey.a;
                        return hzvVar.i(hvjVar2, z3, true, i3, i4);
                    }
                }
            }, this.e);
        } else if (z) {
            return mgb.I(hzu.FAILED);
        } else {
            if (z2) {
                return mgb.I(hzu.PENDING);
            }
            return mgb.I(hzu.DOWNLOADED);
        }
    }

    public final man j(hvh hvhVar, hvj hvjVar) {
        int C = a.C(hvjVar.j);
        if (C == 0) {
            C = 1;
        }
        hvw c = hgz.c(hvhVar, C);
        icb icbVar = this.d;
        return ihe.d(knj.D(icbVar.f(c), new ibz(2), icbVar.j)).b(icc.class, new hyt(hvjVar, 0), this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man k(hvj hvjVar) {
        lgu lguVar = new lgu();
        lgu lguVar2 = new lgu();
        for (hvh hvhVar : hvjVar.o) {
            if (hjl.q(hvhVar)) {
                lguVar.h(hvhVar, Uri.parse(hvhVar.d));
            } else {
                int C = a.C(hvjVar.j);
                if (C == 0) {
                    C = 1;
                }
                lguVar2.h(hvhVar, hgz.c(hvhVar, C));
            }
        }
        lgy d = lguVar2.d();
        return ihe.d(this.d.e(lhz.G(d.values()))).e(new hzj(d, lguVar, 2), this.e);
    }

    public final man l(hvj hvjVar, hvh hvhVar, hvw hvwVar) {
        return knj.z(this.d.f(hvwVar), icc.class, new hza(this, hvwVar, hvjVar, hvhVar, 7), this.e);
    }

    public final man m(lzc lzcVar) {
        return q(this.c.d(), new hyq(this, (List) new ArrayList(), (Object) lzcVar, 17));
    }

    public final man n(hvs hvsVar, huu huuVar, long j, String str) {
        mns createBuilder = lwo.a.createBuilder();
        String str2 = hvsVar.c;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        lwo lwoVar = (lwo) mnzVar;
        str2.getClass();
        lwoVar.b |= 1;
        lwoVar.c = str2;
        String str3 = hvsVar.d;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        lwo lwoVar2 = (lwo) mnzVar2;
        str3.getClass();
        lwoVar2.b |= 4;
        lwoVar2.e = str3;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar3 = createBuilder.b;
        lwo lwoVar3 = (lwo) mnzVar3;
        lwoVar3.b |= 64;
        lwoVar3.i = j;
        if (!mnzVar3.isMutable()) {
            createBuilder.o();
        }
        lwo lwoVar4 = (lwo) createBuilder.b;
        str.getClass();
        lwoVar4.b |= 128;
        lwoVar4.j = str;
        hzw hzwVar = this.c;
        mns builder = hvsVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        hvs hvsVar2 = (hvs) builder.b;
        hvsVar2.b |= 8;
        hvsVar2.f = false;
        return q(hzwVar.g((hvs) builder.m()), new hyq(this, createBuilder, huuVar, 10));
    }

    public final man o(final hvj hvjVar, final int i, final int i2) {
        int i3 = 1;
        if (i < i2) {
            hvh hvhVar = (hvh) hvjVar.o.get(i);
            if (!hjl.q(hvhVar)) {
                int C = a.C(hvjVar.j);
                if (C != 0) {
                    i3 = C;
                }
                hvw c = hgz.c(hvhVar, i3);
                icb icbVar = this.d;
                return q(knj.D(icbVar.b.e(c), new ibs(icbVar, c, 0), icbVar.j), new lzc() { // from class: hyw
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        hvj hvjVar2 = hvjVar;
                        if (!booleanValue) {
                            iey.e("%s: Subscribing to file failed for group: %s", "FileGroupManager", hvjVar2.d);
                            return mgb.I(false);
                        }
                        return hzv.this.o(hvjVar2, i + 1, i2);
                    }
                });
            }
            return o(hvjVar, i + 1, i2);
        }
        return mgb.I(true);
    }

    public final man p(man manVar, kza kzaVar) {
        return knj.C(manVar, kzaVar, this.e);
    }

    public final man q(man manVar, lzc lzcVar) {
        return knj.D(manVar, lzcVar, this.e);
    }

    public final man r(hvj hvjVar, hvh hvhVar, final hvw hvwVar, final long j) {
        final icb icbVar = this.d;
        return q(knj.D(icbVar.f(hvwVar), new lzc() { // from class: ibv
            @Override // defpackage.lzc
            public final man a(Object obj) {
                hvy hvyVar = (hvy) obj;
                long j2 = hvyVar.f;
                long j3 = j;
                if (j3 > j2) {
                    mns builder = hvyVar.toBuilder();
                    if (!builder.b.isMutable()) {
                        builder.o();
                    }
                    hvw hvwVar2 = hvwVar;
                    icb icbVar2 = icb.this;
                    hvy hvyVar2 = (hvy) builder.b;
                    hvyVar2.b |= 8;
                    hvyVar2.f = j3;
                    return icbVar2.b.h(hvwVar2, (hvy) builder.m());
                }
                return mgb.I(true);
            }
        }, icbVar.j), new hyq(this, (mnz) hvhVar, (mnz) hvjVar, 0));
    }

    public final boolean t(String str) {
        try {
            this.a.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final man x(final hvj hvjVar, final hvh hvhVar, final hvw hvwVar, hvy hvyVar, final int i) {
        return q(z(hvjVar, hvhVar, hvyVar, hvwVar, hvhVar.o, hvjVar.l, i), new lzc() { // from class: hzm
            @Override // defpackage.lzc
            public final man a(Object obj) {
                if (!((Boolean) obj).booleanValue() && i != 4) {
                    hvw hvwVar2 = hvwVar;
                    hvh hvhVar2 = hvhVar;
                    hvj hvjVar2 = hvjVar;
                    return hzv.this.r(hvjVar2, hvhVar2, hvwVar2, hvjVar2.l);
                }
                return mai.a;
            }
        });
    }

    public final man y(final hvj hvjVar, final hvh hvhVar, final hvw hvwVar, final hvy hvyVar, final int i) {
        final String str = hvhVar.o;
        final long j = hvjVar.l;
        int C = a.C(hvwVar.f);
        if (C == 0) {
            C = 1;
        }
        final Uri g = hie.g(this.a, C, hvyVar.c, hvhVar.g, this.f, false);
        if (g != null) {
            final Context context = this.a;
            final nzn nznVar = this.j;
            return ihe.d(knj.B(new lzb() { // from class: iga
                @Override // defpackage.lzb
                public final man a() {
                    int i2;
                    String str2 = "";
                    Context context2 = context;
                    nzn nznVar2 = nznVar;
                    String str3 = str;
                    Uri uri = g;
                    hvh hvhVar2 = hvhVar;
                    hvj hvjVar2 = hvjVar;
                    try {
                        Uri d = hie.d(context2, str3);
                        InputStream inputStream = (InputStream) nznVar2.j(uri, new jyr());
                        try {
                            OutputStream outputStream = (OutputStream) nznVar2.j(d, new jyw());
                            ltz.a(inputStream, outputStream);
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            i2 = 0;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th) {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (jxw unused) {
                        iey.f("%s: Malformed lease uri file %s, file group %s", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                        str2 = String.format("Malformed blob Uri for file %s, group %s", hvhVar2.c, hvjVar2.d);
                        i2 = 17;
                    } catch (IOException unused2) {
                        iey.f("%s: Failed to copy to the blobstore after download for file %s, file group %s", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                        str2 = String.format("Error while copying file %s, group %s, to the shared blob storage", hvhVar2.c, hvjVar2.d);
                        i2 = 22;
                    } catch (jxs unused3) {
                        iey.f("%s: Failed to share after download for file %s, file group %s due to LimitExceededException", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                        str2 = String.format("System limit exceeded for file %s, group %s", hvhVar2.c, hvjVar2.d);
                        i2 = 25;
                    } catch (jxy e) {
                        if (!TextUtils.isEmpty(e.getMessage())) {
                            str2 = e.getMessage();
                        }
                        String str4 = hvhVar2.c;
                        String str5 = hvjVar2.d;
                        int i3 = iey.a;
                        str2 = "UnsupportedFileStorageOperation was thrown: ".concat(String.valueOf(str2));
                        i2 = 24;
                    }
                    if (i2 == 0) {
                        return mai.a;
                    }
                    throw new igc(i2, str2);
                }
            }, this.l)).f(new lzc() { // from class: hzf
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    Void r1 = (Void) obj;
                    final hzv hzvVar = hzv.this;
                    final int i2 = i;
                    final hvj hvjVar2 = hvjVar;
                    final hvh hvhVar2 = hvhVar;
                    hvy hvyVar2 = hvyVar;
                    final hvw hvwVar2 = hvwVar;
                    String str2 = str;
                    final long j2 = j;
                    return hzvVar.q(hzvVar.z(hvjVar2, hvhVar2, hvyVar2, hvwVar2, str2, j2, i2), new lzc() { // from class: hzc
                        @Override // defpackage.lzc
                        public final man a(Object obj2) {
                            if (!((Boolean) obj2).booleanValue() && i2 != 6) {
                                long j3 = j2;
                                hvw hvwVar3 = hvwVar2;
                                hvh hvhVar3 = hvhVar2;
                                return hzv.this.r(hvjVar2, hvhVar3, hvwVar3, j3);
                            }
                            return mai.a;
                        }
                    });
                }
            }, this.e);
        }
        iey.d("%s: Failed to get file uri!", "FileGroupManager");
        throw new igc(28, "Failed to get local file uri");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man z(final hvj hvjVar, final hvh hvhVar, hvy hvyVar, final hvw hvwVar, final String str, long j, final int i) {
        if (hvyVar.e && !u(hvyVar, j)) {
            B(this.b, hvjVar, hvhVar, i);
            return mgb.I(true);
        }
        final long max = Math.max(j, hvyVar.f);
        final Context context = this.a;
        final nzn nznVar = this.j;
        return q(knj.B(new lzb() { // from class: ifz
            @Override // defpackage.lzb
            public final man a() {
                int i2;
                String str2 = "";
                Context context2 = context;
                String str3 = str;
                long j2 = max;
                nzn nznVar2 = nznVar;
                hvh hvhVar2 = hvhVar;
                hvj hvjVar2 = hvjVar;
                try {
                    mjx mjxVar = jxm.a;
                    OutputStream outputStream = (OutputStream) nznVar2.j(hfc.F(String.valueOf(str3).concat(".lease"), context2.getPackageName(), j2), new jyw());
                    i2 = 0;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } catch (jxw unused) {
                    iey.f("%s: Malformed lease uri file %s, file group %s", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                    str2 = String.format("Malformed lease Uri for file %s, group %s", hvhVar2.c, hvjVar2.d);
                    i2 = 18;
                } catch (jxy e) {
                    if (!TextUtils.isEmpty(e.getMessage())) {
                        str2 = e.getMessage();
                    }
                    String str4 = hvhVar2.c;
                    String str5 = hvjVar2.d;
                    int i3 = iey.a;
                    str2 = "UnsupportedFileStorageOperation was thrown: ".concat(String.valueOf(str2));
                    i2 = 24;
                } catch (IOException unused2) {
                    iey.f("%s: Failed to acquire lease for file %s, file group %s", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                    str2 = String.format("Error while acquiring lease for file %s, group %s", hvhVar2.c, hvjVar2.d);
                    i2 = 20;
                } catch (jxs unused3) {
                    iey.f("%s: Failed to share after download for file %s, file group %s due to LimitExceededException", "AndroidSharingUtil", hvhVar2.c, hvjVar2.d);
                    str2 = String.format("System limit exceeded for file %s, group %s", hvhVar2.c, hvjVar2.d);
                    i2 = 25;
                }
                if (i2 == 0) {
                    return mai.a;
                }
                throw new igc(i2, str2);
            }
        }, this.l), new lzc() { // from class: hyr
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r10 = (Void) obj;
                mns createBuilder = hvy.a.createBuilder();
                hvr hvrVar = hvr.DOWNLOAD_COMPLETE;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                String str2 = str;
                mnz mnzVar = createBuilder.b;
                hvy hvyVar2 = (hvy) mnzVar;
                hvyVar2.d = hvrVar.h;
                hvyVar2.b |= 2;
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                String valueOf = String.valueOf(str2);
                mnz mnzVar2 = createBuilder.b;
                hvy hvyVar3 = (hvy) mnzVar2;
                hvyVar3.b |= 1;
                hvyVar3.c = "android_shared_".concat(valueOf);
                if (!mnzVar2.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar3 = createBuilder.b;
                hvy hvyVar4 = (hvy) mnzVar3;
                hvyVar4.b |= 4;
                hvyVar4.e = true;
                if (!mnzVar3.isMutable()) {
                    createBuilder.o();
                }
                final long j2 = max;
                mnz mnzVar4 = createBuilder.b;
                hvy hvyVar5 = (hvy) mnzVar4;
                hvyVar5.b |= 8;
                hvyVar5.f = j2;
                if (!mnzVar4.isMutable()) {
                    createBuilder.o();
                }
                final hzv hzvVar = hzv.this;
                final int i2 = i;
                final hvj hvjVar2 = hvjVar;
                final hvh hvhVar2 = hvhVar;
                hvw hvwVar2 = hvwVar;
                hvy hvyVar6 = (hvy) createBuilder.b;
                str2.getClass();
                hvyVar6.b |= 16;
                hvyVar6.g = str2;
                return hzvVar.q(hzvVar.d.b.h(hvwVar2, (hvy) createBuilder.m()), new lzc() { // from class: hzl
                    @Override // defpackage.lzc
                    public final man a(Object obj2) {
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        hzv hzvVar2 = hzv.this;
                        hvj hvjVar3 = hvjVar2;
                        hvh hvhVar3 = hvhVar2;
                        if (!booleanValue) {
                            iey.f("%s: Failed to set new state for file %s, filegroup %s", "FileGroupManager", hvhVar3.c, hvjVar3.d);
                            hzv.B(hzvVar2.b, hvjVar3, hvhVar3, 15);
                            return mgb.I(false);
                        }
                        iet ietVar = hzvVar2.b;
                        mns createBuilder2 = lwr.a.createBuilder();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        int i3 = i2;
                        lwr lwrVar = (lwr) createBuilder2.b;
                        lwrVar.c = lre.r(i3);
                        lwrVar.b |= 1;
                        String str3 = hvjVar3.d;
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar5 = createBuilder2.b;
                        lwr lwrVar2 = (lwr) mnzVar5;
                        str3.getClass();
                        lwrVar2.b |= 2;
                        lwrVar2.d = str3;
                        int i4 = hvjVar3.f;
                        if (!mnzVar5.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar6 = createBuilder2.b;
                        lwr lwrVar3 = (lwr) mnzVar6;
                        lwrVar3.b |= 4;
                        lwrVar3.e = i4;
                        long j3 = hvjVar3.s;
                        if (!mnzVar6.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar7 = createBuilder2.b;
                        lwr lwrVar4 = (lwr) mnzVar7;
                        lwrVar4.b |= 128;
                        lwrVar4.i = j3;
                        String str4 = hvjVar3.t;
                        if (!mnzVar7.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar8 = createBuilder2.b;
                        lwr lwrVar5 = (lwr) mnzVar8;
                        str4.getClass();
                        lwrVar5.b |= 256;
                        lwrVar5.j = str4;
                        String str5 = hvhVar3.c;
                        if (!mnzVar8.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar9 = createBuilder2.b;
                        lwr lwrVar6 = (lwr) mnzVar9;
                        str5.getClass();
                        lwrVar6.b |= 8;
                        lwrVar6.f = str5;
                        if (!mnzVar9.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar10 = createBuilder2.b;
                        lwr lwrVar7 = (lwr) mnzVar10;
                        lwrVar7.b |= 16;
                        lwrVar7.g = true;
                        if (!mnzVar10.isMutable()) {
                            createBuilder2.o();
                        }
                        long j4 = j2;
                        lwr lwrVar8 = (lwr) createBuilder2.b;
                        lwrVar8.b |= 32;
                        lwrVar8.h = j4;
                        ietVar.e((lwr) createBuilder2.m());
                        return mgb.I(true);
                    }
                });
            }
        });
    }
}
