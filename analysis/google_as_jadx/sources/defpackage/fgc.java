package defpackage;

import android.content.res.AssetFileDescriptor;
import j$.nio.channels.DesugarChannels;
import j$.time.Duration;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fgc  reason: default package */
/* loaded from: classes.dex */
final class fgc extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ fgd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgc(fgd fgdVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = fgdVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fgc) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(1:(6:4|5|(1:7)|8|9|10)(1:12))(6:30|(1:32)|33|(3:37|38|39)|9|10)|13|14|15|16|(1:18)|19|20|(1:22)(1:26)|(6:24|5|(0)|8|9|10)|25|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a1, code lost:
        if (r11 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ff, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0100, code lost:
        ((defpackage.lpe) ((defpackage.lpe) defpackage.fli.a.g()).i(r3)).s("Refraction: Failed to load vocab");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0131  */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [fgd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        ?? r1;
        Object obj2;
        mns createBuilder;
        oeq oeqVar = oeq.a;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                obj2 = this.a;
                obr.k(obj);
                Duration duration = fgd.a;
                ((fgd) obj2).i = (Map) obj;
                fgd fgdVar = this.c;
                createBuilder = bgp.a.createBuilder();
                mrz mrzVar = mrz.AIAI_ECHO_APP_SUGGESTIONS_REFRACTION_LOAD_ASSESTS;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                egr egrVar = fgdVar.h;
                bgp bgpVar = (bgp) createBuilder.b;
                bgpVar.c = mrzVar.bu;
                bgpVar.b |= 1;
                egrVar.s((bgp) createBuilder.m());
                return ocn.a;
            }
            r1 = this.a;
            obr.k(obj);
        } else {
            obr.k(obj);
            fgd fgdVar2 = this.c;
            if (((exb) fgdVar2.f.f()).x) {
                fgdVar2.g.isPresent();
            }
            fgd fgdVar3 = this.c;
            if (fgdVar3.j == null || fgdVar3.i.isEmpty()) {
                r1 = this.c;
                this.a = r1;
                this.b = 1;
                try {
                    AssetFileDescriptor openFd = r1.d.getAssets().openFd("refraction/refraction_model.tflite");
                    ogo.d(openFd, "openFd(...)");
                    FileChannel convertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(new FileInputStream(openFd.getFileDescriptor()).getChannel());
                    ogo.d(convertMaybeLegacyFileChannelFromLibrary, "getChannel(...)");
                    MappedByteBuffer map = convertMaybeLegacyFileChannelFromLibrary.map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getDeclaredLength());
                    ogo.d(map, "map(...)");
                    convertMaybeLegacyFileChannelFromLibrary.close();
                    openFd.close();
                    obj = obr.bi(map, new pap());
                } catch (Exception e) {
                    ((lpe) ((lpe) fli.a.g()).i(e)).s("Refraction: Failed to load model");
                    obj = null;
                }
            }
            return ocn.a;
        }
        Duration duration2 = fgd.a;
        ((fgd) r1).j = (paq) obj;
        fgd fgdVar4 = this.c;
        this.a = fgdVar4;
        this.b = 2;
        Map map2 = odd.a;
        Map linkedHashMap = new LinkedHashMap();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fgdVar4.d.getAssets().open("refraction/refraction_vocab.txt")));
        String readLine = bufferedReader.readLine();
        int i2 = 0;
        while (readLine != null) {
            linkedHashMap.put(readLine, new Integer(i2));
            readLine = bufferedReader.readLine();
            i2++;
        }
        bufferedReader.close();
        if (linkedHashMap.size() != 200) {
            ((lpe) fli.a.g()).s("Refraction: Vocab file was incomplete or corrupt");
        } else {
            map2 = linkedHashMap;
        }
        if (map2 != oeqVar) {
            obj2 = fgdVar4;
            obj = map2;
            Duration duration3 = fgd.a;
            ((fgd) obj2).i = (Map) obj;
            fgd fgdVar5 = this.c;
            createBuilder = bgp.a.createBuilder();
            mrz mrzVar2 = mrz.AIAI_ECHO_APP_SUGGESTIONS_REFRACTION_LOAD_ASSESTS;
            if (!createBuilder.b.isMutable()) {
            }
            egr egrVar2 = fgdVar5.h;
            bgp bgpVar2 = (bgp) createBuilder.b;
            bgpVar2.c = mrzVar2.bu;
            bgpVar2.b |= 1;
            egrVar2.s((bgp) createBuilder.m());
            return ocn.a;
        }
        return oeqVar;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fgc(this.c, oeiVar);
    }
}
