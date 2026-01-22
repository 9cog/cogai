package defpackage;

import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nqm  reason: default package */
/* loaded from: classes.dex */
final class nqm implements Runnable {
    public final njg a;
    final /* synthetic */ nqp b;

    public nqm(nqp nqpVar, njg njgVar) {
        this.b = nqpVar;
        a.x(njgVar, "savedListener");
        this.a = njgVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(1:3)|4|(5:5|6|(1:8)(2:418|(2:421|422)(1:420))|(1:10)(1:417)|11)|(3:13|(1:15)|16)(15:48|49|50|51|52|(2:55|53)|56|57|58|59|(1:61)(8:104|(7:357|(3:(1:360)|361|(1:365))(2:366|(1:368)(3:369|(5:372|373|(1:384)(4:375|(1:383)(1:379)|380|381)|382|370)|385))|(2:351|352)|108|(10:110|111|112|(4:115|(3:145|146|147)(8:117|118|119|120|122|123|124|(2:126|127)(3:129|130|131))|128|113)|148|149|(9:152|153|154|(2:157|155)|158|159|(4:305|(3:307|(1:314)(1:310)|311)|315|(2:326|(1:328)(3:329|330|331))(4:319|(3:322|(3:324|326|(0)(0))|320)|325|313))(4:163|(3:166|(7:168|305|(0)|315|(1:317)|326|(0)(0))|164)|169|170)|(2:173|174)(1:172)|150)|336|(1:176)(1:304)|(3:178|(1:180)(16:183|184|185|(7:274|275|(1:277)|278|(1:282)|283|(1:285)(14:286|(3:289|(1:291)(3:292|293|294)|287)|295|296|(1:273)(5:191|(3:194|(1:196)(5:197|198|(1:200)(1:269)|201|(1:203))|192)|270|271|272)|(1:205)(2:265|(1:267)(1:268))|206|(11:212|(1:214)(1:263)|215|(1:217)(1:262)|218|219|220|(1:222)(1:261)|223|(1:225)(4:227|(4:230|(2:235|236)(4:238|239|(4:242|(4:244|(1:246)(1:250)|247|248)(2:251|(2:253|254)(2:255|256))|249|240)|257)|237|228)|259|260)|226)|264|220|(0)(0)|223|(0)(0)|226))|187|(1:189)|273|(0)(0)|206|(12:209|212|(0)(0)|215|(0)(0)|218|219|220|(0)(0)|223|(0)(0)|226)|264|220|(0)(0)|223|(0)(0)|226)|181))(1:350)|303|181)|106|(0)|108|(0)(0)|303|181)|62|63|65|(9:83|84|85|86|87|(1:89)|90|26|27)(7:67|68|69|(1:71)|72|(1:74)|75))|17|18|19|20|21|(1:29)|25|26|27|(3:(0)|(1:410)|(1:395))) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(3:13|(1:15)|16)(15:48|49|50|51|52|(2:55|53)|56|57|58|59|(1:61)(8:104|(7:357|(3:(1:360)|361|(1:365))(2:366|(1:368)(3:369|(5:372|373|(1:384)(4:375|(1:383)(1:379)|380|381)|382|370)|385))|(2:351|352)|108|(10:110|111|112|(4:115|(3:145|146|147)(8:117|118|119|120|122|123|124|(2:126|127)(3:129|130|131))|128|113)|148|149|(9:152|153|154|(2:157|155)|158|159|(4:305|(3:307|(1:314)(1:310)|311)|315|(2:326|(1:328)(3:329|330|331))(4:319|(3:322|(3:324|326|(0)(0))|320)|325|313))(4:163|(3:166|(7:168|305|(0)|315|(1:317)|326|(0)(0))|164)|169|170)|(2:173|174)(1:172)|150)|336|(1:176)(1:304)|(3:178|(1:180)(16:183|184|185|(7:274|275|(1:277)|278|(1:282)|283|(1:285)(14:286|(3:289|(1:291)(3:292|293|294)|287)|295|296|(1:273)(5:191|(3:194|(1:196)(5:197|198|(1:200)(1:269)|201|(1:203))|192)|270|271|272)|(1:205)(2:265|(1:267)(1:268))|206|(11:212|(1:214)(1:263)|215|(1:217)(1:262)|218|219|220|(1:222)(1:261)|223|(1:225)(4:227|(4:230|(2:235|236)(4:238|239|(4:242|(4:244|(1:246)(1:250)|247|248)(2:251|(2:253|254)(2:255|256))|249|240)|257)|237|228)|259|260)|226)|264|220|(0)(0)|223|(0)(0)|226))|187|(1:189)|273|(0)(0)|206|(12:209|212|(0)(0)|215|(0)(0)|218|219|220|(0)(0)|223|(0)(0)|226)|264|220|(0)(0)|223|(0)(0)|226)|181))(1:350)|303|181)|106|(0)|108|(0)(0)|303|181)|62|63|65|(9:83|84|85|86|87|(1:89)|90|26|27)(7:67|68|69|(1:71)|72|(1:74)|75))|20|21|(1:29)|25|26|27) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0275, code lost:
        if (r10.nextInt(100) >= r13) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0630, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0632, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0633, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0636, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0637, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0638, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012f, code lost:
        if (r11 != false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025f A[Catch: RuntimeException -> 0x02ba, IOException -> 0x02d8, all -> 0x02dc, TryCatch #18 {IOException -> 0x02d8, blocks: (B:108:0x01f9, B:109:0x01fe, B:111:0x0204, B:112:0x020a, B:113:0x0212, B:117:0x022e, B:128:0x0257, B:130:0x025f, B:135:0x026c, B:138:0x0279, B:140:0x0281, B:142:0x0287, B:143:0x028b, B:145:0x0291, B:147:0x029d, B:153:0x02aa, B:154:0x02b9, B:157:0x02bc, B:172:0x02f9, B:177:0x030a, B:179:0x0317, B:180:0x031e, B:182:0x0324, B:184:0x032c, B:185:0x033d, B:188:0x0344, B:189:0x034d, B:191:0x0353, B:193:0x035f, B:194:0x0380, B:195:0x03a6, B:196:0x03a7, B:201:0x03b3, B:203:0x03b9, B:204:0x03c4, B:206:0x03ca, B:208:0x03db, B:209:0x03df, B:211:0x03e5, B:213:0x03fe, B:215:0x0408, B:232:0x045c, B:235:0x0465, B:239:0x0481, B:243:0x048d, B:252:0x04bb, B:225:0x0446, B:216:0x0415, B:218:0x0429, B:160:0x02d2), top: B:402:0x01f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0442 A[Catch: RuntimeException -> 0x0564, IOException -> 0x058f, all -> 0x05b8, TRY_ENTER, TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x0564, blocks: (B:175:0x0306, B:228:0x0451, B:232:0x045c, B:235:0x0465, B:239:0x0481, B:243:0x048d, B:246:0x049c, B:250:0x04b3, B:252:0x04bb, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:225:0x0446, B:227:0x044d, B:218:0x0429), top: B:400:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04ab A[Catch: RuntimeException -> 0x0564, IOException -> 0x058f, all -> 0x05b8, TryCatch #8 {RuntimeException -> 0x0564, blocks: (B:175:0x0306, B:228:0x0451, B:232:0x045c, B:235:0x0465, B:239:0x0481, B:243:0x048d, B:246:0x049c, B:250:0x04b3, B:252:0x04bb, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:225:0x0446, B:227:0x044d, B:218:0x0429), top: B:400:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04bb A[Catch: IOException -> 0x02d8, all -> 0x02dc, RuntimeException -> 0x0564, TRY_ENTER, TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x0564, blocks: (B:175:0x0306, B:228:0x0451, B:232:0x045c, B:235:0x0465, B:239:0x0481, B:243:0x048d, B:246:0x049c, B:250:0x04b3, B:252:0x04bb, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:225:0x0446, B:227:0x044d, B:218:0x0429), top: B:400:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04ca A[Catch: RuntimeException -> 0x0564, IOException -> 0x058f, all -> 0x05b8, TRY_ENTER, TryCatch #8 {RuntimeException -> 0x0564, blocks: (B:175:0x0306, B:228:0x0451, B:232:0x045c, B:235:0x0465, B:239:0x0481, B:243:0x048d, B:246:0x049c, B:250:0x04b3, B:252:0x04bb, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:225:0x0446, B:227:0x044d, B:218:0x0429), top: B:400:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0578 A[Catch: IOException -> 0x058f, all -> 0x05b8, TryCatch #12 {all -> 0x05b8, blocks: (B:33:0x00b9, B:34:0x00c6, B:38:0x00e2, B:39:0x00e8, B:42:0x00ee, B:79:0x015a, B:81:0x0160, B:170:0x02f5, B:285:0x058c, B:174:0x0300, B:175:0x0306, B:228:0x0451, B:246:0x049c, B:250:0x04b3, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:227:0x044d, B:282:0x0566, B:168:0x02e2, B:283:0x0578, B:45:0x00fc, B:68:0x0132, B:49:0x0107, B:53:0x0112, B:299:0x05aa, B:300:0x05b7), top: B:401:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05aa A[Catch: all -> 0x05b8, Exception -> 0x05be, TRY_ENTER, TryCatch #12 {all -> 0x05b8, blocks: (B:33:0x00b9, B:34:0x00c6, B:38:0x00e2, B:39:0x00e8, B:42:0x00ee, B:79:0x015a, B:81:0x0160, B:170:0x02f5, B:285:0x058c, B:174:0x0300, B:175:0x0306, B:228:0x0451, B:246:0x049c, B:250:0x04b3, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:227:0x044d, B:282:0x0566, B:168:0x02e2, B:283:0x0578, B:45:0x00fc, B:68:0x0132, B:49:0x0107, B:53:0x0112, B:299:0x05aa, B:300:0x05b7), top: B:401:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0160 A[Catch: IOException -> 0x058f, all -> 0x05b8, TRY_LEAVE, TryCatch #12 {all -> 0x05b8, blocks: (B:33:0x00b9, B:34:0x00c6, B:38:0x00e2, B:39:0x00e8, B:42:0x00ee, B:79:0x015a, B:81:0x0160, B:170:0x02f5, B:285:0x058c, B:174:0x0300, B:175:0x0306, B:228:0x0451, B:246:0x049c, B:250:0x04b3, B:278:0x055e, B:254:0x04ca, B:255:0x04d0, B:257:0x04d6, B:259:0x04e9, B:261:0x04ef, B:262:0x04f3, B:264:0x04f9, B:266:0x0511, B:270:0x051f, B:271:0x0527, B:273:0x052d, B:274:0x053c, B:277:0x0553, B:249:0x04ab, B:223:0x0442, B:227:0x044d, B:282:0x0566, B:168:0x02e2, B:283:0x0578, B:45:0x00fc, B:68:0x0132, B:49:0x0107, B:53:0x0112, B:299:0x05aa, B:300:0x05b7), top: B:401:0x00a2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        nqj nqjVar;
        nqj nqjVar2;
        boolean z;
        Throwable th;
        IOException iOException;
        boolean z2;
        nql nqlVar;
        nkl nklVar;
        SocketAddress c;
        ngy ngyVar;
        nqj nqjVar3;
        nqj nqjVar4;
        boolean z3;
        boolean z4;
        boolean z5;
        nqp nqpVar;
        nqj nqjVar5;
        Throwable th2;
        Exception exc;
        boolean z6;
        nqn nqnVar;
        nqo nqoVar;
        nje njeVar;
        nje njeVar2;
        nje njeVar3;
        List<Map> unmodifiableList;
        List<nxj> unmodifiableList2;
        String e;
        nje njeVar4;
        Object obj;
        boolean z7;
        nvx nvxVar;
        Map i;
        List<Map> g;
        ntr ntrVar;
        boolean z8;
        Map i2;
        float floatValue;
        float floatValue2;
        boolean z9;
        boolean z10;
        nij nijVar;
        ArrayList<Map> arrayList;
        Double b;
        List<String> h;
        Map i3;
        boolean z11;
        String str = "run";
        if (nqp.a.isLoggable(Level.FINER)) {
            nqp.a.logp(Level.FINER, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Attempting DNS resolution of ".concat(String.valueOf(this.b.j)));
        }
        boolean z12 = true;
        r4 = true;
        boolean z13 = true;
        r4 = true;
        r4 = true;
        boolean z14 = true;
        boolean z15 = true;
        r4 = true;
        z12 = true;
        boolean z16 = true;
        r4 = true;
        z12 = true;
        boolean z17 = true;
        nqj nqjVar6 = null;
        try {
            nqp nqpVar2 = this.b;
            InetSocketAddress createUnresolved = InetSocketAddress.createUnresolved(nqpVar2.j, nqpVar2.k);
            njs njsVar = nqpVar2.g;
            if (!(createUnresolved instanceof InetSocketAddress)) {
                c = null;
            } else {
                InetSocketAddress inetSocketAddress = ((nuw) njsVar).b;
                if (inetSocketAddress != null) {
                    try {
                        try {
                            nhh nhhVar = new nhh();
                            nhhVar.d(inetSocketAddress);
                            nhhVar.e(createUnresolved);
                            c = nhhVar.c();
                        } catch (IOException e2) {
                            iOException = e2;
                            nqjVar2 = null;
                            z = false;
                            nqjVar6 = nqjVar2;
                            this.b.m.execute(new nqk(this, iOException, 2));
                            if (nqjVar6 != null) {
                            }
                            z17 = z;
                            nqp nqpVar3 = this.b;
                            nqlVar = new nql(this, z17);
                            nklVar = nqpVar3.m;
                            nklVar.execute(nqlVar);
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        nqjVar = null;
                        z = false;
                        nqjVar6 = nqjVar;
                        z2 = z12;
                        if (nqjVar6 != null) {
                        }
                        z2 = z;
                        this.b.m.execute(new nql(this, z2));
                        throw th;
                    }
                } else {
                    c = nuw.a(createUnresolved);
                }
            }
            if (c != null) {
                ngyVar = new ngy(c);
            } else {
                ngyVar = null;
            }
            nqjVar3 = new nqj((byte[]) null);
        } catch (IOException e3) {
            e = e3;
            nqjVar2 = null;
        } catch (Throwable th4) {
            th = th4;
            nqjVar = null;
        }
        try {
            if (ngyVar != null) {
                if (nqp.a.isLoggable(Level.FINER)) {
                    nqp.a.logp(Level.FINER, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Using proxy address " + ngyVar.toString());
                }
                nqjVar3.b(new nkh(null, Collections.singletonList(ngyVar)));
            } else {
                try {
                    try {
                        nqpVar = this.b;
                        nqjVar5 = new nqj();
                    } catch (Throwable th5) {
                        th = th5;
                        z12 = true;
                    }
                } catch (Exception e4) {
                    try {
                        nkf nkfVar = nkf.k;
                        "run".a = nkfVar.f("Unable to resolve host ".concat(String.valueOf("Using proxy address ".j))).e(e4);
                        z13 = nkfVar;
                        nqjVar4 = str;
                    } catch (IOException e5) {
                        e = e5;
                        z17 = true;
                        nqjVar2 = null;
                        z = false;
                        iOException = e;
                        nqjVar6 = nqjVar2;
                        this.b.m.execute(new nqk(this, iOException, 2));
                        if (nqjVar6 != null) {
                        }
                        z17 = z;
                        nqp nqpVar32 = this.b;
                        nqlVar = new nql(this, z17);
                        nklVar = nqpVar32.m;
                        nklVar.execute(nqlVar);
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        z12 = true;
                        nqjVar = null;
                        z = false;
                        th = th;
                        nqjVar6 = nqjVar;
                        z2 = z12;
                        if (nqjVar6 != null) {
                        }
                        z2 = z;
                        this.b.m.execute(new nql(this, z2));
                        throw th;
                    }
                }
                try {
                    int i4 = nqpVar.r;
                    List<InetAddress> unmodifiableList3 = DesugarCollections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(nqpVar.j)));
                    ArrayList arrayList2 = new ArrayList(unmodifiableList3.size());
                    for (InetAddress inetAddress : unmodifiableList3) {
                        arrayList2.add(new ngy(new InetSocketAddress(inetAddress, nqpVar.k)));
                    }
                    nqjVar5.b = DesugarCollections.unmodifiableList(arrayList2);
                    try {
                        if (nqp.e) {
                            List<String> emptyList = Collections.emptyList();
                            boolean z18 = nqp.c;
                            boolean z19 = nqp.d;
                            String str2 = nqpVar.j;
                            if (z18) {
                                if ("localhost".equalsIgnoreCase(str2)) {
                                    if (!z19) {
                                    }
                                    nqnVar = (nqn) nqpVar.i.get();
                                    if (nqnVar == null && (nqoVar = nqp.f) != null) {
                                        nqnVar = nqoVar.a();
                                    }
                                } else if (!str2.contains(":")) {
                                    boolean z20 = true;
                                    for (int i5 = 0; i5 < str2.length(); i5++) {
                                        char charAt = str2.charAt(i5);
                                        if (charAt != '.') {
                                            if (charAt >= '0' && charAt <= '9') {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            z20 &= z6;
                                        }
                                    }
                                }
                                if (nqnVar != null) {
                                    try {
                                        emptyList = nqnVar.a();
                                    } catch (Exception e6) {
                                        nqp.a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "ServiceConfig resolution failure", (Throwable) e6);
                                    }
                                }
                                if (emptyList.isEmpty()) {
                                    Random random = nqpVar.h;
                                    String e7 = nqp.e();
                                    try {
                                        try {
                                            arrayList = new ArrayList();
                                            for (String str3 : emptyList) {
                                                if (!str3.startsWith("grpc_config=")) {
                                                    nqp.a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "parseTxtResults", "Ignoring non service config {0}", new Object[]{str3});
                                                } else {
                                                    String substring = str3.substring(12);
                                                    Logger logger = nsf.a;
                                                    mcx mcxVar = new mcx(new StringReader(substring));
                                                    try {
                                                        Object a = nsf.a(mcxVar);
                                                        try {
                                                            mcxVar.close();
                                                        } catch (IOException e8) {
                                                            nsf.a.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e8);
                                                        }
                                                        if (a instanceof List) {
                                                            List list = (List) a;
                                                            nsg.j(list);
                                                            arrayList.addAll(list);
                                                        } else {
                                                            throw new ClassCastException("wrong type ".concat(String.valueOf(String.valueOf(a))));
                                                        }
                                                    } catch (Throwable th7) {
                                                        try {
                                                            mcxVar.close();
                                                        } catch (IOException e9) {
                                                            nsf.a.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e9);
                                                        }
                                                        throw th7;
                                                    }
                                                }
                                            }
                                        } catch (IOException | RuntimeException e10) {
                                            njeVar2 = new nje(nkf.d.f("failed to parse TXT records").e(e10));
                                        }
                                        try {
                                            Object obj2 = null;
                                            for (Map map : arrayList) {
                                                try {
                                                    for (Map.Entry entry : map.entrySet()) {
                                                        hgz.U(nqp.b.contains(entry.getKey()), "Bad key: %s", entry);
                                                    }
                                                    List<String> h2 = nsg.h(map, "clientLanguage");
                                                    if (h2 != null && !h2.isEmpty()) {
                                                        for (String str4 : h2) {
                                                            if ("java".equalsIgnoreCase(str4)) {
                                                                b = nsg.b(map, "percentage");
                                                                if (b != null) {
                                                                }
                                                                h = nsg.h(map, "clientHostname");
                                                                if (h == null) {
                                                                }
                                                                i3 = nsg.i(map, "serviceConfig");
                                                                if (i3 != null) {
                                                                }
                                                            }
                                                        }
                                                        obj2 = nqjVar6;
                                                    } else {
                                                        b = nsg.b(map, "percentage");
                                                        if (b != null) {
                                                            int intValue = b.intValue();
                                                            if (intValue >= 0 && intValue <= 100) {
                                                                z11 = true;
                                                            } else {
                                                                z11 = false;
                                                            }
                                                            hgz.U(z11, "Bad percentage: %s", b);
                                                        }
                                                        h = nsg.h(map, "clientHostname");
                                                        if (h == null && !h.isEmpty()) {
                                                            for (String str5 : h) {
                                                                if (str5.equals(e7)) {
                                                                    i3 = nsg.i(map, "serviceConfig");
                                                                    if (i3 != null) {
                                                                    }
                                                                }
                                                            }
                                                            obj2 = null;
                                                        } else {
                                                            i3 = nsg.i(map, "serviceConfig");
                                                            if (i3 != null) {
                                                                obj2 = i3;
                                                            } else {
                                                                throw new laj(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
                                                            }
                                                        }
                                                    }
                                                    if (obj2 != null) {
                                                        break;
                                                    }
                                                    nqjVar6 = null;
                                                } catch (RuntimeException e11) {
                                                    njeVar2 = new nje(nkf.d.f("failed to pick service config choice").e(e11));
                                                }
                                            }
                                            if (obj2 == null) {
                                                njeVar2 = null;
                                            } else {
                                                njeVar2 = new nje(obj2);
                                            }
                                            if (njeVar2 != null) {
                                                nkf nkfVar2 = njeVar2.a;
                                                if (nkfVar2 != null) {
                                                    njeVar = new nje(nkfVar2);
                                                } else {
                                                    Map map2 = (Map) njeVar2.b;
                                                    nji njiVar = nqpVar.p;
                                                    try {
                                                        par parVar = njiVar.d;
                                                        if (map2 != null) {
                                                            try {
                                                                ArrayList arrayList3 = new ArrayList();
                                                                if (map2.containsKey("loadBalancingConfig")) {
                                                                    arrayList3.addAll(nsg.g(map2, "loadBalancingConfig"));
                                                                }
                                                                if (arrayList3.isEmpty() && (e = nsg.e(map2, "loadBalancingPolicy")) != null) {
                                                                    arrayList3.add(Collections.singletonMap(e.toLowerCase(Locale.ROOT), Collections.emptyMap()));
                                                                }
                                                                unmodifiableList = DesugarCollections.unmodifiableList(arrayList3);
                                                            } catch (RuntimeException e12) {
                                                                njeVar3 = new nje(nkf.d.f("can't parse load balancer configuration").e(e12));
                                                            }
                                                            if (unmodifiableList != null) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                for (Map map3 : unmodifiableList) {
                                                                    if (map3.size() == 1) {
                                                                        String str6 = (String) ((Map.Entry) map3.entrySet().iterator().next()).getKey();
                                                                        arrayList4.add(new nxj(str6, nsg.i(map3, str6)));
                                                                    } else {
                                                                        throw new RuntimeException("There are " + map3.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + String.valueOf(map3));
                                                                    }
                                                                }
                                                                unmodifiableList2 = DesugarCollections.unmodifiableList(arrayList4);
                                                                if (unmodifiableList2 == null && !unmodifiableList2.isEmpty()) {
                                                                    Object obj3 = parVar.a;
                                                                    ArrayList arrayList5 = new ArrayList();
                                                                    for (nxj nxjVar : unmodifiableList2) {
                                                                        String str7 = nxjVar.a;
                                                                        nij a2 = ((nil) obj3).a(str7);
                                                                        if (a2 == null) {
                                                                            arrayList5.add(str7);
                                                                        } else {
                                                                            if (!arrayList5.isEmpty()) {
                                                                                nijVar = a2;
                                                                                Logger.getLogger(nxl.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList5);
                                                                            } else {
                                                                                nijVar = a2;
                                                                            }
                                                                            njeVar4 = nijVar.b(nxjVar.b);
                                                                            if (njeVar4.a == null) {
                                                                                njeVar4 = new nje(new nxk(nijVar, njeVar4.b));
                                                                            }
                                                                        }
                                                                    }
                                                                    njeVar3 = new nje(nkf.d.f(bfn.c(arrayList5, "None of ", " specified by Service Config are available.")));
                                                                    njeVar4 = njeVar3;
                                                                } else {
                                                                    njeVar4 = null;
                                                                }
                                                                if (njeVar4 != null) {
                                                                    obj = null;
                                                                } else {
                                                                    nkf nkfVar3 = njeVar4.a;
                                                                    if (nkfVar3 != null) {
                                                                        njeVar = new nje(nkfVar3);
                                                                    } else {
                                                                        obj = njeVar4.b;
                                                                    }
                                                                }
                                                                z7 = njiVar.a;
                                                                int i6 = njiVar.b;
                                                                int i7 = njiVar.c;
                                                                if (z7 && map2 != null && (i2 = nsg.i(map2, "retryThrottling")) != null) {
                                                                    floatValue = nsg.b(i2, "maxTokens").floatValue();
                                                                    floatValue2 = nsg.b(i2, "tokenRatio").floatValue();
                                                                    if (floatValue <= 0.0f) {
                                                                        z9 = true;
                                                                    } else {
                                                                        z9 = false;
                                                                    }
                                                                    hgz.an(z9, "maxToken should be greater than zero");
                                                                    if (floatValue2 <= 0.0f) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    hgz.an(z10, "tokenRatio should be greater than zero");
                                                                    nvxVar = new nvx(floatValue, floatValue2);
                                                                    HashMap hashMap = new HashMap();
                                                                    HashMap hashMap2 = new HashMap();
                                                                    if (map2 != null) {
                                                                        i = null;
                                                                    } else {
                                                                        i = nsg.i(map2, "healthCheckConfig");
                                                                    }
                                                                    g = nsg.g(map2, "methodConfig");
                                                                    if (g != null) {
                                                                        ntrVar = new ntr(null, hashMap, hashMap2, nvxVar, obj, i);
                                                                    } else {
                                                                        ntp ntpVar = null;
                                                                        for (Map map4 : g) {
                                                                            ntp ntpVar2 = new ntp(map4, z7, i6, i7);
                                                                            List<Map> g2 = nsg.g(map4, "name");
                                                                            if (g2 != null && !g2.isEmpty()) {
                                                                                z15 = z15;
                                                                                for (Map map5 : g2) {
                                                                                    String e13 = nsg.e(map5, "service");
                                                                                    String e14 = nsg.e(map5, "method");
                                                                                    if (hgz.ay(e13)) {
                                                                                        hgz.af(hgz.ay(e14), "missing service name for method %s", e14);
                                                                                        if (ntpVar == null) {
                                                                                            z8 = true;
                                                                                        } else {
                                                                                            z8 = false;
                                                                                        }
                                                                                        hgz.af(z8, "Duplicate default method config in service config %s", map2);
                                                                                        ntpVar = ntpVar2;
                                                                                    } else if (hgz.ay(e14)) {
                                                                                        hgz.af(!hashMap2.containsKey(e13), "Duplicate service %s", e13);
                                                                                        hashMap2.put(e13, ntpVar2);
                                                                                    } else {
                                                                                        String c2 = njc.c(e13, e14);
                                                                                        hgz.af(!hashMap.containsKey(c2), "Duplicate method name %s", c2);
                                                                                        hashMap.put(c2, ntpVar2);
                                                                                    }
                                                                                    z15 = true;
                                                                                }
                                                                            } else {
                                                                                z15 = true;
                                                                            }
                                                                        }
                                                                        ntrVar = new ntr(ntpVar, hashMap, hashMap2, nvxVar, obj, i);
                                                                        z14 = z15;
                                                                    }
                                                                    njeVar = new nje(ntrVar);
                                                                    z16 = z14;
                                                                }
                                                                nvxVar = null;
                                                                HashMap hashMap3 = new HashMap();
                                                                HashMap hashMap22 = new HashMap();
                                                                if (map2 != null) {
                                                                }
                                                                g = nsg.g(map2, "methodConfig");
                                                                if (g != null) {
                                                                }
                                                                njeVar = new nje(ntrVar);
                                                                z16 = z14;
                                                            }
                                                        }
                                                        unmodifiableList2 = null;
                                                        if (unmodifiableList2 == null) {
                                                        }
                                                        njeVar4 = null;
                                                        if (njeVar4 != null) {
                                                        }
                                                        z7 = njiVar.a;
                                                        int i62 = njiVar.b;
                                                        int i72 = njiVar.c;
                                                        if (z7) {
                                                            floatValue = nsg.b(i2, "maxTokens").floatValue();
                                                            floatValue2 = nsg.b(i2, "tokenRatio").floatValue();
                                                            if (floatValue <= 0.0f) {
                                                            }
                                                            hgz.an(z9, "maxToken should be greater than zero");
                                                            if (floatValue2 <= 0.0f) {
                                                            }
                                                            hgz.an(z10, "tokenRatio should be greater than zero");
                                                            nvxVar = new nvx(floatValue, floatValue2);
                                                            HashMap hashMap32 = new HashMap();
                                                            HashMap hashMap222 = new HashMap();
                                                            if (map2 != null) {
                                                            }
                                                            g = nsg.g(map2, "methodConfig");
                                                            if (g != null) {
                                                            }
                                                            njeVar = new nje(ntrVar);
                                                            z16 = z14;
                                                        }
                                                        nvxVar = null;
                                                        HashMap hashMap322 = new HashMap();
                                                        HashMap hashMap2222 = new HashMap();
                                                        if (map2 != null) {
                                                        }
                                                        g = nsg.g(map2, "methodConfig");
                                                        if (g != null) {
                                                        }
                                                        njeVar = new nje(ntrVar);
                                                        z16 = z14;
                                                    } catch (RuntimeException e15) {
                                                        nkf nkfVar4 = nkf.d;
                                                        njeVar = new nje(nkfVar4.f("failed to parse service config").e(e15));
                                                        z16 = nkfVar4;
                                                    }
                                                }
                                                nqjVar5.c = njeVar;
                                                z13 = z16;
                                                nqjVar4 = nqjVar5;
                                            }
                                        } catch (IOException e16) {
                                            iOException = e16;
                                            nqjVar2 = null;
                                            z = false;
                                            nqjVar6 = nqjVar2;
                                            this.b.m.execute(new nqk(this, iOException, 2));
                                            if (nqjVar6 != null) {
                                            }
                                            z17 = z;
                                            nqp nqpVar322 = this.b;
                                            nqlVar = new nql(this, z17);
                                            nklVar = nqpVar322.m;
                                            nklVar.execute(nqlVar);
                                            return;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        nqjVar = null;
                                        z = false;
                                        nqjVar6 = nqjVar;
                                        z2 = z12;
                                        if (nqjVar6 != null) {
                                        }
                                        z2 = z;
                                        this.b.m.execute(new nql(this, z2));
                                        throw th;
                                    }
                                } else {
                                    nqp.a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "No TXT records found for {0}", new Object[]{nqpVar.j});
                                }
                                njeVar = null;
                                nqjVar5.c = njeVar;
                                z13 = z16;
                                nqjVar4 = nqjVar5;
                            }
                            nqnVar = null;
                            if (nqnVar != null) {
                            }
                            if (emptyList.isEmpty()) {
                            }
                            njeVar = null;
                            nqjVar5.c = njeVar;
                            z13 = z16;
                            nqjVar4 = nqjVar5;
                        } else {
                            nqjVar4 = nqjVar5;
                        }
                        try {
                            try {
                            } catch (IOException e17) {
                                e = e17;
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (IOException e18) {
                            e = e18;
                            z4 = true;
                        } catch (Throwable th10) {
                            th = th10;
                            z3 = true;
                        }
                    } catch (IOException e19) {
                        iOException = e19;
                        z17 = true;
                    }
                    if (nqjVar4.a != null) {
                        try {
                            boolean z21 = true;
                            this.b.m.execute(new nqk(this, nqjVar4, 1));
                            if (nqjVar4.a != null) {
                                z21 = false;
                            }
                            nqp nqpVar4 = this.b;
                            nqlVar = new nql(this, z21);
                            nklVar = nqpVar4.m;
                        } catch (IOException e20) {
                            e = e20;
                            z13 = true;
                            iOException = e;
                            z = false;
                            z17 = z13;
                            nqjVar6 = nqjVar4;
                            this.b.m.execute(new nqk(this, iOException, 2));
                            if (nqjVar6 != null) {
                            }
                            z17 = z;
                            nqp nqpVar3222 = this.b;
                            nqlVar = new nql(this, z17);
                            nklVar = nqpVar3222.m;
                            nklVar.execute(nqlVar);
                            return;
                        } catch (Throwable th11) {
                            th = th11;
                            z13 = true;
                            th = th;
                            z = false;
                            z5 = z13;
                            nqjVar6 = nqjVar4;
                            z2 = z5;
                            if (nqjVar6 != null) {
                            }
                            z2 = z;
                            this.b.m.execute(new nql(this, z2));
                            throw th;
                        }
                        nklVar.execute(nqlVar);
                        return;
                    }
                    z3 = true;
                    z17 = true;
                    z4 = true;
                    try {
                        Object obj4 = nqjVar4.b;
                        if (obj4 != null) {
                            nqjVar3.b(new nkh(null, obj4));
                        }
                        Object obj5 = nqjVar4.c;
                        if (obj5 != null) {
                            nqjVar3.a = obj5;
                        }
                        nqjVar6 = nqjVar4;
                    } catch (IOException e21) {
                        e = e21;
                        z = false;
                        iOException = e;
                        z17 = z4;
                        nqjVar6 = nqjVar4;
                        this.b.m.execute(new nqk(this, iOException, 2));
                        if (nqjVar6 != null) {
                        }
                        z17 = z;
                        nqp nqpVar32222 = this.b;
                        nqlVar = new nql(this, z17);
                        nklVar = nqpVar32222.m;
                        nklVar.execute(nqlVar);
                        return;
                    } catch (Throwable th12) {
                        th = th12;
                        z = false;
                        th = th;
                        z5 = z3;
                        nqjVar6 = nqjVar4;
                        z2 = z5;
                        if (nqjVar6 != null) {
                        }
                        z2 = z;
                        this.b.m.execute(new nql(this, z2));
                        throw th;
                    }
                } catch (Exception e22) {
                    try {
                        lag.b(e22);
                        throw new RuntimeException(e22);
                    } catch (Throwable th13) {
                        exc = e22;
                        th2 = th13;
                        if (exc != null) {
                            nqp.a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveAddresses", "Address resolution failure", (Throwable) exc);
                        }
                        throw th2;
                    }
                } catch (Throwable th14) {
                    th2 = th14;
                    exc = null;
                    if (exc != null) {
                    }
                    throw th2;
                }
            }
            this.b.m.execute(new nqk(this, nqjVar3, 0));
            if (nqjVar6 != null || nqjVar6.a != null) {
                z17 = z;
            }
            nqp nqpVar322222 = this.b;
            nqlVar = new nql(this, z17);
            nklVar = nqpVar322222.m;
            nklVar.execute(nqlVar);
            return;
        } catch (Throwable th15) {
            Throwable th16 = th15;
            th = th16;
            z2 = z17;
            if (nqjVar6 != null || nqjVar6.a != null) {
                z2 = z;
            }
            this.b.m.execute(new nql(this, z2));
            throw th;
        }
        z = false;
    }
}
