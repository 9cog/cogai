package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ipv  reason: default package */
/* loaded from: classes.dex */
public final class ipv implements imj {
    public final Map a = new HashMap();
    private final kza b;
    private final pac d;

    public ipv(pac pacVar, kza kzaVar) {
        this.d = pacVar;
        this.b = kzaVar;
    }

    public final void a(File file, final int i) {
        String str;
        File parentFile = file.getParentFile();
        hgz.at(parentFile);
        String name = parentFile.getName();
        String name2 = file.getName();
        int i2 = ily.c;
        final ikq ikqVar = new ikq(name, name2);
        pac pacVar = this.d;
        try {
            inc c = ((ips) pacVar.a).c(ikqVar);
            if (c != null) {
                str = ((ikw) c).a;
            } else {
                str = null;
            }
            if (((ips) pacVar.a).n.a(str) == 2 && !((ips) pacVar.a).i.b(file) && ((inz) ((ips) pacVar.a).e.a(ikqVar)).d == 0) {
                ((ips) pacVar.a).r(ikqVar, its.AGGRESSIVE_GC, true);
            }
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e)).j("com/google/android/libraries/micore/superpacks/gc/FileManager$FileRefTableListener", "onFileRefChanged", 1496, "FileManager.java")).v("Failed to delete released file %s", file);
        }
        Object obj = pacVar.a;
        ((ips) obj).j.c(new ihn() { // from class: ipr
            @Override // defpackage.ihn
            public final void a(Object obj2) {
                ((ipl) obj2).k(ily.this, i);
            }
        });
    }

    public final boolean b(File file) {
        boolean containsKey;
        synchronized (this.a) {
            containsKey = this.a.containsKey(file);
        }
        return containsKey;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        imp a = imq.a();
        a.b('|');
        printWriter.println("## Referenced files");
        imo a2 = ina.a();
        a.a = "namespace";
        a2.b(a.a());
        a.a = "file name";
        a2.b(a.a());
        a.a = "ref count";
        a2.b(a.a());
        a2.b = "-There are no referenced files-";
        synchronized (this.a) {
            for (ipu ipuVar : this.a.values()) {
                synchronized (ipuVar.b) {
                    File file = ipuVar.a;
                    String name = file.getName();
                    Object a3 = this.b.a(file);
                    if (a3 == null) {
                        a3 = "";
                    }
                    if (z) {
                        name = ina.k((String) a3, name);
                    }
                    a2.c(a3, name, Integer.valueOf(ipuVar.c));
                }
            }
        }
        a2.a().m(printWriter);
    }
}
