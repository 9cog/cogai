package defpackage;

import android.util.JsonWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
/* compiled from: PG */
/* renamed from: iiu  reason: default package */
/* loaded from: classes.dex */
public final class iiu implements inj {
    private final nzn a;

    public iiu(maq maqVar) {
        this.a = new nzn(maqVar, "ManifestInstanceFetcher");
    }

    @Override // defpackage.ilo
    public final String a() {
        return "ManifestInstanceFetcher";
    }

    @Override // defpackage.inj
    public final ing b(ino inoVar) {
        if (inoVar.n().a("manifest_instance") != null) {
            return ing.c();
        }
        return null;
    }

    @Override // defpackage.ilc
    public final man c(ily ilyVar) {
        return this.a.u(ilyVar);
    }

    @Override // defpackage.inj
    public final man d(final ino inoVar, inh inhVar, final File file) {
        return this.a.v(inoVar.o(), new imw() { // from class: iit
            @Override // defpackage.imw
            public final Object a(ilb ilbVar) {
                ino inoVar2 = ino.this;
                File file2 = file;
                try {
                    ijj ijjVar = (ijj) inoVar2.n().a("manifest_instance");
                    if (ijjVar != null) {
                        lub lubVar = new lub();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            lubVar.c(fileOutputStream);
                            lubVar = new lub();
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, "UTF-8");
                            lubVar.c(outputStreamWriter);
                            JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                            lubVar.c(jsonWriter);
                            jsonWriter.setIndent("  ");
                            jsonWriter.beginObject();
                            jsonWriter.name("packs");
                            jsonWriter.beginArray();
                            for (ino inoVar3 : ijjVar.i()) {
                                jsonWriter.beginObject();
                                ily o = inoVar3.o();
                                jsonWriter.name("namespace").value(((ikq) o).a);
                                jsonWriter.name("name").value(((ikq) o).b);
                                jsonWriter.name("compressed_size").value(inoVar3.c());
                                jsonWriter.name("size").value(inoVar3.d());
                                jsonWriter.name("verify_sizes").value(inoVar3.m());
                                jsonWriter.name("download_priority").value(inoVar3.a());
                                if (!inoVar3.l().equals(ino.p)) {
                                    jsonWriter.name("expiry_date").value(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssX", iik.a).format(inoVar3.l()));
                                }
                                jsonWriter.name("download_urls");
                                jsonWriter.beginArray();
                                lgq g = inoVar3.g();
                                int i = ((lmc) g).c;
                                for (int i2 = 0; i2 < i; i2++) {
                                    jsonWriter.value((String) g.get(i2));
                                }
                                jsonWriter.endArray();
                                String k = inoVar3.k();
                                if (k != null) {
                                    jsonWriter.name("download_packing_scheme");
                                    jsonWriter.value(k);
                                }
                                jsonWriter.name("validation_schemes");
                                jsonWriter.beginArray();
                                lgq h = inoVar3.h();
                                int i3 = ((lmc) h).c;
                                for (int i4 = 0; i4 < i3; i4++) {
                                    jsonWriter.value((String) h.get(i4));
                                }
                                jsonWriter.endArray();
                                hfc.v(jsonWriter, inoVar3.n());
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                            hfc.v(jsonWriter, ijjVar.d());
                            jsonWriter.endObject();
                            lubVar.close();
                            return new ini("manifest-instance://".concat(String.valueOf(String.valueOf(ijjVar.e()))));
                        } finally {
                        }
                    } else {
                        throw new IllegalArgumentException("Expected extra is not present: manifest_instance");
                    }
                } catch (ClassCastException e) {
                    throw new IllegalArgumentException("Unexpected superpack manifest object type", e);
                }
            }
        });
    }
}
