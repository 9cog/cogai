package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.speech.RecognitionService;
import com.google.android.as.R;
import com.google.protobuf.contrib.android.ProtoParsers$InternalDontUse;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jun  reason: default package */
/* loaded from: classes.dex */
public final class jun implements hpw {
    final kzi a;
    final /* synthetic */ juo b;

    public jun(juo juoVar, kzi kziVar) {
        this.b = juoVar;
        this.a = (kziVar.e() && ((jtx) kziVar.b()).e()) ? kziVar : kyi.a;
    }

    @Override // defpackage.hpw
    public final void a() {
        kzi kziVar = this.a;
        if (kziVar.e()) {
            ((jtx) kziVar.b()).a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:348:0x0951, code lost:
        if ((r5 & 67108864) != 0) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0309 A[Catch: all -> 0x0753, TryCatch #1 {all -> 0x0753, blocks: (B:19:0x0089, B:21:0x0098, B:22:0x009b, B:24:0x00a7, B:25:0x00ad, B:27:0x00bc, B:29:0x00c8, B:31:0x00d0, B:32:0x00d3, B:34:0x00df, B:35:0x00e5, B:37:0x00f7, B:53:0x0140, B:55:0x0148, B:57:0x014c, B:149:0x0330, B:151:0x035c, B:332:0x090d, B:334:0x0916, B:336:0x091a, B:337:0x091c, B:338:0x0935, B:340:0x093d, B:349:0x0953, B:343:0x0944, B:345:0x0948, B:347:0x094e, B:350:0x0993, B:352:0x099f, B:354:0x09a4, B:356:0x09a8, B:357:0x09aa, B:358:0x09b7, B:360:0x09bf, B:362:0x09c4, B:152:0x0373, B:154:0x0379, B:156:0x0398, B:158:0x039e, B:160:0x03a9, B:162:0x03f1, B:163:0x0415, B:165:0x041d, B:167:0x0429, B:168:0x0439, B:169:0x043e, B:171:0x0448, B:172:0x0475, B:174:0x047e, B:176:0x0494, B:179:0x04da, B:177:0x04a8, B:178:0x04b6, B:155:0x0383, B:59:0x0154, B:60:0x015a, B:62:0x0160, B:64:0x0176, B:65:0x0179, B:67:0x0187, B:68:0x018d, B:70:0x019a, B:72:0x019e, B:73:0x01a0, B:75:0x01b5, B:76:0x01b8, B:78:0x01ca, B:80:0x01d0, B:82:0x01d6, B:84:0x01de, B:85:0x01e4, B:87:0x01ea, B:89:0x01f8, B:92:0x0201, B:108:0x021c, B:110:0x0224, B:111:0x0227, B:112:0x0236, B:114:0x023e, B:115:0x0241, B:116:0x024e, B:118:0x0254, B:120:0x0260, B:125:0x0279, B:127:0x0298, B:128:0x029a, B:130:0x02a4, B:131:0x02a7, B:133:0x02bf, B:134:0x02c1, B:136:0x02c9, B:137:0x02cc, B:139:0x02e6, B:140:0x02e9, B:142:0x02fb, B:144:0x0309, B:145:0x030c, B:147:0x031b, B:148:0x0321, B:40:0x00fe, B:42:0x0106, B:44:0x0115, B:46:0x011c, B:48:0x0126, B:49:0x0129, B:51:0x0135, B:52:0x013b, B:45:0x0118, B:180:0x04f0, B:181:0x04f7, B:28:0x00c1, B:184:0x04fe, B:186:0x0523, B:188:0x052a, B:190:0x0541, B:191:0x0544, B:193:0x055c, B:194:0x055f, B:196:0x059a, B:197:0x05b3, B:187:0x0528, B:198:0x0601, B:200:0x0608, B:202:0x060c, B:203:0x060e, B:205:0x0614, B:207:0x0618, B:208:0x061a, B:213:0x062a, B:215:0x069c, B:220:0x06b3, B:223:0x0734, B:225:0x0738, B:226:0x073d, B:228:0x0748, B:230:0x074c, B:233:0x0756, B:235:0x075b, B:237:0x075f, B:239:0x0763, B:241:0x076b, B:243:0x078f, B:244:0x07a6, B:252:0x07eb, B:254:0x07fa, B:259:0x0808, B:261:0x081f, B:264:0x0828, B:274:0x0839, B:277:0x0852, B:287:0x0863, B:331:0x08fe, B:288:0x0877, B:291:0x0880, B:301:0x0895, B:304:0x08ae, B:314:0x08c3, B:317:0x08d1, B:330:0x08ec, B:249:0x07bd, B:251:0x07c5), top: B:375:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x031b A[Catch: all -> 0x0753, TryCatch #1 {all -> 0x0753, blocks: (B:19:0x0089, B:21:0x0098, B:22:0x009b, B:24:0x00a7, B:25:0x00ad, B:27:0x00bc, B:29:0x00c8, B:31:0x00d0, B:32:0x00d3, B:34:0x00df, B:35:0x00e5, B:37:0x00f7, B:53:0x0140, B:55:0x0148, B:57:0x014c, B:149:0x0330, B:151:0x035c, B:332:0x090d, B:334:0x0916, B:336:0x091a, B:337:0x091c, B:338:0x0935, B:340:0x093d, B:349:0x0953, B:343:0x0944, B:345:0x0948, B:347:0x094e, B:350:0x0993, B:352:0x099f, B:354:0x09a4, B:356:0x09a8, B:357:0x09aa, B:358:0x09b7, B:360:0x09bf, B:362:0x09c4, B:152:0x0373, B:154:0x0379, B:156:0x0398, B:158:0x039e, B:160:0x03a9, B:162:0x03f1, B:163:0x0415, B:165:0x041d, B:167:0x0429, B:168:0x0439, B:169:0x043e, B:171:0x0448, B:172:0x0475, B:174:0x047e, B:176:0x0494, B:179:0x04da, B:177:0x04a8, B:178:0x04b6, B:155:0x0383, B:59:0x0154, B:60:0x015a, B:62:0x0160, B:64:0x0176, B:65:0x0179, B:67:0x0187, B:68:0x018d, B:70:0x019a, B:72:0x019e, B:73:0x01a0, B:75:0x01b5, B:76:0x01b8, B:78:0x01ca, B:80:0x01d0, B:82:0x01d6, B:84:0x01de, B:85:0x01e4, B:87:0x01ea, B:89:0x01f8, B:92:0x0201, B:108:0x021c, B:110:0x0224, B:111:0x0227, B:112:0x0236, B:114:0x023e, B:115:0x0241, B:116:0x024e, B:118:0x0254, B:120:0x0260, B:125:0x0279, B:127:0x0298, B:128:0x029a, B:130:0x02a4, B:131:0x02a7, B:133:0x02bf, B:134:0x02c1, B:136:0x02c9, B:137:0x02cc, B:139:0x02e6, B:140:0x02e9, B:142:0x02fb, B:144:0x0309, B:145:0x030c, B:147:0x031b, B:148:0x0321, B:40:0x00fe, B:42:0x0106, B:44:0x0115, B:46:0x011c, B:48:0x0126, B:49:0x0129, B:51:0x0135, B:52:0x013b, B:45:0x0118, B:180:0x04f0, B:181:0x04f7, B:28:0x00c1, B:184:0x04fe, B:186:0x0523, B:188:0x052a, B:190:0x0541, B:191:0x0544, B:193:0x055c, B:194:0x055f, B:196:0x059a, B:197:0x05b3, B:187:0x0528, B:198:0x0601, B:200:0x0608, B:202:0x060c, B:203:0x060e, B:205:0x0614, B:207:0x0618, B:208:0x061a, B:213:0x062a, B:215:0x069c, B:220:0x06b3, B:223:0x0734, B:225:0x0738, B:226:0x073d, B:228:0x0748, B:230:0x074c, B:233:0x0756, B:235:0x075b, B:237:0x075f, B:239:0x0763, B:241:0x076b, B:243:0x078f, B:244:0x07a6, B:252:0x07eb, B:254:0x07fa, B:259:0x0808, B:261:0x081f, B:264:0x0828, B:274:0x0839, B:277:0x0852, B:287:0x0863, B:331:0x08fe, B:288:0x0877, B:291:0x0880, B:301:0x0895, B:304:0x08ae, B:314:0x08c3, B:317:0x08d1, B:330:0x08ec, B:249:0x07bd, B:251:0x07c5), top: B:375:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x081f A[Catch: all -> 0x0753, TryCatch #1 {all -> 0x0753, blocks: (B:19:0x0089, B:21:0x0098, B:22:0x009b, B:24:0x00a7, B:25:0x00ad, B:27:0x00bc, B:29:0x00c8, B:31:0x00d0, B:32:0x00d3, B:34:0x00df, B:35:0x00e5, B:37:0x00f7, B:53:0x0140, B:55:0x0148, B:57:0x014c, B:149:0x0330, B:151:0x035c, B:332:0x090d, B:334:0x0916, B:336:0x091a, B:337:0x091c, B:338:0x0935, B:340:0x093d, B:349:0x0953, B:343:0x0944, B:345:0x0948, B:347:0x094e, B:350:0x0993, B:352:0x099f, B:354:0x09a4, B:356:0x09a8, B:357:0x09aa, B:358:0x09b7, B:360:0x09bf, B:362:0x09c4, B:152:0x0373, B:154:0x0379, B:156:0x0398, B:158:0x039e, B:160:0x03a9, B:162:0x03f1, B:163:0x0415, B:165:0x041d, B:167:0x0429, B:168:0x0439, B:169:0x043e, B:171:0x0448, B:172:0x0475, B:174:0x047e, B:176:0x0494, B:179:0x04da, B:177:0x04a8, B:178:0x04b6, B:155:0x0383, B:59:0x0154, B:60:0x015a, B:62:0x0160, B:64:0x0176, B:65:0x0179, B:67:0x0187, B:68:0x018d, B:70:0x019a, B:72:0x019e, B:73:0x01a0, B:75:0x01b5, B:76:0x01b8, B:78:0x01ca, B:80:0x01d0, B:82:0x01d6, B:84:0x01de, B:85:0x01e4, B:87:0x01ea, B:89:0x01f8, B:92:0x0201, B:108:0x021c, B:110:0x0224, B:111:0x0227, B:112:0x0236, B:114:0x023e, B:115:0x0241, B:116:0x024e, B:118:0x0254, B:120:0x0260, B:125:0x0279, B:127:0x0298, B:128:0x029a, B:130:0x02a4, B:131:0x02a7, B:133:0x02bf, B:134:0x02c1, B:136:0x02c9, B:137:0x02cc, B:139:0x02e6, B:140:0x02e9, B:142:0x02fb, B:144:0x0309, B:145:0x030c, B:147:0x031b, B:148:0x0321, B:40:0x00fe, B:42:0x0106, B:44:0x0115, B:46:0x011c, B:48:0x0126, B:49:0x0129, B:51:0x0135, B:52:0x013b, B:45:0x0118, B:180:0x04f0, B:181:0x04f7, B:28:0x00c1, B:184:0x04fe, B:186:0x0523, B:188:0x052a, B:190:0x0541, B:191:0x0544, B:193:0x055c, B:194:0x055f, B:196:0x059a, B:197:0x05b3, B:187:0x0528, B:198:0x0601, B:200:0x0608, B:202:0x060c, B:203:0x060e, B:205:0x0614, B:207:0x0618, B:208:0x061a, B:213:0x062a, B:215:0x069c, B:220:0x06b3, B:223:0x0734, B:225:0x0738, B:226:0x073d, B:228:0x0748, B:230:0x074c, B:233:0x0756, B:235:0x075b, B:237:0x075f, B:239:0x0763, B:241:0x076b, B:243:0x078f, B:244:0x07a6, B:252:0x07eb, B:254:0x07fa, B:259:0x0808, B:261:0x081f, B:264:0x0828, B:274:0x0839, B:277:0x0852, B:287:0x0863, B:331:0x08fe, B:288:0x0877, B:291:0x0880, B:301:0x0895, B:304:0x08ae, B:314:0x08c3, B:317:0x08d1, B:330:0x08ec, B:249:0x07bd, B:251:0x07c5), top: B:375:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0877 A[Catch: all -> 0x0753, TryCatch #1 {all -> 0x0753, blocks: (B:19:0x0089, B:21:0x0098, B:22:0x009b, B:24:0x00a7, B:25:0x00ad, B:27:0x00bc, B:29:0x00c8, B:31:0x00d0, B:32:0x00d3, B:34:0x00df, B:35:0x00e5, B:37:0x00f7, B:53:0x0140, B:55:0x0148, B:57:0x014c, B:149:0x0330, B:151:0x035c, B:332:0x090d, B:334:0x0916, B:336:0x091a, B:337:0x091c, B:338:0x0935, B:340:0x093d, B:349:0x0953, B:343:0x0944, B:345:0x0948, B:347:0x094e, B:350:0x0993, B:352:0x099f, B:354:0x09a4, B:356:0x09a8, B:357:0x09aa, B:358:0x09b7, B:360:0x09bf, B:362:0x09c4, B:152:0x0373, B:154:0x0379, B:156:0x0398, B:158:0x039e, B:160:0x03a9, B:162:0x03f1, B:163:0x0415, B:165:0x041d, B:167:0x0429, B:168:0x0439, B:169:0x043e, B:171:0x0448, B:172:0x0475, B:174:0x047e, B:176:0x0494, B:179:0x04da, B:177:0x04a8, B:178:0x04b6, B:155:0x0383, B:59:0x0154, B:60:0x015a, B:62:0x0160, B:64:0x0176, B:65:0x0179, B:67:0x0187, B:68:0x018d, B:70:0x019a, B:72:0x019e, B:73:0x01a0, B:75:0x01b5, B:76:0x01b8, B:78:0x01ca, B:80:0x01d0, B:82:0x01d6, B:84:0x01de, B:85:0x01e4, B:87:0x01ea, B:89:0x01f8, B:92:0x0201, B:108:0x021c, B:110:0x0224, B:111:0x0227, B:112:0x0236, B:114:0x023e, B:115:0x0241, B:116:0x024e, B:118:0x0254, B:120:0x0260, B:125:0x0279, B:127:0x0298, B:128:0x029a, B:130:0x02a4, B:131:0x02a7, B:133:0x02bf, B:134:0x02c1, B:136:0x02c9, B:137:0x02cc, B:139:0x02e6, B:140:0x02e9, B:142:0x02fb, B:144:0x0309, B:145:0x030c, B:147:0x031b, B:148:0x0321, B:40:0x00fe, B:42:0x0106, B:44:0x0115, B:46:0x011c, B:48:0x0126, B:49:0x0129, B:51:0x0135, B:52:0x013b, B:45:0x0118, B:180:0x04f0, B:181:0x04f7, B:28:0x00c1, B:184:0x04fe, B:186:0x0523, B:188:0x052a, B:190:0x0541, B:191:0x0544, B:193:0x055c, B:194:0x055f, B:196:0x059a, B:197:0x05b3, B:187:0x0528, B:198:0x0601, B:200:0x0608, B:202:0x060c, B:203:0x060e, B:205:0x0614, B:207:0x0618, B:208:0x061a, B:213:0x062a, B:215:0x069c, B:220:0x06b3, B:223:0x0734, B:225:0x0738, B:226:0x073d, B:228:0x0748, B:230:0x074c, B:233:0x0756, B:235:0x075b, B:237:0x075f, B:239:0x0763, B:241:0x076b, B:243:0x078f, B:244:0x07a6, B:252:0x07eb, B:254:0x07fa, B:259:0x0808, B:261:0x081f, B:264:0x0828, B:274:0x0839, B:277:0x0852, B:287:0x0863, B:331:0x08fe, B:288:0x0877, B:291:0x0880, B:301:0x0895, B:304:0x08ae, B:314:0x08c3, B:317:0x08d1, B:330:0x08ec, B:249:0x07bd, B:251:0x07c5), top: B:375:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0321 A[SYNTHETIC] */
    @Override // defpackage.hpw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(naa naaVar) {
        kvz kvzVar;
        Throwable th;
        int i;
        String str;
        kvz kvzVar2;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        mzw mzwVar;
        List lxnVar;
        Object ae;
        mzk mzkVar;
        String str6;
        String str7;
        moo mooVar;
        int C;
        String str8 = "handleFinalResult";
        kvz p = this.b.z.p("handleSodaEvent");
        try {
            ((lnz) ((lnz) juo.a.c()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", "handleSodaEvent", 805, "SodaSpeechRecognizer.java")).v("#handleSodaEvent: %s", naaVar);
            i = naaVar.b;
            str = "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener";
        } catch (Throwable th2) {
            th = th2;
            kvzVar = p;
        }
        try {
            if ((i & 2) != 0) {
                mzz mzzVar = naaVar.d;
                if (mzzVar == null) {
                    try {
                        mzzVar = mzz.a;
                    } catch (Throwable th3) {
                        th = th3;
                        kvzVar = p;
                        try {
                            kvzVar.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                        throw th;
                    }
                }
                int i2 = mzzVar.b;
                if (i2 == 1) {
                    mzk mzkVar2 = (mzk) mzzVar.c;
                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", "handleFinalResult", 911, "SodaSpeechRecognizer.java")).t("#handleFinalResult: %d hyp", mzkVar2.c.size());
                    mns createBuilder = jsz.a.createBuilder();
                    String str9 = mzzVar.f;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    jsz jszVar = (jsz) mnzVar;
                    str9.getClass();
                    kvzVar2 = p;
                    jszVar.b |= 1;
                    jszVar.f = str9;
                    moo mooVar2 = mzkVar2.c;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    jsz jszVar2 = (jsz) createBuilder.b;
                    moo mooVar3 = jszVar2.c;
                    if (!mooVar3.c()) {
                        jszVar2.c = mnz.mutableCopy(mooVar3);
                    }
                    mmh.addAll(mooVar2, jszVar2.c);
                    int size = mzkVar2.c.size();
                    float[] fArr = new float[size];
                    if (size == 0) {
                        lxnVar = Collections.emptyList();
                    } else {
                        lxnVar = new lxn(fArr, 0, size);
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    jsz jszVar3 = (jsz) createBuilder.b;
                    moe moeVar = jszVar3.d;
                    if (!moeVar.c()) {
                        jszVar3.d = mnz.mutableCopy(moeVar);
                    }
                    mmh.addAll(lxnVar, jszVar3.d);
                    mnx mnxVar = mxr.b;
                    mzkVar2.c(mnxVar);
                    mnn mnnVar = mzkVar2.i;
                    mnw mnwVar = mnxVar.d;
                    if (mnwVar.c) {
                        Object k = mnnVar.k(mnwVar);
                        if (k != null && ((List) k).size() != 0) {
                            mnx mnxVar2 = mxr.b;
                            mzkVar2.c(mnxVar2);
                            Object k2 = mzkVar2.i.k(mnxVar2.d);
                            if (k2 == null) {
                                ae = mnxVar2.b;
                            } else {
                                ae = mnxVar2.ae(k2);
                            }
                            Iterable iterable = (Iterable) ae;
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            jsz jszVar4 = (jsz) createBuilder.b;
                            moo mooVar4 = jszVar4.e;
                            if (!mooVar4.c()) {
                                jszVar4.e = mnz.mutableCopy(mooVar4);
                            }
                            mmh.addAll(iterable, jszVar4.e);
                        }
                        jut jutVar = this.b.k;
                        if (jutVar.v || jutVar.w || jutVar.p.isPresent()) {
                            Iterator it = mzkVar2.d.iterator();
                            while (it.hasNext()) {
                                mzq mzqVar = (mzq) it.next();
                                mns createBuilder2 = jtq.a.createBuilder();
                                moo mooVar5 = mzqVar.c;
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                jtq jtqVar = (jtq) createBuilder2.b;
                                Iterator it2 = it;
                                moo mooVar6 = jtqVar.c;
                                if (!mooVar6.c()) {
                                    jtqVar.c = mnz.mutableCopy(mooVar6);
                                }
                                mmh.addAll(mooVar5, jtqVar.c);
                                if (this.b.k.v) {
                                    naf nafVar = mzkVar2.f;
                                    if (nafVar == null) {
                                        nafVar = naf.a;
                                    }
                                    mzkVar = mzkVar2;
                                    str6 = str;
                                    long j = mzqVar.d + (nafVar.c / 1000);
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    jtq jtqVar2 = (jtq) createBuilder2.b;
                                    jtqVar2.b |= 1;
                                    jtqVar2.d = j;
                                } else {
                                    mzkVar = mzkVar2;
                                    str6 = str;
                                }
                                juo juoVar = this.b;
                                if (juoVar.i != 0 && juoVar.k.w && mzqVar.f.size() != 0) {
                                    Iterator it3 = mzqVar.f.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            nag nagVar = (nag) it3.next();
                                            if (nagVar.b == this.b.i) {
                                                int B = a.B(nagVar.c);
                                                if (B == 0) {
                                                    B = 1;
                                                }
                                                int i3 = B - 1;
                                                int i4 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? 6 : 5 : 4 : 3 : 2 : 1;
                                                if (!createBuilder2.b.isMutable()) {
                                                    createBuilder2.o();
                                                }
                                                jtq jtqVar3 = (jtq) createBuilder2.b;
                                                jtqVar3.e = i4 - 1;
                                                jtqVar3.b |= 2;
                                            }
                                        } else {
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            jtq jtqVar4 = (jtq) createBuilder2.b;
                                            jtqVar4.e = 0;
                                            jtqVar4.b |= 2;
                                        }
                                    }
                                }
                                if ((mzqVar.b & 2) != 0 && this.b.k.p.isPresent() && (C = a.C(((myq) this.b.k.p.get()).c)) != 0 && C != 1) {
                                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", str8, 951, "SodaSpeechRecognizer.java")).s("Setting diarization info in soda response");
                                    mns createBuilder3 = jsy.a.createBuilder();
                                    mzi mziVar = mzqVar.e;
                                    if (mziVar == null) {
                                        mziVar = mzi.a;
                                    }
                                    String str10 = mziVar.b;
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar2 = createBuilder3.b;
                                    jsy jsyVar = (jsy) mnzVar2;
                                    str10.getClass();
                                    str7 = str8;
                                    jsyVar.b |= 1;
                                    jsyVar.c = str10;
                                    mzi mziVar2 = mzqVar.e;
                                    if (mziVar2 == null) {
                                        mziVar2 = mzi.a;
                                    }
                                    boolean z2 = mziVar2.c;
                                    if (!mnzVar2.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    jsy jsyVar2 = (jsy) createBuilder3.b;
                                    jsyVar2.b |= 2;
                                    jsyVar2.d = z2;
                                    jsy jsyVar3 = (jsy) createBuilder3.m();
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    jtq jtqVar5 = (jtq) createBuilder2.b;
                                    jsyVar3.getClass();
                                    jtqVar5.f = jsyVar3;
                                    jtqVar5.b |= 4;
                                    jtq jtqVar6 = (jtq) createBuilder2.m();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    jsz jszVar5 = (jsz) createBuilder.b;
                                    jtqVar6.getClass();
                                    mooVar = jszVar5.g;
                                    if (mooVar.c()) {
                                        jszVar5.g = mnz.mutableCopy(mooVar);
                                    }
                                    jszVar5.g.add(jtqVar6);
                                    str = str6;
                                    it = it2;
                                    mzkVar2 = mzkVar;
                                    str8 = str7;
                                }
                                str7 = str8;
                                jtq jtqVar62 = (jtq) createBuilder2.m();
                                if (!createBuilder.b.isMutable()) {
                                }
                                jsz jszVar52 = (jsz) createBuilder.b;
                                jtqVar62.getClass();
                                mooVar = jszVar52.g;
                                if (mooVar.c()) {
                                }
                                jszVar52.g.add(jtqVar62);
                                str = str6;
                                it = it2;
                                mzkVar2 = mzkVar;
                                str8 = str7;
                            }
                        }
                        jur jurVar = this.b.l;
                        jsz jszVar6 = (jsz) createBuilder.m();
                        str2 = str;
                        ((lnz) ((lnz) jto.a.c()).j(str2, "onResults", 237, "RecognitionClient.java")).v("#onResults: %s", jszVar6);
                        if (((jtn) jurVar).a.get()) {
                            ((lnz) ((lnz) jto.a.h()).j(str2, "onResults", 239, "RecognitionClient.java")).s("#onResults already finished - ignoring");
                        } else {
                            if (!jto.b(jszVar6)) {
                                ((jtn) jurVar).c.set(true);
                            } else {
                                ((lnz) ((lnz) jto.a.f()).j(str2, "onResults", 246, "RecognitionClient.java")).s("#onResults empty final recognition results");
                            }
                            if (!jto.b(jszVar6) || ((jtn) jurVar).f.c.i) {
                                ((lnz) ((lnz) jto.a.f()).j(str2, "onResults", 251, "RecognitionClient.java")).v("#onResults withSpeech: %b", Boolean.valueOf(((jtn) jurVar).c.get()));
                                jur jurVar2 = ((jtn) jurVar).f.e;
                                Bundle bundle = new Bundle();
                                bundle.putStringArrayList("results_recognition", new ArrayList<>(jszVar6.c));
                                bundle.putString("current_locale", jszVar6.f);
                                if (jszVar6.e.size() > 0) {
                                    bundle.putParcelableArrayList("results_alternatives", (ArrayList) Collection.EL.stream(jszVar6.e).map(new jvb(0)).collect(Collectors.toCollection(new Supplier() { // from class: jvc
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            return new ArrayList();
                                        }
                                    })));
                                }
                                if (jszVar6.d.size() > 0) {
                                    Object[] array = jszVar6.d.toArray();
                                    int length = array.length;
                                    float[] fArr2 = new float[length];
                                    for (int i5 = 0; i5 < length; i5++) {
                                        Object obj = array[i5];
                                        hgz.at(obj);
                                        fArr2[i5] = ((Number) obj).floatValue();
                                    }
                                    bundle.putFloatArray("confidence_scores", fArr2);
                                }
                                int i6 = us.a;
                                if (jszVar6.g.size() > 0) {
                                    bundle.putParcelableArrayList("recognition_parts", (ArrayList) Collection.EL.stream(jszVar6.g).filter(new Predicate() { // from class: jvd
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
                                        public final boolean test(Object obj2) {
                                            if (((jtq) obj2).c.size() > 0) {
                                                return true;
                                            }
                                            return false;
                                        }
                                    }).map(new jvb(2)).collect(Collectors.toCollection(new Supplier() { // from class: jvc
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            return new ArrayList();
                                        }
                                    })));
                                }
                                if (((jvl) jurVar2).b.i) {
                                    kbj kbjVar = ((jvl) jurVar2).d;
                                    ((jvv) kbjVar.b).a();
                                    if (jtd.c((Intent) kbjVar.c) == null) {
                                        bundle.putBoolean("final_result", true);
                                        kbj.c(new jvs((RecognitionService.Callback) kbjVar.a, bundle, 4));
                                    } else {
                                        kbj.c(new jvs((RecognitionService.Callback) kbjVar.a, bundle, 5));
                                    }
                                } else {
                                    kbj kbjVar2 = ((jvl) jurVar2).d;
                                    ((jvv) kbjVar2.b).a();
                                    kbj.c(new jvs((RecognitionService.Callback) kbjVar2.a, bundle, 6));
                                    ((jvv) kbjVar2.b).b.remove(kbjVar2.a);
                                }
                                ((jvl) jurVar2).c.e.ifPresent(new jvg(((jvl) jurVar2).a, jszVar6, 2));
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
                    }
                } else {
                    kvzVar2 = p;
                    str2 = "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener";
                    if (i2 == 2) {
                        ((lnz) ((lnz) ((lnz) juo.a.f()).g(5, TimeUnit.SECONDS)).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", "handlePartialResult", 999, "SodaSpeechRecognizer.java")).s("#handlePartialResult");
                        if (mzzVar.b == 2) {
                            mzwVar = (mzw) mzzVar.c;
                        } else {
                            mzwVar = mzw.a;
                        }
                        mns createBuilder4 = jtv.a.createBuilder();
                        String str11 = (String) mzwVar.c.get(0);
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar3 = createBuilder4.b;
                        jtv jtvVar = (jtv) mnzVar3;
                        str11.getClass();
                        jtvVar.b |= 1;
                        jtvVar.c = str11;
                        String str12 = mzzVar.f;
                        if (!mnzVar3.isMutable()) {
                            createBuilder4.o();
                        }
                        jtv jtvVar2 = (jtv) createBuilder4.b;
                        str12.getClass();
                        jtvVar2.b |= 4;
                        jtvVar2.e = str12;
                        jtv jtvVar3 = (jtv) createBuilder4.m();
                        jur jurVar3 = this.b.l;
                        ((lnz) ((lnz) jto.a.c()).j(str2, "onPartialResults", 258, "RecognitionClient.java")).v("#onPartialResults: %s", jtvVar3);
                        if (((jtn) jurVar3).a.get()) {
                            ((lnz) ((lnz) jto.a.h()).j(str2, "onPartialResults", 260, "RecognitionClient.java")).s("#onPartialResults already finished - ignoring");
                        } else {
                            jur jurVar4 = ((jtn) jurVar3).f.e;
                            Bundle bundle2 = new Bundle();
                            bundle2.putStringArrayList("results_recognition", hie.P(jtvVar3.c));
                            bundle2.putStringArrayList("android.speech.extra.UNSTABLE_TEXT", hie.P(jtvVar3.d));
                            bundle2.putString("current_locale", jtvVar3.e);
                            ((jvl) jurVar4).c.e.ifPresent(new jvg(((jvl) jurVar4).a, jtvVar3, 0));
                            ((jvl) jurVar4).d.b(bundle2);
                        }
                    }
                }
            } else {
                kvzVar2 = p;
                str2 = "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener";
                if ((i & 8) != 0) {
                    mzj mzjVar = naaVar.e;
                    if (mzjVar == null) {
                        mzjVar = mzj.a;
                    }
                    if ((mzjVar.b & 1) != 0) {
                        mzj mzjVar2 = naaVar.e;
                        if (mzjVar2 == null) {
                            mzjVar2 = mzj.a;
                        }
                        int B2 = dor.B(mzjVar2.c);
                        if (B2 == 0) {
                            B2 = 1;
                        }
                        if (B2 == 1) {
                            jur jurVar5 = this.b.l;
                            ((lnz) ((lnz) jto.a.f()).j(str2, "onStartOfSpeech", 174, "RecognitionClient.java")).s("#onStartOfSpeech");
                            ((jtn) jurVar5).b.set(true);
                            jur jurVar6 = ((jtn) jurVar5).f.e;
                            ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2", "onStartOfSpeech", 237, "RecognitionServiceImpl.java")).s("RecognitionService#onStartOfSpeech");
                            Object obj2 = ((jvl) jurVar6).d.a;
                            Objects.requireNonNull(obj2);
                            kbj.c(new jvt((RecognitionService.Callback) obj2, 2));
                            ((jvl) jurVar6).c.e.ifPresent(new jvi(((jvl) jurVar6).a, 0));
                            if (((jtn) jurVar5).f.c.g > 0) {
                                map mapVar = (map) DesugarAtomicReference.getAndUpdate(((jtn) jurVar5).d, new UnaryOperator() { // from class: jtj
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj3) {
                                        map mapVar2 = (map) obj3;
                                        if (mapVar2 != null) {
                                            mapVar2.cancel(false);
                                            return null;
                                        }
                                        return null;
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                            }
                        } else if (B2 == 2 || B2 == 4) {
                            jur jurVar7 = this.b.l;
                            ((lnz) ((lnz) jto.a.f()).j(str2, "onEndOfSpeech", 192, "RecognitionClient.java")).s("#onEndOfSpeech");
                            ((jtn) jurVar7).b.set(false);
                            jur jurVar8 = ((jtn) jurVar7).f.e;
                            ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2", "onEndOfSpeech", 244, "RecognitionServiceImpl.java")).s("RecognitionService#onEndOfSpeech");
                            Object obj3 = ((jvl) jurVar8).d.a;
                            Objects.requireNonNull(obj3);
                            kbj.c(new jvt((RecognitionService.Callback) obj3, 3));
                            ((jvl) jurVar8).c.e.ifPresent(new jvi(((jvl) jurVar8).a, 2));
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j2 = ((jtn) jurVar7).e;
                            jto jtoVar = ((jtn) jurVar7).f;
                            jut jutVar2 = jtoVar.c;
                            int i7 = jutVar2.f;
                            if (elapsedRealtime >= j2 + i7 && (i7 > 0 || !jutVar2.i)) {
                                jtoVar.f.d();
                            }
                            jut jutVar3 = ((jtn) jurVar7).f.c;
                            int i8 = jutVar3.g;
                            if (i8 > 0 && jutVar3.i) {
                                ((jtn) jurVar7).f(i8);
                            }
                        }
                    }
                } else if ((16777216 & i) != 0) {
                    mzs mzsVar = naaVar.j;
                    if (mzsVar == null) {
                        mzsVar = mzs.a;
                    }
                    if (mzsVar != null && mzsVar.c.size() > 0) {
                        jur jurVar9 = this.b.l;
                        ((lnz) ((lnz) jto.a.c()).j(str2, "onLangIdEvent", 268, "RecognitionClient.java")).v("#onLangIdEvent: %s", mzsVar);
                        if (((jtn) jurVar9).a.get()) {
                            ((lnz) ((lnz) jto.a.h()).j(str2, "onLangIdEvent", 270, "RecognitionClient.java")).s("#onLangIdEvent already finished - ignoring");
                        } else {
                            jur jurVar10 = ((jtn) jurVar9).f.e;
                            kbj kbjVar3 = ((jvl) jurVar10).d;
                            int B3 = dor.B(mzsVar.f);
                            if (B3 != 0 && B3 == 2 && mzsVar.c.size() > 0) {
                                ((lnz) ((lnz) jvv.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceWrapper$1", "languageDetection", 161, "RecognitionServiceWrapper.java")).v("ASR successfully switched locale to [%s]", ((mzt) mzsVar.c.get(0)).c);
                            }
                            Object obj4 = kbjVar3.c;
                            int i9 = us.a;
                            if (!((Intent) obj4).hasExtra("android.speech.extra.ENABLE_LANGUAGE_DETECTION") && !((Intent) obj4).hasExtra("android.speech.extra.ENABLE_LANGUAGE_SWITCH")) {
                                z = false;
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("detected_language", ((mzt) mzsVar.c.get(0)).c);
                                if (!z) {
                                    int B4 = dor.B(mzsVar.d);
                                    if (B4 == 0) {
                                        B4 = 1;
                                    }
                                    int i10 = B4 - 1;
                                    bundle3.putInt("language_detection_confidence_level", i10 != 0 ? i10 != 1 ? i10 != 2 ? 3 : 2 : 1 : 0);
                                    bundle3.putStringArrayList("top_locale_alternatives", hie.N(mzsVar.e));
                                    int B5 = dor.B(mzsVar.f);
                                    if (B5 == 0) {
                                        B5 = 1;
                                    }
                                    int i11 = B5 - 1;
                                    bundle3.putInt("language_switch_result", i11 != 0 ? i11 != 1 ? i11 != 2 ? 3 : 2 : 1 : 0);
                                    kbj.c(new jvs((RecognitionService.Callback) kbjVar3.a, bundle3, 1));
                                } else {
                                    int B6 = dor.B(mzsVar.d);
                                    if (B6 == 0) {
                                        B6 = 1;
                                    }
                                    int i12 = B6 - 1;
                                    if (i12 == 0) {
                                        str3 = "unknown_confidence";
                                    } else if (i12 != 1) {
                                        str3 = i12 != 2 ? "highly_confident" : "confident";
                                    } else {
                                        str3 = "not_confident";
                                    }
                                    bundle3.putString("language_detection_confidence_level", str3);
                                    bundle3.putStringArrayList("alternate_top_locales", hie.N(mzsVar.e));
                                    int B7 = dor.B(mzsVar.f);
                                    if (B7 == 0) {
                                        B7 = 1;
                                    }
                                    int i13 = B7 - 1;
                                    if (i13 == 0) {
                                        str4 = "no_switch";
                                    } else if (i13 != 1) {
                                        str4 = i13 != 2 ? "switch_skipped_no_model" : "switch_failed";
                                    } else {
                                        str4 = "switch_succeeded";
                                    }
                                    bundle3.putString("language_switch_result", str4);
                                    int E = a.E(mzsVar.g);
                                    if (E == 0) {
                                        E = 1;
                                    }
                                    int i14 = E - 1;
                                    if (i14 == 0) {
                                        str5 = "ready_to_switch";
                                    } else if (i14 == 1) {
                                        str5 = "switch_disabled_by_config";
                                    } else if (i14 != 2) {
                                        str5 = i14 != 3 ? "switch_current_language_confirmed" : "switch_reached_time_limit";
                                    } else {
                                        str5 = "switch_reached_max_number";
                                    }
                                    bundle3.putString("language_switch_readiness", str5);
                                    kbj.c(new jvs((RecognitionService.Callback) kbjVar3.a, bundle3, 0));
                                }
                                ((jvl) jurVar10).c.e.ifPresent(new jve(3));
                            }
                            z = true;
                            Bundle bundle32 = new Bundle();
                            bundle32.putString("detected_language", ((mzt) mzsVar.c.get(0)).c);
                            if (!z) {
                            }
                            ((jvl) jurVar10).c.e.ifPresent(new jve(3));
                        }
                    }
                }
            }
            if ((naaVar.b & 1048576) != 0) {
                myc mycVar = naaVar.h;
                if (mycVar == null) {
                    mycVar = myc.a;
                }
                ((lnz) ((lnz) gmy.a.f()).j("com/google/android/apps/miphone/aiai/speech/modules/AiAiSodaSpeechRecognizerModule$SodaMetricsLoggerWestworld", "logBatchMetricsEvent", 32, "AiAiSodaSpeechRecognizerModule.java")).v("[AiAi RecognitionService] batch metrics event received: %s", mycVar);
            }
            juo juoVar2 = this.b;
            if (juoVar2.k.j) {
                int i15 = naaVar.b;
                if ((i15 & 2) == 0) {
                    if ((i15 & 8) == 0) {
                        if ((32768 & i15) == 0) {
                        }
                    }
                }
                jur jurVar11 = juoVar2.l;
                ((lnz) ((lnz) jto.a.c()).j(str2, "onSodaEvent", 278, "RecognitionClient.java")).v("#onSodaEvent: %s", naaVar);
                jur jurVar12 = ((jtn) jurVar11).f.e;
                Bundle bundle4 = new Bundle();
                Bundle bundle5 = new Bundle();
                bundle5.putParcelable("protoparsers", new ProtoParsers$InternalDontUse(null, naaVar));
                bundle4.putParcelable("soda_event", bundle5);
                ((jvl) jurVar12).d.b(bundle4);
            }
            if (this.b.k.h.isPresent() && (naaVar.b & 32) != 0) {
                mzh mzhVar = naaVar.f;
                if (mzhVar == null) {
                    mzhVar = mzh.a;
                }
                this.b.s.d((int) (mzhVar.b * 100.0f));
            }
            kzi kziVar = this.a;
            if (kziVar.e() && (naaVar.b & 32) == 0) {
                ((jtx) kziVar.b()).b(naaVar);
            }
            kvzVar2.close();
        } catch (Throwable th5) {
            th = th5;
            th = th;
            kvzVar.close();
            throw th;
        }
    }

    @Override // defpackage.hpw
    public final void c() {
        kvz p = this.b.z.p("handleStart");
        try {
            juo juoVar = this.b;
            juo.b(juoVar.y.o(new jum(this, 0), juoVar.d), "Failed call #handleStart", new Object[0]);
            p.close();
        } catch (Throwable th) {
            try {
                p.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.hpw
    public final void d(final hqk hqkVar) {
        kvz p = this.b.z.p("handleStop");
        try {
            juo juoVar = this.b;
            juo.b(juoVar.y.o(new Callable() { // from class: jul
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    hqk hqkVar2 = hqkVar;
                    ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", "handleStop", 869, "SodaSpeechRecognizer.java")).v("#handleStop: %s", hqkVar2);
                    jun junVar = jun.this;
                    junVar.b.b.g();
                    if (hqkVar2 == hqk.ERROR) {
                        juo juoVar2 = junVar.b;
                        juoVar2.l.e(new jsi(3));
                    } else {
                        juo juoVar3 = junVar.b;
                        ((lnz) ((lnz) jto.a.f()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onRecognitionFinished", 284, "RecognitionClient.java")).s("#onRecognitionFinished");
                        jtn jtnVar = (jtn) juoVar3.l;
                        if (!jtnVar.c.get()) {
                            ((lnz) ((lnz) jto.a.h()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onRecognitionFinished", 286, "RecognitionClient.java")).s("#onRecognitionFinished no speech - erroring");
                            jtnVar.e(new jsg());
                        } else if (!jtnVar.a.compareAndSet(false, true)) {
                            ((lnz) ((lnz) jto.a.h()).j("com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener", "onRecognitionFinished", 292, "RecognitionClient.java")).s("#onRecognitionFinished already finished - ignoring");
                        } else {
                            jtnVar.f.f.d();
                            if (jtnVar.f.c()) {
                                icq icqVar = jtnVar.f.h;
                                if (((AtomicBoolean) icqVar.b).compareAndSet(false, true)) {
                                    ((jsb) icqVar.a).a(R.raw.success);
                                }
                            }
                            jto jtoVar = jtnVar.f;
                            ((lnz) ((lnz) jvm.a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2", "onRecognitionFinished", 382, "RecognitionServiceImpl.java")).s("RecognitionService#onEndRecognitionSession");
                            jvl jvlVar = (jvl) jtoVar.e;
                            if (jvlVar.b.i) {
                                kbj kbjVar = jvlVar.d;
                                if (jtd.c((Intent) kbjVar.c) == null) {
                                    kbj.c(new jvt((RecognitionService.Callback) kbjVar.a, 1));
                                } else {
                                    int i = us.a;
                                    Object obj = kbjVar.a;
                                    Objects.requireNonNull(obj);
                                    kbj.c(new jvt((RecognitionService.Callback) obj, 0));
                                }
                                Object obj2 = kbjVar.b;
                                ((jvv) obj2).b.remove(kbjVar.a);
                            }
                            jvm jvmVar = jvlVar.c;
                            jvmVar.d.remove(jvlVar.d);
                            jvm jvmVar2 = jvlVar.c;
                            jvmVar2.f.ifPresent(new jvi(jvlVar.a, 1));
                        }
                    }
                    kzi kziVar = junVar.b.f;
                    if (kziVar.e()) {
                        ((jsl) kziVar.b()).b();
                    }
                    kzi kziVar2 = junVar.a;
                    if (kziVar2.e()) {
                        ((jtx) kziVar2.b()).d(hqkVar2);
                    }
                    if (junVar.b.w != null) {
                        ((lnz) ((lnz) juo.a.f()).j("com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl", "handleStop", 884, "SodaSpeechRecognizer.java")).s("#handleStop: scheduleSodaTimeout");
                        juo juoVar4 = junVar.b;
                        mnj mnjVar = juoVar4.g;
                        if (mnjVar.b == -1) {
                            hqd hqdVar = juoVar4.w;
                            mnj mnjVar2 = mra.a;
                            mra.c(mnjVar2);
                            hqdVar.e(mnjVar2);
                            return null;
                        }
                        juoVar4.w.e(mnjVar);
                        return null;
                    }
                    return null;
                }
            }, juoVar.d), "Failed call #handleStop", new Object[0]);
            p.close();
        } catch (Throwable th) {
            try {
                p.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
