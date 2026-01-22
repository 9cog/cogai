package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iib  reason: default package */
/* loaded from: classes.dex */
public final class iib implements imj {
    public final iis a;
    private final ips d;
    public final ReentrantLock b = new ReentrantLock();
    private final String e = "manifests";

    public iib(ips ipsVar, iis iisVar) {
        this.d = ipsVar;
        this.a = iisVar;
    }

    public final ijj a(String str, int i) {
        return b(str, i, false);
    }

    public final ijj b(String str, int i, boolean z) {
        String d = iln.d(str, i);
        int i2 = ily.c;
        File g = this.d.g(new ikq(this.e, d));
        if (g.isDirectory()) {
            ilg ilgVar = this.d.g;
            List e = ilg.e(g);
            if (!e.isEmpty()) {
                if (e.size() > 1) {
                    ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/FileManifestStore", "getManifest", 85, "FileManifestStore.java")).s("Unexpectedly got more than one file after uncompressing a manifest");
                    return null;
                }
                g = (File) e.get(0);
            } else {
                ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/FileManifestStore", "getManifest", 90, "FileManifestStore.java")).s("Got a compressed manifest but no files after uncompressing");
                return null;
            }
        }
        return this.a.a(str, i, g, z);
    }

    public final void c(String str, Set set, int i) {
        this.b.lock();
        try {
            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/FileManifestStore", "collectGarbage", 108, "FileManifestStore.java")).v("Starting manifest GC or %s", str);
            File h = this.d.h(this.e);
            ilg ilgVar = this.d.g;
            List<File> e = ilg.e(h);
            if (e.isEmpty()) {
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/FileManifestStore", "collectGarbage", 112, "FileManifestStore.java")).s("No manifest files to collect");
            } else {
                ArrayList<File> arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (File file : e) {
                    inc c = iln.c(file.getName());
                    if (c == null) {
                        arrayList.add(file);
                    } else if (!set.contains(Integer.valueOf(((ikw) c).b)) && str.equals(((ikw) c).a)) {
                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/FileManifestStore", "collectGarbage", 127, "FileManifestStore.java")).G("Adding GC candidate with versioned name: %s, %s", c, file);
                        arrayList2.add(file);
                    }
                }
                int size = arrayList2.size();
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/FileManifestStore", "collectGarbage", 135, "FileManifestStore.java")).x("Number of GC candidates: %d, keep count: %d", size, i);
                if (size > i) {
                    Collections.sort(arrayList2, new iia(1));
                    arrayList.addAll(arrayList2.subList(i, arrayList2.size()));
                }
                for (File file2 : arrayList) {
                    ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/FileManifestStore", "collectGarbage", 152, "FileManifestStore.java")).G("Deleting file %s from manifest directory, last modified: %s", file2, ina.e(file2.lastModified()));
                    ips ipsVar = this.d;
                    String str2 = this.e;
                    String name = file2.getName();
                    int i2 = ily.c;
                    ipsVar.n(new ikq(str2, name), true, its.MANIFEST_GC);
                }
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void e(final ihn ihnVar) {
        kza kzaVar = new kza() { // from class: ihy
            @Override // defpackage.kza
            public final Object a(Object obj) {
                ihn.this.a((inc) obj);
                return Boolean.TRUE;
            }
        };
        File h = this.d.h(this.e);
        if (h.exists()) {
            File[] listFiles = h.listFiles();
            if (listFiles != null) {
                Arrays.sort(listFiles, new iia(0));
                int i = 0;
                for (File file : listFiles) {
                    inc c = iln.c(file.getName());
                    if (c != null) {
                        i += Boolean.TRUE.equals(kzaVar.a(c)) ? 1 : 0;
                    }
                    if (i == Integer.MAX_VALUE) {
                        return;
                    }
                }
                return;
            }
            throw new IOException("Failed to list manifest files in directory: ".concat(h.toString()));
        }
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        printWriter.println("## File Manifest store");
        printWriter.printf("- manifests namespace: %s\n", this.e);
        printWriter.println();
        this.a.v(printWriter, z);
    }
}
