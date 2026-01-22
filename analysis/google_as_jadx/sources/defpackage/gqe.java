package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: gqe  reason: default package */
/* loaded from: classes.dex */
public final class gqe implements gpu {
    public static final lph a = fmf.a;
    private final hdy b;
    private final gpf d;
    private final mar e;
    private final Set c = new HashSet();
    private Optional f = Optional.empty();

    public gqe(hdy hdyVar, gpf gpfVar, mar marVar) {
        this.b = hdyVar;
        this.d = gpfVar;
        this.e = marVar;
        hdyVar.g(new hel() { // from class: gqb
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gnm gnmVar = (gnm) obj;
                gnm gnmVar2 = (gnm) obj2;
                ((lpe) ((lpe) gqe.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/kgcollections/impl/KnowledgeGraphCollectionsTableDownloaderImpl", "<init>", 187, "KnowledgeGraphCollectionsTableDownloaderImpl.java")).s("[KnowledgeGraphCollectionsTableDownloaderImpl] Config changed, triggering a sync of KnowledgeGraphCollectionsTable");
                gqe.this.b();
            }
        });
    }

    @Override // defpackage.gpu
    public final synchronized Optional a(gpt gptVar) {
        this.c.add(gptVar);
        return this.f;
    }

    public final void b() {
        String str = ((gnm) this.b.f()).K;
        int i = ((gnm) this.b.f()).L;
        String replace = str.replace("%{VERSION}", String.valueOf(i));
        imc j = imd.j();
        j.a = replace;
        j.b = "zip";
        final man g = lys.g(this.d.a(i, "kg_collections_table", j.a()), new kza() { // from class: gqa
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Optional empty;
                File[] listFiles;
                gpe gpeVar = (gpe) obj;
                lph lphVar = gqe.a;
                if (gpeVar != null && gpeVar.a.isPresent()) {
                    lnq it = ((inv) gpeVar.a.get()).d().iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            File file = new File(((ins) it.next()).b);
                            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                                for (File file2 : listFiles) {
                                    if (file2 != null && file2.getName().endsWith("collections_table")) {
                                        empty = Optional.of(file2);
                                        break loop0;
                                    }
                                }
                                continue;
                            }
                        } else {
                            empty = Optional.empty();
                            break;
                        }
                    }
                    if (empty.isPresent()) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream((File) empty.get());
                            mnl a2 = mnl.a();
                            ((lpe) ((lpe) gqe.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/kgcollections/impl/KnowledgeGraphCollectionsTableDownloaderImpl", "extractTableFromPackSet", 123, "KnowledgeGraphCollectionsTableDownloaderImpl.java")).v("[KnowledgeGraphCollectionsTableDownloaderImpl] reading KnowledgeGraphCollectionsTable from path %s.", ((File) empty.get()).getAbsolutePath());
                            Optional of = Optional.of((mrs) mnz.parseFrom(mrs.a, fileInputStream, a2));
                            fileInputStream.close();
                            return of;
                        } catch (IOException e) {
                            ((lpe) ((lpe) ((lpe) gqe.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/textclassifier/model/kgcollections/impl/KnowledgeGraphCollectionsTableDownloaderImpl", "extractTableFromPackSet", 129, "KnowledgeGraphCollectionsTableDownloaderImpl.java")).v("[KnowledgeGraphCollectionsTableDownloaderImpl] Failed to read KnowledgeGraphCollectionsTable from path %s.", ((File) empty.get()).getAbsolutePath());
                        }
                    }
                    return Optional.empty();
                }
                return Optional.empty();
            }
        }, this.e);
        mgb.V(g).a(new Callable() { // from class: gqd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ((Optional) mgb.P(g)).ifPresent(new gqc(gqe.this, 0));
                return 0;
            }
        }, this.e);
    }

    public final synchronized void c(mrs mrsVar) {
        this.f = Optional.of(mrsVar);
        Collection.EL.stream(this.c).forEach(new gqc(mrsVar, 1));
    }
}
