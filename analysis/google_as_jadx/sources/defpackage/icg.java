package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import j$.nio.channels.DesugarChannels;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: icg  reason: default package */
/* loaded from: classes.dex */
public final class icg implements hzw {
    public final Executor a;
    private final Context b;
    private final kzi c;

    public icg(Context context, kzi kziVar, Executor executor) {
        this.b = context;
        this.c = kziVar;
        this.a = executor;
    }

    @Override // defpackage.hzw
    public final man a(hvj hvjVar) {
        int i = iey.a;
        hvj k = hjl.k(hvjVar, (hfc.j() / 1000) + hvjVar.k);
        ArrayList arrayList = new ArrayList();
        arrayList.add(k);
        return m(arrayList);
    }

    @Override // defpackage.hzw
    public final man b() {
        gsc.r(this.b, "gms_icing_mdd_groups", this.c).edit().clear().commit();
        gsc.r(this.b, "gms_icing_mdd_group_key_properties", this.c).edit().clear().commit();
        return k();
    }

    @Override // defpackage.hzw
    public final man c() {
        return knj.D(d(), new lzc() { // from class: icf
            @Override // defpackage.lzc
            public final man a(Object obj) {
                final List list = (List) obj;
                final ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    icg icgVar = icg.this;
                    if (it.hasNext()) {
                        arrayList.add(icgVar.g((hvs) it.next()));
                    } else {
                        return gsc.H(arrayList).n(new lzb() { // from class: ice
                            @Override // defpackage.lzb
                            public final man a() {
                                ArrayList arrayList2 = new ArrayList();
                                int i = 0;
                                while (true) {
                                    List list2 = list;
                                    if (i < list2.size()) {
                                        List list3 = arrayList;
                                        hvs hvsVar = (hvs) list2.get(i);
                                        hvj hvjVar = (hvj) mgb.P((Future) list3.get(i));
                                        if (hvjVar != null) {
                                            arrayList2.add(new icm(hvsVar, hvjVar));
                                        }
                                        i++;
                                    } else {
                                        return mgb.I(arrayList2);
                                    }
                                }
                            }
                        }, icgVar.a);
                    }
                }
            }
        }, this.a);
    }

    @Override // defpackage.hzw
    public final man d() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences r = gsc.r(this.b, "gms_icing_mdd_groups", this.c);
        SharedPreferences.Editor editor = null;
        for (String str : r.getAll().keySet()) {
            try {
                arrayList.add(hjl.e(str));
            } catch (igj e) {
                iey.k(e, "Failed to deserialize groupKey:".concat(String.valueOf(str)));
                if (editor == null) {
                    editor = r.edit();
                }
                editor.remove(str);
            }
        }
        if (editor != null) {
            editor.commit();
        }
        return mgb.I(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    @Override // defpackage.hzw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final man e() {
        List list;
        IOException e;
        File f = hjl.f(this.b, this.c);
        try {
            FileInputStream fileInputStream = new FileInputStream(f);
            try {
                ByteBuffer allocate = ByteBuffer.allocate((int) f.length());
                try {
                    DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel()).read(allocate);
                    allocate.rewind();
                    list = gsc.G(allocate, hvj.class, hvj.a.getParserForType());
                } catch (IOException e2) {
                    e = e2;
                    list = null;
                }
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    iey.g(e, "%s: IOException occurred while reading file groups.", "FileGroupsMetadataUtil");
                    if (list == null) {
                    }
                    return mgb.I(list);
                }
                if (list == null) {
                    int i = lgq.d;
                    list = lmc.a;
                }
            } catch (IllegalArgumentException e4) {
                iey.g(e4, "%s: Exception while reading from stale groups into buffer.", "FileGroupsMetadataUtil");
                int i2 = lgq.d;
                list = lmc.a;
            }
        } catch (FileNotFoundException unused) {
            f.getAbsolutePath();
            int i3 = iey.a;
            int i4 = lgq.d;
            list = lmc.a;
        }
        return mgb.I(list);
    }

    @Override // defpackage.hzw
    public final man f() {
        return mai.a;
    }

    @Override // defpackage.hzw
    public final man g(hvs hvsVar) {
        Context context = this.b;
        return mgb.I((hvj) gsc.t(gsc.r(context, "gms_icing_mdd_groups", this.c), hjl.g(hvsVar), hvj.a.getParserForType()));
    }

    @Override // defpackage.hzw
    public final man h(hvs hvsVar) {
        Context context = this.b;
        return mgb.I((hvt) gsc.t(gsc.r(context, "gms_icing_mdd_group_key_properties", this.c), hjl.g(hvsVar), hvt.a.getParserForType()));
    }

    @Override // defpackage.hzw
    public final man i(hvs hvsVar) {
        Context context = this.b;
        kzi kziVar = this.c;
        return mgb.I(Boolean.valueOf(gsc.y(gsc.r(context, "gms_icing_mdd_groups", kziVar), hjl.g(hvsVar))));
    }

    @Override // defpackage.hzw
    public final man j(List list) {
        SharedPreferences.Editor edit = gsc.r(this.b, "gms_icing_mdd_groups", this.c).edit();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hvs hvsVar = (hvs) it.next();
            String str = hvsVar.c;
            String str2 = hvsVar.d;
            int i = iey.a;
            edit.remove(gsc.v(hvsVar));
        }
        return mgb.I(Boolean.valueOf(edit.commit()));
    }

    @Override // defpackage.hzw
    public final man k() {
        n().delete();
        return mai.a;
    }

    @Override // defpackage.hzw
    public final man l(hvs hvsVar, hvj hvjVar) {
        Context context = this.b;
        kzi kziVar = this.c;
        return mgb.I(Boolean.valueOf(gsc.z(gsc.r(context, "gms_icing_mdd_groups", kziVar), hjl.g(hvsVar), hvjVar)));
    }

    @Override // defpackage.hzw
    public final man m(List list) {
        File n = n();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(n, true);
            try {
                ByteBuffer F = gsc.F(list);
                if (F != null) {
                    DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileOutputStream.getChannel()).write(F);
                }
                fileOutputStream.close();
                return mgb.I(true);
            } catch (IOException unused) {
                iey.c("IOException occurred while writing file groups.");
                return mgb.I(false);
            }
        } catch (FileNotFoundException unused2) {
            iey.d("File %s not found while writing.", n.getAbsolutePath());
            return mgb.I(false);
        }
    }

    final File n() {
        return hjl.f(this.b, this.c);
    }
}
