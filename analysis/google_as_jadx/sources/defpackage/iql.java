package defpackage;

import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: iql  reason: default package */
/* loaded from: classes.dex */
public final class iql implements inj {
    public final AssetManager a;
    private final String b;
    private final nzn c;

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, maq] */
    public iql(nqj nqjVar) {
        this.b = (String) nqjVar.a;
        this.a = (AssetManager) nqjVar.c;
        this.c = new nzn((maq) nqjVar.b, (String) null);
    }

    @Override // defpackage.ilo
    public final String a() {
        return "AssetFetcher";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // defpackage.inj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ing b(ino inoVar) {
        Throwable th;
        IOException e;
        InputStream inputStream;
        String e2;
        String[] list;
        int length;
        ?? r4 = 0;
        try {
            try {
                e2 = e(inoVar);
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/AssetFetcher", "assetsHavePack", 148, "AssetFetcher.java")).G("Searching for assets for pack %s in path %s", inoVar, e2);
                list = this.a.list(e2);
            } catch (Throwable th2) {
                th = th2;
                r4 = this;
                if (r4 != 0) {
                    try {
                        r4.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (r4 != 0) {
            }
            throw th;
        }
        if (list != null && (length = list.length) > 0) {
            ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/AssetFetcher", "assetsHavePack", 153, "AssetFetcher.java")).K("Found %s in asset path %s (dir with %d files)", inoVar, e2, Integer.valueOf(length));
        } else {
            inputStream = this.a.open(e2);
            try {
            } catch (IOException e4) {
                e = e4;
                ((lpe) ((lpe) ilj.a.m().i(e)).j("com/google/android/libraries/micore/superpacks/packs/AssetFetcher", "assetsHavePack", 164, "AssetFetcher.java")).v("Pack %s not found in assets", inoVar);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
            if (inputStream != null) {
                ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/AssetFetcher", "assetsHavePack", 159, "AssetFetcher.java")).G("Found %s in asset path %s", inoVar, e2);
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
            } else {
                ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/AssetFetcher", "assetsHavePack", 162, "AssetFetcher.java")).v("Pack %s not found in assets", inoVar);
                return null;
            }
        }
        if (inoVar.k() == null) {
            return ing.c();
        }
        return ing.b(inoVar);
    }

    @Override // defpackage.ilc
    public final man c(ily ilyVar) {
        return this.c.u(ilyVar);
    }

    @Override // defpackage.inj
    public final man d(final ino inoVar, inh inhVar, final File file) {
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/packs/AssetFetcher", "fetch", 80, "AssetFetcher.java")).G("Fetching %s from assets with params: %s", inoVar.o().e(), inhVar);
        return this.c.v(inoVar.o(), new imw() { // from class: iqk
            @Override // defpackage.imw
            public final Object a(ilb ilbVar) {
                ilbVar.a();
                iql iqlVar = iql.this;
                ino inoVar2 = inoVar;
                AssetManager assetManager = iqlVar.a;
                String e = iqlVar.e(inoVar2);
                try {
                    String[] list = assetManager.list(e);
                    File file2 = file;
                    if (list != null && (r2 = list.length) != 0) {
                        file2.mkdirs();
                        for (String str : list) {
                            hfc.u(assetManager, a.ap(str, e, "/"), new File(file2, str));
                        }
                        return new ini("assets://".concat(e));
                    }
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    hfc.u(assetManager, e, file2);
                    return new ini("assets://".concat(e));
                } catch (SecurityException e2) {
                    throw new IOException(e2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String e(ino inoVar) {
        String str;
        ikq ikqVar = (ikq) inoVar.o();
        String str2 = ikqVar.a;
        String str3 = ikqVar.b;
        String k = inoVar.k();
        if (k != null) {
            str = ".".concat(k);
        } else {
            str = "";
        }
        String str4 = str2 + "/" + str3.concat(str);
        String str5 = this.b;
        if (str5 != null) {
            return a.ap(str4, str5, "/");
        }
        return str4;
    }
}
