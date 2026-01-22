package defpackage;

import android.app.usage.UsageStatsManager;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Trace;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.contentcapture.DataRemovalRequest;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fwi  reason: default package */
/* loaded from: classes.dex */
public final class fwi implements gvv, gvu, iza, jad {
    public static final String a;
    private static final lph d;
    public boolean b;
    public long c;
    private final fwr e;
    private final fwp f;
    private final fwq g;
    private final okh h;
    private final dqg i;
    private final LruCache j;
    private final Map k;
    private final Set l;
    private final dpu m;
    private final nzn n;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        d = lphVar;
        a = "fwi";
    }

    public fwi(iys iysVar, fwr fwrVar, fwp fwpVar, fwq fwqVar, PackageManager packageManager, UsageStatsManager usageStatsManager, fvz fvzVar, okh okhVar, nzn nznVar, lxu lxuVar, jay jayVar, dqg dqgVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(fwrVar, "signatureCalculator");
        ogo.e(fwpVar, "newMessageReviser");
        ogo.e(fwqVar, "senderReviser");
        ogo.e(packageManager, "packageManager");
        ogo.e(usageStatsManager, "usageStatsManager");
        ogo.e(fvzVar, "configReader");
        ogo.e(nznVar, "diagnosticsLogger");
        ogo.e(lxuVar, "timeSource");
        ogo.e(jayVar, "policy");
        ogo.e(dqgVar, "pecanDeletionTrigger");
        this.e = fwrVar;
        this.f = fwpVar;
        this.g = fwqVar;
        this.h = okhVar;
        this.n = nznVar;
        this.i = dqgVar;
        this.j = new LruCache(20);
        this.k = new LinkedHashMap();
        this.l = obr.y(dpu.class);
        this.b = ((fvw) fvzVar.f()).b;
        this.c = ((fvw) fvzVar.f()).c;
        fvzVar.g(new hel() { // from class: fwb
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                fvw fvwVar = (fvw) obj;
                fvw fvwVar2 = (fvw) obj2;
                boolean z = fvwVar.b;
                fwi fwiVar = fwi.this;
                fwiVar.b = z;
                fwiVar.c = fvwVar.c;
            }
        });
        this.m = (dpu) iysVar.b(new iyx(dpu.class, this, null), fye.c(d, "ConversationFragmentWriter"));
    }

    private final void h(fvg fvgVar, fvu fvuVar, fvl fvlVar, List list, fwd fwdVar, Instant instant) {
        fvv fvvVar;
        fwd fwdVar2;
        fvl fvlVar2;
        int ordinal = fwdVar.ordinal();
        if (ordinal != 1) {
            if (ordinal == 4) {
                Trace.endAsyncSection("pecan inConversation", fvgVar.hashCode());
            }
        } else {
            Trace.beginAsyncSection("pecan inConversation", fvgVar.hashCode());
        }
        fvc fvcVar = fvc.c;
        Set y = obr.y(fvgVar);
        int ordinal2 = fwdVar.ordinal();
        if (ordinal2 != 1) {
            if (ordinal2 != 2) {
                if (ordinal2 != 3) {
                    fvvVar = fvv.g;
                } else {
                    fvvVar = fvv.i;
                }
            } else {
                fvvVar = fvv.h;
            }
        } else {
            fvvVar = fvv.b;
        }
        fww fwwVar = new fww(fvuVar, list, false, fvlVar, fvcVar, y, fvvVar, instant, 1);
        lph lphVar = d;
        loq l = lphVar.l();
        String str = a;
        l.G("[%s][dispatchConversationActivityEvent] [%s]", str, fwwVar);
        dpu dpuVar = this.m;
        if (dpuVar != null) {
            dpuVar.a(fwwVar);
        }
        if (fwdVar == fwd.d) {
            fwdVar2 = fwd.b;
        } else {
            fwdVar2 = fwdVar;
        }
        fwc fwcVar = (fwc) this.j.get(fvgVar);
        if (fwdVar != fwd.b) {
            if (fwcVar != null) {
                fvlVar2 = fwcVar.b;
            } else {
                fvlVar2 = null;
            }
            if (!ogo.i(fvlVar, fvlVar2)) {
                ((lpe) lphVar.h()).v("[%s][dispatchConversationActivityEvent] inconsistent thread ids", str);
            }
        }
        fwc fwcVar2 = new fwc(fvgVar.a, fvlVar, fwdVar2, fwcVar.d, instant);
        this.j.put(fvgVar, fwcVar2);
        if (fwdVar == fwd.b && fwcVar != null && ogo.i(fvlVar, fwcVar.b)) {
            if (!fwcVar.f.isEmpty()) {
                lphVar.l().K("[%s][onConversationTurn] Post-exited buffered events detected, replaying buffered %s event for package %s.", str, Integer.valueOf(fwcVar.f.size()), fvuVar);
                for (fww fwwVar2 : fwcVar.f) {
                    String str2 = fvuVar.a;
                    Instant now = Instant.now();
                    ogo.d(now, "instant(...)");
                    i(str2, fww.b(fwwVar2, null, false, null, now, 255));
                }
            } else if (!fwcVar.d.c.isEmpty() && ogo.i(fwcVar.d.e, fvlVar)) {
                lphVar.l().v("[%s][onConversationTurn] Restore previous messages after re-entering", str);
                String str3 = fvuVar.a;
                fww fwwVar3 = fwcVar.d;
                Instant now2 = Instant.now();
                ogo.d(now2, "instant(...)");
                i(str3, fww.b(fwwVar3, null, false, null, now2, 255));
            }
        }
        d.l().G("[%s][dispatchConversationActivityEvent] current session state  [%s]", a, fwcVar2);
    }

    private final synchronized void i(String str, fww fwwVar) {
        fvg l = l(fwwVar);
        if (l == null) {
            return;
        }
        fwc fwcVar = (fwc) this.j.get(l);
        if (fwcVar != null && fwcVar.a()) {
            dpu dpuVar = this.m;
            if (dpuVar != null) {
                dpuVar.a(fwwVar);
            }
            lph lphVar = d;
            loq l2 = lphVar.l();
            LruCache lruCache = this.j;
            String str2 = a;
            l2.L("[%s][dispatchConversationFragmentOnActiveSessions] dispatched conversation event from [%s] to active session. \n Session State : [%s] \n ConversationFragment : [%s].", str2, str, lruCache.get(l), fwwVar);
            if (!ogo.i(fwwVar.e, fwcVar.b)) {
                ((lpe) lphVar.h()).v("[%s][dispatchConversationFragmentOnActiveSessions] inconsistent thread ids", str2);
            }
            List<fxj> list = fwwVar.c;
            ArrayList arrayList = new ArrayList(obr.aC(list));
            for (fxj fxjVar : list) {
                arrayList.add(fxj.c(fxjVar, null, 2015));
            }
            this.j.put(l, fwc.b(fwcVar, fww.b(fwwVar, arrayList, false, null, null, 507), null, 55));
            return;
        }
        this.n.F(fwf.a);
        d.l().L("[%s][dispatchConversationFragmentOnActiveSessions] illegal state detected, skip dispatching conversation fragment from [%s] to inactive session. \n Session State : [%s] \n ConversationFragment : [%s].", a, str, this.j.get(l), fwwVar);
    }

    private final void j(fvg fvgVar) {
        olm olmVar = (olm) this.k.remove(fvgVar);
        if (olmVar != null) {
            olmVar.s(null);
        }
    }

    private final void k(fvg fvgVar) {
        fvl fvlVar;
        fwc fwcVar = (fwc) this.j.get(fvgVar);
        if (fwcVar != null && fwcVar.a() && (fvlVar = fwcVar.b) != null) {
            fvu fvuVar = fwcVar.g;
            List m = m(fwcVar.d);
            fwd fwdVar = fwd.e;
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            h(fvgVar, fvuVar, fvlVar, m, fwdVar, now);
        }
        d.l().K("[%s] resetConversationSession for session [%s], last session state: \n | %s", a, fvgVar, fwcVar);
        this.j.remove(fvgVar);
    }

    private static final fvg l(fww fwwVar) {
        Set set = fwwVar.g;
        ogo.e(set, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (fvg.class.isInstance((fvj) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            fvj fvjVar = null;
            if (!it.hasNext()) {
                break;
            }
            fvj fvjVar2 = (fvj) it.next();
            if (true == (fvjVar2 instanceof fvj)) {
                fvjVar = fvjVar2;
            }
            if (fvjVar != null) {
                arrayList2.add(fvjVar);
            }
        }
        fvg fvgVar = (fvg) ((fvj) obr.ai(arrayList2));
        if (fvgVar == null) {
            ((lpe) d.h()).G("[%s] Null conversationSessionId for [%s]", a, fwwVar.a);
            return null;
        }
        return fvgVar;
    }

    private static final List m(fww fwwVar) {
        HashSet hashSet = new HashSet();
        ArrayList<fxj> arrayList = new ArrayList();
        for (Object obj : fwwVar.c) {
            if (hashSet.add(((fxj) obj).b)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (fxj fxjVar : arrayList) {
            arrayList2.add(fxj.c(fxjVar, "", 1239));
        }
        return arrayList2;
    }

    @Override // defpackage.iza
    public final void a(DataRemovalRequest dataRemovalRequest) {
        ogo.e(dataRemovalRequest, "request");
        String packageName = dataRemovalRequest.getPackageName();
        ogo.d(packageName, "getPackageName(...)");
        Set keySet = this.j.snapshot().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (ogo.i(((fvg) obj).b.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            ((lpe) d.f()).v("Did not reset the conversation session for %s", packageName);
        } else {
            for (Object obj2 : arrayList) {
                ogo.d(obj2, "next(...)");
                k((fvg) obj2);
            }
        }
        dqg dqgVar = this.i;
        String packageName2 = dataRemovalRequest.getPackageName();
        ogo.d(packageName2, "getPackageName(...)");
        dqgVar.b(packageName2, Instant.now());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fvg fvgVar, fww fwwVar, oei oeiVar) {
        fwe fweVar;
        int i;
        if (oeiVar instanceof fwe) {
            fweVar = (fwe) oeiVar;
            int i2 = fweVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fweVar.c = i2 - Integer.MIN_VALUE;
                Object obj = fweVar.a;
                oeq oeqVar = oeq.a;
                i = fweVar.c;
                if (i == 0) {
                    if (i == 1) {
                        fwwVar = fweVar.f;
                        fvgVar = fweVar.e;
                        this = fweVar.d;
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    long j = this.c;
                    fweVar.d = this;
                    fweVar.e = fvgVar;
                    fweVar.f = fwwVar;
                    fweVar.c = 1;
                    if (okl.e(j, fweVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                d.l().G("[%s][Scrolled] scrollDelay reached, CF : [%s]", a, fwwVar);
                String packageName = fvgVar.b.getPackageName();
                ogo.d(packageName, "getPackageName(...)");
                this.i(packageName, fwwVar);
                return ocn.a;
            }
        }
        fweVar = new fwe(this, oeiVar);
        Object obj2 = fweVar.a;
        oeq oeqVar2 = oeq.a;
        i = fweVar.c;
        if (i == 0) {
        }
        d.l().G("[%s][Scrolled] scrollDelay reached, CF : [%s]", a, fwwVar);
        String packageName2 = fvgVar.b.getPackageName();
        ogo.d(packageName2, "getPackageName(...)");
        this.i(packageName2, fwwVar);
        return ocn.a;
    }

    @Override // defpackage.jad
    public final /* synthetic */ Set c() {
        return hjl.x(this);
    }

    @Override // defpackage.jad
    public final Set d() {
        return this.l;
    }

    @Override // defpackage.gvu
    public final synchronized void e(gvp gvpVar) {
        fvl fvlVar;
        List list;
        ComponentName componentName = gvpVar.a;
        String packageName = componentName.getPackageName();
        ogo.d(packageName, "getPackageName(...)");
        loq l = d.l();
        String str = a;
        String str2 = gvpVar.b;
        l.K("[%s][onConversationEntered] [%s] [%s]", str, packageName, str2);
        this.n.F(new fwh(packageName, str2, 1));
        ogo.b(str2);
        ogo.b(componentName);
        fvg fvgVar = new fvg(str2, componentName);
        j(fvgVar);
        fwc fwcVar = (fwc) this.j.get(fvgVar);
        if (fwcVar != null && fwcVar.a()) {
            return;
        }
        fww fwwVar = null;
        if (fwcVar != null) {
            fvlVar = fwcVar.b;
        } else {
            fvlVar = null;
        }
        if (fwcVar != null) {
            fwwVar = fwcVar.d;
        }
        if (fvlVar != null && fwwVar != null) {
            if (ogo.i(fwwVar.e, fvlVar)) {
                list = m(fwwVar);
            } else {
                list = odc.a;
            }
            fvu fvuVar = new fvu(packageName);
            Instant instant = gvpVar.d;
            fwd fwdVar = fwd.b;
            ogo.d(instant, "timestamp(...)");
            h(fvgVar, fvuVar, fvlVar, list, fwdVar, instant);
            return;
        }
        LruCache lruCache = this.j;
        fwd fwdVar2 = fwd.a;
        fww fwwVar2 = new fww(new fvu(packageName), (List) odc.a, false, (fvl) null, (fvc) null, (Set) null, (fvv) null, (Instant) null, 497);
        Instant instant2 = gvpVar.d;
        ogo.d(instant2, "timestamp(...)");
        lruCache.put(fvgVar, new fwc(str2, null, fwdVar2, fwwVar2, instant2));
    }

    @Override // defpackage.gvu
    public final synchronized void f(gvp gvpVar, gvw gvwVar, boolean z) {
        ogo.e(gvwVar, "exitReason");
        ComponentName componentName = gvpVar.a;
        String packageName = componentName.getPackageName();
        ogo.d(packageName, "getPackageName(...)");
        if (z && !ogy.v(packageName)) {
            this.i.b(packageName, Instant.now());
        }
        String str = gvpVar.b;
        ogo.b(str);
        ogo.b(componentName);
        fvg fvgVar = new fvg(str, componentName);
        j(fvgVar);
        if (gvwVar != gvw.DEFAULT) {
            d.l().L("[%s][onConversationExited] [%s] [%s] exitReason (%s), resetConversationSession", a, packageName, str, gvwVar);
            k(fvgVar);
            return;
        }
        lph lphVar = d;
        loq l = lphVar.l();
        String str2 = a;
        l.K("[%s][onConversationExited] [%s] [%s]", str2, packageName, str);
        this.n.F(new fwh(packageName, str, 0));
        fwc fwcVar = (fwc) this.j.get(fvgVar);
        if (fwcVar == null) {
            ((lpe) lphVar.h()).v("[%s] [onConversationExited] Invalid State ERROR: current state is null.", str2);
        } else if (fwcVar.a()) {
            fvl fvlVar = fwcVar.b;
            if (fvlVar == null) {
                return;
            }
            fvu fvuVar = new fvu(packageName);
            fww fwwVar = fwcVar.d;
            Instant instant = gvpVar.d;
            List m = m(fwwVar);
            fwd fwdVar = fwd.e;
            ogo.d(instant, "timestamp(...)");
            h(fvgVar, fvuVar, fvlVar, m, fwdVar, instant);
        } else {
            ((lpe) lphVar.f()).v("[%s] [onConversationExited] Current session is not active", str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0268, code lost:
        if (r4 == false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0459, code lost:
        r4 = java.lang.Boolean.valueOf(r4.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0579, code lost:
        if (r2.h != defpackage.fvv.c) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x057d, code lost:
        if (r48 == false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x057f, code lost:
        r4 = (defpackage.fwn) r1.d.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0587, code lost:
        if (r4 == null) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0589, code lost:
        r4 = r4.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x058b, code lost:
        if (r4 != null) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x058d, code lost:
        r4 = defpackage.odc.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x058f, code lost:
        if (r4 == null) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0595, code lost:
        if (r4.isEmpty() == false) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0598, code lost:
        r4 = defpackage.obr.H(defpackage.obr.L(new defpackage.fwo(r4, 1)));
        r6 = r2.c;
        r7 = new java.util.ArrayList(defpackage.obr.aC(r6));
        r6 = r6.iterator();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x05ba, code lost:
        if (r6.hasNext() == false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x05bc, code lost:
        r11 = r6.next();
        r12 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05c2, code lost:
        if (r10 >= 0) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x05c4, code lost:
        defpackage.obr.T();
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05c7, code lost:
        r11 = (defpackage.fxj) r11;
        r13 = (java.lang.Integer) r4.remove(r11.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x05d3, code lost:
        if (r13 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x05d5, code lost:
        r13 = r13.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x05da, code lost:
        if (r13 <= 1) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05dc, code lost:
        r4.put(r11.b(), java.lang.Integer.valueOf(r13 - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x05e9, code lost:
        r11 = defpackage.fxj.c((defpackage.fxj) r2.c.get(r10), null, 2015);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x05f9, code lost:
        r7.add(r11);
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x05fe, code lost:
        r38 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0601, code lost:
        r38 = r2.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0606, code lost:
        ((defpackage.lpe) defpackage.fwp.a.h()).v("[%s] Conflict state: some messages have not been observed.\nnewMessage: false, isScroll: false", defpackage.fwp.b);
        r4 = r2.c;
        r6 = new java.util.ArrayList(defpackage.obr.aC(r4));
        r4 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0628, code lost:
        if (r4.hasNext() == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x062a, code lost:
        r6.add(defpackage.fxj.c((defpackage.fxj) r4.next(), null, 2015));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x029f A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03b3 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03c2 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03e5 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040a A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x042b A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x043d A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x044b A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0451 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0452 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0463 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0466 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04b4 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04c6 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04e5 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0501 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x064e A[Catch: all -> 0x0911, LOOP:12: B:269:0x0648->B:271:0x064e, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x067c A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0713 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0754 A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x075a A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x078d A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x086a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x08ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x08bf A[Catch: all -> 0x0911, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0043, B:9:0x0065, B:12:0x0070, B:14:0x007a, B:19:0x009c, B:21:0x00a4, B:23:0x00a8, B:25:0x00ad, B:26:0x00bc, B:28:0x00c2, B:29:0x00d0, B:31:0x00d8, B:33:0x00de, B:35:0x00f0, B:36:0x00f4, B:38:0x00fa, B:40:0x0107, B:42:0x0124, B:59:0x01a7, B:123:0x028a, B:124:0x0297, B:126:0x029f, B:128:0x02a9, B:131:0x02af, B:133:0x02b7, B:136:0x02cd, B:138:0x02d8, B:144:0x02e8, B:137:0x02d6, B:145:0x0391, B:147:0x03b3, B:149:0x03bc, B:151:0x03c2, B:153:0x03cb, B:155:0x03e5, B:157:0x03f5, B:158:0x0404, B:160:0x040a, B:162:0x041b, B:163:0x041f, B:165:0x042b, B:167:0x0430, B:195:0x048b, B:196:0x04ae, B:198:0x04b4, B:200:0x04bc, B:201:0x04c0, B:203:0x04c6, B:205:0x04d4, B:210:0x04f2, B:298:0x06f5, B:300:0x0713, B:302:0x071b, B:304:0x072b, B:306:0x0754, B:309:0x075a, B:310:0x0776, B:311:0x0789, B:313:0x078d, B:315:0x0793, B:337:0x0857, B:316:0x07a4, B:318:0x07a8, B:319:0x07b9, B:320:0x07d8, B:322:0x07de, B:323:0x07eb, B:324:0x07fa, B:326:0x0800, B:327:0x080c, B:328:0x0814, B:330:0x081a, B:332:0x0828, B:334:0x084e, B:333:0x0842, B:340:0x0866, B:343:0x086c, B:345:0x0874, B:347:0x0889, B:349:0x089f, B:353:0x08a6, B:356:0x08af, B:358:0x08b9, B:360:0x08bf, B:362:0x08c5, B:364:0x08c9, B:368:0x08f2, B:370:0x08f6, B:371:0x0907, B:213:0x0501, B:235:0x0575, B:239:0x057f, B:241:0x0589, B:245:0x0591, B:248:0x0598, B:249:0x05b6, B:251:0x05bc, B:253:0x05c4, B:254:0x05c7, B:256:0x05d5, B:258:0x05dc, B:259:0x05e9, B:261:0x05f9, B:273:0x065f, B:276:0x067c, B:278:0x068a, B:280:0x068e, B:284:0x0698, B:287:0x069e, B:288:0x06a9, B:290:0x06af, B:292:0x06ba, B:293:0x06be, B:294:0x06cb, B:296:0x06d1, B:297:0x06df, B:286:0x069c, B:263:0x0601, B:243:0x058d, B:264:0x0606, B:265:0x0624, B:267:0x062a, B:268:0x0639, B:269:0x0648, B:271:0x064e, B:216:0x050c, B:218:0x0516, B:220:0x051e, B:222:0x0522, B:224:0x0528, B:225:0x053c, B:227:0x0542, B:229:0x0552, B:231:0x055e, B:233:0x0565, B:206:0x04dd, B:208:0x04e5, B:169:0x0435, B:173:0x0447, B:175:0x044b, B:182:0x0459, B:185:0x0463, B:186:0x0466, B:188:0x0471, B:189:0x0474, B:191:0x047f, B:192:0x0482, B:193:0x0487, B:179:0x0452, B:194:0x0488, B:172:0x043d, B:43:0x0135, B:45:0x0139, B:46:0x0149, B:47:0x0152, B:49:0x0158, B:51:0x016a, B:58:0x019a, B:62:0x01b1, B:63:0x01b8, B:64:0x01b9, B:66:0x01bd, B:69:0x01ce, B:70:0x01d2, B:72:0x01d8, B:76:0x01e5, B:78:0x01e9, B:80:0x01ed, B:81:0x01fd, B:96:0x0239, B:98:0x023d, B:100:0x0241, B:102:0x0247, B:103:0x024d, B:105:0x0253, B:112:0x026b, B:114:0x026f, B:121:0x027a, B:84:0x0209, B:86:0x0213, B:87:0x021c, B:93:0x0231), top: B:380:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x08f0  */
    /* JADX WARN: Type inference failed for: r4v54, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v63, types: [java.lang.Object] */
    @Override // defpackage.gvv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void g(gvp gvpVar, List list, boolean z, boolean z2) {
        String str;
        ArrayList arrayList;
        Iterator it;
        fvg fvgVar;
        fwc fwcVar;
        fww fwwVar;
        String str2;
        char c;
        fvi fviVar;
        bqh bqhVar;
        char c2;
        fvf fvfVar;
        IBinder iBinder;
        fvh fvhVar;
        gvs gvsVar;
        Object obj;
        fxj fxjVar;
        int i;
        fvv fvvVar;
        Boolean bool;
        ArrayList arrayList2;
        String str3;
        String b;
        fwn fwnVar;
        int intValue;
        String a2;
        String str4;
        Collection collection;
        fww fwwVar2;
        fvl fvlVar;
        fwc fwcVar2;
        fwd fwdVar;
        olm olmVar;
        fwc fwcVar3;
        fvl fvlVar2;
        Optional optional;
        bqi bqiVar;
        boolean z3;
        int i2;
        Object obj2;
        Object next;
        int i3;
        int i4;
        String str5;
        Set set;
        String str6;
        Iterator it2;
        gvs gvsVar2;
        lph lphVar = d;
        loq l = lphVar.l();
        String str7 = a;
        l.Q("Received : [%s][onConversationTurn] %s] [NewMessage : %s] [Scroll %s] [Needs Revision %s],[GroupChat %s],[vcSessionId : %s] [ActivityID: %s][LocusId %s][ComponentName %s]", str7, gvpVar.b(), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(gvpVar.g), Boolean.valueOf(gvpVar.f), gvpVar.b, gvpVar.e, gvpVar.c, gvpVar.a);
        if (!list.isEmpty()) {
            String b2 = gvpVar.b();
            String str8 = gvpVar.b;
            ogo.d(str8, "vcSessionId(...)");
            ComponentName componentName = gvpVar.a;
            ogo.d(componentName, "componentName(...)");
            fvg fvgVar2 = new fvg(str8, componentName);
            fwc fwcVar4 = (fwc) this.j.get(fvgVar2);
            if (fwcVar4 == null) {
                lphVar.l().G("[%s] Received onConversationTurn event with null currentSessionState for package [%s], skip processing", str7, b2);
            } else if (!ogo.i(fwcVar4.a, gvpVar.b)) {
                lphVar.l().K("[current state %s] [current session id %s] [capture session id %s]", fwcVar4.c, fwcVar4.a, gvpVar.b);
                ((lpe) lphVar.h()).v("[%s][onConversationTurn] Invalid state detected, ignoring and returning.", str7);
                k(fvgVar2);
            } else if (z || (gvsVar2 = (gvs) obr.ai(list)) == null || gvsVar2.i != 2) {
                if (gvpVar.g) {
                    fwq fwqVar = this.g;
                    ArrayList arrayList3 = new ArrayList(obr.aC(list));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((gvs) it3.next()).c.c);
                    }
                    Set ax = obr.ax(arrayList3);
                    if (!gvpVar.f && ax.size() == 2) {
                        String str9 = ((gvs) list.get(0)).a.c;
                        if (ax.contains(str9)) {
                            for (Object obj3 : ax) {
                                String str10 = (String) obj3;
                                if (!ogo.i(str10, str9)) {
                                    fwq.a.l().v("[%s] Sender identified via Individual Chat", fwq.b);
                                    String b3 = gvpVar.b();
                                    ogo.d(b3, "packageName(...)");
                                    ogo.b(str10);
                                    dqc dqcVar = fwqVar.c;
                                    if (dqcVar == null) {
                                        ((lpe) fwq.a.h()).v("[%s] senderIDReader is null", fwq.b);
                                    } else if (fwqVar.d == null) {
                                        ((lpe) fwq.a.h()).v("[%s] senderIDWriter is null", fwq.b);
                                    } else {
                                        Iterator it4 = dqcVar.a().iterator();
                                        boolean z4 = true;
                                        while (it4.hasNext()) {
                                            fws fwsVar = (fws) it4.next();
                                            boolean i5 = ogo.i(str10, fwsVar.a);
                                            if (i5 != fwsVar.c) {
                                                it2 = it4;
                                                new fws(fwsVar.a, fwsVar.b, i5, fwsVar.d);
                                                fwq.a.l().v("[%s] Erroneous sender updated.", fwq.b);
                                                fwqVar.d.a();
                                            } else {
                                                it2 = it4;
                                            }
                                            it4 = it2;
                                            if (i5) {
                                                z4 = false;
                                            }
                                        }
                                        if (z4) {
                                            new fws(str10, b3, true, ode.a);
                                            fwqVar.d.a();
                                        }
                                    }
                                    str5 = (String) obj3;
                                    str = str5;
                                    arrayList = new ArrayList(obr.aC(list));
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        gvs gvsVar3 = (gvs) it.next();
                                        gvq gvqVar = gvsVar3.d;
                                        if (gvqVar != null) {
                                            optional = gvqVar.b;
                                        } else {
                                            optional = null;
                                        }
                                        if (optional != null && gvqVar.b.isPresent()) {
                                            gvqVar.b.get();
                                            bqiVar = ((hdg) gvqVar.b.get()).a;
                                        } else {
                                            bqiVar = null;
                                        }
                                        if (str != null) {
                                            z3 = str.equals(gvsVar3.c.c);
                                        } else {
                                            z3 = gvsVar3.e;
                                        }
                                        boolean z5 = z3;
                                        if (gvsVar3.f) {
                                            i2 = 2;
                                        } else if (z5) {
                                            i2 = 3;
                                        } else {
                                            i2 = 4;
                                        }
                                        String str11 = gvsVar3.a.c;
                                        ogo.d(str11, "value(...)");
                                        String str12 = gvsVar3.c.c;
                                        ogo.d(str12, "value(...)");
                                        String str13 = gvsVar3.d.c;
                                        ogo.d(str13, "value(...)");
                                        String str14 = gvsVar3.b.c;
                                        ogo.d(str14, "value(...)");
                                        Instant instant = gvpVar.d;
                                        Iterator it5 = it;
                                        ogo.d(instant, "timestamp(...)");
                                        fwr fwrVar = this.e;
                                        String str15 = b2;
                                        String b4 = gvpVar.b();
                                        ogo.d(b4, "packageName(...)");
                                        ogo.e(gvsVar3, "messageTurn");
                                        ogo.e(b4, "packageName");
                                        arrayList.add(new fxj(new fvm(fye.b("message_")), str11, str12, str13, z5, true, str14, instant, fwrVar.b(obr.aE(obr.P(gvsVar3.a.c, gvsVar3.c.c, String.valueOf(gvsVar3.e), gvsVar3.d.c), "|", null, null, 0, null, null, 62), b4), bqiVar, i2));
                                        it = it5;
                                        b2 = str15;
                                        str = str;
                                        fvgVar2 = fvgVar2;
                                        fwcVar4 = fwcVar4;
                                    }
                                    String str16 = b2;
                                    fvgVar = fvgVar2;
                                    fwcVar = fwcVar4;
                                    String str17 = str;
                                    String b5 = gvpVar.b();
                                    ogo.d(b5, "packageName(...)");
                                    fvu fvuVar = new fvu(b5);
                                    boolean z6 = !z;
                                    str2 = gvpVar.c;
                                    fvc fvcVar = fvc.c;
                                    fvj[] fvjVarArr = new fvj[4];
                                    if (str2 == null) {
                                        fviVar = new fvi(str2);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        fviVar = null;
                                    }
                                    fvjVarArr[c] = fviVar;
                                    bqhVar = gvpVar.e;
                                    if (bqhVar == null) {
                                        fvfVar = new fvf(bqhVar);
                                        c2 = 1;
                                    } else {
                                        c2 = 1;
                                        fvfVar = null;
                                    }
                                    fvjVarArr[c2] = fvfVar;
                                    ComponentName componentName2 = gvpVar.a;
                                    String str18 = gvpVar.b;
                                    ogo.d(str18, "vcSessionId(...)");
                                    ogo.b(componentName2);
                                    fvjVarArr[2] = new fvg(str18, componentName2);
                                    iBinder = gvpVar.h;
                                    if (iBinder == null) {
                                        String b6 = gvpVar.b();
                                        ogo.d(b6, "packageName(...)");
                                        fvhVar = new fvh(b6, iBinder);
                                    } else {
                                        fvhVar = null;
                                    }
                                    fvjVarArr[3] = fvhVar;
                                    List aT = obr.aT(fvjVarArr);
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj4 : aT) {
                                        if (!ogy.v(((fvj) obj4).a())) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    Set ax2 = obr.ax(arrayList4);
                                    gvsVar = (gvs) obr.ai(list);
                                    if (gvsVar == null && gvsVar.i == 2) {
                                        fvvVar = fvv.c;
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            obj = null;
                                        } else {
                                            obj = arrayList.get(arrayList.size() - 1);
                                        }
                                        fxjVar = (fxj) obj;
                                        if (fxjVar == null) {
                                            i = fxjVar.g;
                                        } else {
                                            i = 0;
                                        }
                                        if (i != 0 && i - 1 == 1) {
                                            fvvVar = fvv.f;
                                        }
                                        bool = null;
                                        if (bool != null) {
                                            fvvVar = fvv.a;
                                        } else if (ogo.i(bool, true)) {
                                            fvvVar = fvv.d;
                                        } else if (ogo.i(bool, false)) {
                                            fvvVar = fvv.e;
                                        } else {
                                            throw new obz();
                                        }
                                    }
                                    fvv fvvVar2 = fvvVar;
                                    Instant instant2 = gvpVar.d;
                                    ogo.d(instant2, "timestamp(...)");
                                    fwwVar = new fww(fvuVar, arrayList, z6, (fvl) null, fvcVar, ax2, fvvVar2, instant2, 17);
                                    fwp fwpVar = this.f;
                                    arrayList2 = new ArrayList();
                                    for (Object obj5 : fwwVar.g) {
                                        if (obj5 instanceof fvi) {
                                            arrayList2.add(obj5);
                                        }
                                    }
                                    if (arrayList2.isEmpty() && !TextUtils.isEmpty(((fvi) obr.ag(arrayList2)).a)) {
                                        str3 = ((fvi) obr.ag(arrayList2)).a;
                                    } else if (!fwwVar.c.isEmpty()) {
                                        str3 = ((fxj) obr.ag(fwwVar.c)).a;
                                    } else {
                                        str3 = "";
                                    }
                                    b = fwpVar.c.b(str3, fwwVar.b.a);
                                    if (b != null) {
                                        String a3 = fwpVar.c.a(fwwVar);
                                        if (a3 != null && (fwnVar = (fwn) fwpVar.d.get(b)) != null) {
                                            if (!ogo.i(a3, fwnVar.a)) {
                                                List list2 = fwnVar.b;
                                                if (list2 != null && !list2.isEmpty()) {
                                                    Map H = obr.H(obr.L(new fwo(list2, 0)));
                                                    for (fxj fxjVar2 : fwwVar.c) {
                                                        if (H.containsKey(fxjVar2.b())) {
                                                            Integer num = (Integer) H.remove(fxjVar2.b());
                                                            if (num != null && (intValue = num.intValue()) > 1) {
                                                                H.put(fxjVar2.b(), Integer.valueOf(intValue - 1));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            List<fxj> list3 = fwwVar.c;
                                            ArrayList arrayList5 = new ArrayList(obr.aC(list3));
                                            for (fxj fxjVar3 : list3) {
                                                arrayList5.add(fxj.c(fxjVar3, null, 2015));
                                            }
                                            ArrayList arrayList6 = arrayList5;
                                            fwwVar = fww.b(fwwVar, arrayList6, z2, new fvl(b), null, 483);
                                            a2 = fwpVar.c.a(fwwVar);
                                            if (a2 == null) {
                                                fvl fvlVar3 = fwwVar.e;
                                                LruCache lruCache = fwpVar.d;
                                                String str19 = fvlVar3.a;
                                                fwn fwnVar2 = (fwn) lruCache.get(str19);
                                                if (fwnVar2 != null) {
                                                    str4 = fwnVar2.a;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (!ogo.i(a2, str4)) {
                                                    if (fwnVar2 == null || (collection = fwnVar2.b) == null) {
                                                        collection = odc.a;
                                                    }
                                                    List list4 = fwwVar.c;
                                                    ArrayList<fxj> arrayList7 = new ArrayList();
                                                    for (Object obj6 : list4) {
                                                        if (((fxj) obj6).e) {
                                                            arrayList7.add(obj6);
                                                        }
                                                    }
                                                    ArrayList arrayList8 = new ArrayList(obr.aC(arrayList7));
                                                    for (fxj fxjVar4 : arrayList7) {
                                                        arrayList8.add(fxjVar4.b());
                                                    }
                                                    fwpVar.d.put(str19, new fwn(a2, obr.ar(obr.am(collection, arrayList8), 20)));
                                                }
                                            }
                                        }
                                        List<fxj> list32 = fwwVar.c;
                                        ArrayList arrayList52 = new ArrayList(obr.aC(list32));
                                        while (r4.hasNext()) {
                                        }
                                        ArrayList arrayList62 = arrayList52;
                                        fwwVar = fww.b(fwwVar, arrayList62, z2, new fvl(b), null, 483);
                                        a2 = fwpVar.c.a(fwwVar);
                                        if (a2 == null) {
                                        }
                                    }
                                    fwwVar2 = fwwVar;
                                    Trace.beginAsyncSection("pecan onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                    Trace.beginAsyncSection("autofill onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                    fvlVar = fwcVar.b;
                                    if (fvlVar != null && !ogo.i(fwwVar2.e, fvlVar) && !((gvs) obr.ag(list)).a.equals(gvq.a)) {
                                        d.l().K("[%s][onConversationTurn]: the conversationThreadId is changed, exit %s, enter %s", a, fvlVar, fwwVar2.e);
                                        String str20 = fwcVar.a;
                                        ComponentName componentName3 = gvpVar.a;
                                        ogo.d(componentName3, "componentName(...)");
                                        fvg fvgVar3 = new fvg(str20, componentName3);
                                        LruCache lruCache2 = this.j;
                                        fwd fwdVar2 = fwd.e;
                                        fwcVar3 = (fwc) lruCache2.get(fvgVar3);
                                        if (fwcVar3 == null) {
                                            fvlVar2 = fwcVar3.b;
                                        } else {
                                            fvlVar2 = null;
                                        }
                                        if (fvlVar2 != null) {
                                            fvu fvuVar2 = fwcVar3.g;
                                            fvl fvlVar4 = fwcVar3.b;
                                            List m = m(fwcVar3.d);
                                            Instant now = Instant.now();
                                            ogo.d(now, "instant(...)");
                                            h(fvgVar3, fvuVar2, fvlVar4, m, fwdVar2, now);
                                        }
                                        h(fvgVar, fwwVar2.b, fwwVar2.e, m(fwwVar2), fwd.b, fwcVar.e);
                                    }
                                    if (gvpVar.g) {
                                        fwq fwqVar2 = this.g;
                                        dqc dqcVar2 = fwqVar2.c;
                                        if (dqcVar2 == null) {
                                            ((lpe) fwq.a.h()).v("[%s] senderIDReader is null", fwq.b);
                                        } else if (fwqVar2.d == null) {
                                            ((lpe) fwq.a.h()).v("[%s] senderIDWriter is null", fwq.b);
                                        } else {
                                            String str21 = fwwVar2.b.a;
                                            List a4 = dqcVar2.a();
                                            LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(a4)), 16));
                                            for (Object obj7 : a4) {
                                                linkedHashMap.put(((fws) obj7).a, obj7);
                                            }
                                            List<fxj> list5 = fwwVar2.c;
                                            ArrayList arrayList9 = new ArrayList(obr.aC(list5));
                                            for (fxj fxjVar5 : list5) {
                                                arrayList9.add(fxjVar5.b);
                                            }
                                            for (String str22 : obr.ax(arrayList9)) {
                                                fws fwsVar2 = (fws) linkedHashMap.get(str22);
                                                if (fwsVar2 != null) {
                                                    fvl fvlVar5 = fwwVar2.e;
                                                    ogo.e(fvlVar5, "threadId");
                                                    new fws(fwsVar2.a, fwsVar2.b, fwsVar2.c, obr.A(fwsVar2.d, fvlVar5));
                                                } else {
                                                    new fws(str22, str21, false, obr.y(fwwVar2.e));
                                                }
                                                fwqVar2.d.a();
                                            }
                                        }
                                        if (str17 == null) {
                                            ((lpe) d.h()).s("[ConversationReconstructionConnector] exit because sender could not be identified.");
                                            return;
                                        }
                                    }
                                    if (!this.b && z2 && this.c != 0) {
                                        d.m().G("[%s] handleScrollingEvent: %s", a, fwwVar2.a);
                                        fvg l2 = l(fwwVar2);
                                        if (l2 != null && (olmVar = (olm) this.k.put(l2, ogl.s(this.h, null, null, new fwg(this, l2, fwwVar2, null), 3))) != null) {
                                            olmVar.s(null);
                                            return;
                                        }
                                    } else {
                                        j(fvgVar);
                                        if ((!this.b || !z2) && (fwcVar2 = (fwc) this.j.get(fvgVar)) != null) {
                                            fwdVar = fwcVar2.c;
                                            if (fwdVar == fwd.e) {
                                                fvv fvvVar3 = fwwVar2.h;
                                                if (fvvVar3 == fvv.d || fvvVar3 == fvv.e) {
                                                    d.l().G("[%s][onConversationTurn] Post-exited background events detected, buffering event for package %s.", a, str16);
                                                    this.j.put(fvgVar, fwc.b(fwcVar2, null, obr.ar(obr.an(fwcVar2.f, fwwVar2), 3), 31));
                                                    return;
                                                }
                                            } else {
                                                if (fwdVar == fwd.a) {
                                                    h(fvgVar, fwwVar2.b, fwwVar2.e, m(fwwVar2), fwd.b, fwcVar2.e);
                                                }
                                                ogo.b(str16);
                                                i(str16, fwwVar2);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    }
                    dqc dqcVar3 = fwqVar.c;
                    if (dqcVar3 != null) {
                        ogo.d(gvpVar.b(), "packageName(...)");
                        List a5 = dqcVar3.a();
                        if (a5 != null) {
                            Iterator it6 = a5.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    obj2 = it6.next();
                                    if (((fws) obj2).c) {
                                        break;
                                    }
                                } else {
                                    obj2 = null;
                                    break;
                                }
                            }
                            fws fwsVar3 = (fws) obj2;
                            if (fwsVar3 != null && (str6 = fwsVar3.a) != null) {
                                fwq.a.l().v("[%s] Sender identified via participant history", fwq.b);
                                str = str6;
                                arrayList = new ArrayList(obr.aC(list));
                                it = list.iterator();
                                while (it.hasNext()) {
                                }
                                String str162 = b2;
                                fvgVar = fvgVar2;
                                fwcVar = fwcVar4;
                                String str172 = str;
                                String b52 = gvpVar.b();
                                ogo.d(b52, "packageName(...)");
                                fvu fvuVar3 = new fvu(b52);
                                boolean z62 = !z;
                                str2 = gvpVar.c;
                                fvc fvcVar2 = fvc.c;
                                fvj[] fvjVarArr2 = new fvj[4];
                                if (str2 == null) {
                                }
                                fvjVarArr2[c] = fviVar;
                                bqhVar = gvpVar.e;
                                if (bqhVar == null) {
                                }
                                fvjVarArr2[c2] = fvfVar;
                                ComponentName componentName22 = gvpVar.a;
                                String str182 = gvpVar.b;
                                ogo.d(str182, "vcSessionId(...)");
                                ogo.b(componentName22);
                                fvjVarArr2[2] = new fvg(str182, componentName22);
                                iBinder = gvpVar.h;
                                if (iBinder == null) {
                                }
                                fvjVarArr2[3] = fvhVar;
                                List aT2 = obr.aT(fvjVarArr2);
                                ArrayList arrayList42 = new ArrayList();
                                while (r4.hasNext()) {
                                }
                                Set ax22 = obr.ax(arrayList42);
                                gvsVar = (gvs) obr.ai(list);
                                if (gvsVar == null) {
                                }
                                if (!arrayList.isEmpty()) {
                                }
                                fxjVar = (fxj) obj;
                                if (fxjVar == null) {
                                }
                                if (i != 0) {
                                }
                                bool = null;
                                if (bool != null) {
                                }
                                fvv fvvVar22 = fvvVar;
                                Instant instant22 = gvpVar.d;
                                ogo.d(instant22, "timestamp(...)");
                                fwwVar = new fww(fvuVar3, arrayList, z62, (fvl) null, fvcVar2, ax22, fvvVar22, instant22, 17);
                                fwp fwpVar2 = this.f;
                                arrayList2 = new ArrayList();
                                while (r4.hasNext()) {
                                }
                                if (arrayList2.isEmpty()) {
                                }
                                if (!fwwVar.c.isEmpty()) {
                                }
                                b = fwpVar2.c.b(str3, fwwVar.b.a);
                                if (b != null) {
                                }
                                fwwVar2 = fwwVar;
                                Trace.beginAsyncSection("pecan onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                Trace.beginAsyncSection("autofill onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                fvlVar = fwcVar.b;
                                if (fvlVar != null) {
                                }
                                if (gvpVar.g) {
                                }
                                if (!this.b) {
                                }
                                j(fvgVar);
                                if (!this.b) {
                                }
                                fwdVar = fwcVar2.c;
                                if (fwdVar == fwd.e) {
                                }
                            } else {
                                Iterator it7 = a5.iterator();
                                if (!it7.hasNext()) {
                                    next = null;
                                } else {
                                    next = it7.next();
                                    if (it7.hasNext()) {
                                        int size = ((fws) next).d.size();
                                        while (true) {
                                            Object next2 = it7.next();
                                            int size2 = ((fws) next2).d.size();
                                            if (size < size2) {
                                                i3 = size2;
                                            } else {
                                                i3 = size;
                                            }
                                            if (size < size2) {
                                                next = next2;
                                            }
                                            if (!it7.hasNext()) {
                                                break;
                                            }
                                            size = i3;
                                        }
                                    }
                                }
                                fws fwsVar4 = (fws) next;
                                if (fwsVar4 != null && (set = fwsVar4.d) != null) {
                                    i4 = set.size();
                                } else {
                                    i4 = 0;
                                }
                                Iterator it8 = a5.iterator();
                                fws fwsVar5 = null;
                                boolean z7 = false;
                                while (true) {
                                    if (it8.hasNext()) {
                                        ?? next3 = it8.next();
                                        if (((fws) next3).d.size() == i4) {
                                            if (z7) {
                                                break;
                                            }
                                            fwsVar5 = next3;
                                            z7 = true;
                                        }
                                    }
                                }
                                fwsVar5 = null;
                                fws fwsVar6 = fwsVar5;
                                if (fwsVar6 == null || (str5 = fwsVar6.a) == null || i4 <= 1) {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    fwq.a.l().v("[%s] Sender identified via best guess", fwq.b);
                                    str = str5;
                                    arrayList = new ArrayList(obr.aC(list));
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                    }
                                    String str1622 = b2;
                                    fvgVar = fvgVar2;
                                    fwcVar = fwcVar4;
                                    String str1722 = str;
                                    String b522 = gvpVar.b();
                                    ogo.d(b522, "packageName(...)");
                                    fvu fvuVar32 = new fvu(b522);
                                    boolean z622 = !z;
                                    str2 = gvpVar.c;
                                    fvc fvcVar22 = fvc.c;
                                    fvj[] fvjVarArr22 = new fvj[4];
                                    if (str2 == null) {
                                    }
                                    fvjVarArr22[c] = fviVar;
                                    bqhVar = gvpVar.e;
                                    if (bqhVar == null) {
                                    }
                                    fvjVarArr22[c2] = fvfVar;
                                    ComponentName componentName222 = gvpVar.a;
                                    String str1822 = gvpVar.b;
                                    ogo.d(str1822, "vcSessionId(...)");
                                    ogo.b(componentName222);
                                    fvjVarArr22[2] = new fvg(str1822, componentName222);
                                    iBinder = gvpVar.h;
                                    if (iBinder == null) {
                                    }
                                    fvjVarArr22[3] = fvhVar;
                                    List aT22 = obr.aT(fvjVarArr22);
                                    ArrayList arrayList422 = new ArrayList();
                                    while (r4.hasNext()) {
                                    }
                                    Set ax222 = obr.ax(arrayList422);
                                    gvsVar = (gvs) obr.ai(list);
                                    if (gvsVar == null) {
                                    }
                                    if (!arrayList.isEmpty()) {
                                    }
                                    fxjVar = (fxj) obj;
                                    if (fxjVar == null) {
                                    }
                                    if (i != 0) {
                                        fvvVar = fvv.f;
                                        fvv fvvVar222 = fvvVar;
                                        Instant instant222 = gvpVar.d;
                                        ogo.d(instant222, "timestamp(...)");
                                        fwwVar = new fww(fvuVar32, arrayList, z622, (fvl) null, fvcVar22, ax222, fvvVar222, instant222, 17);
                                        fwp fwpVar22 = this.f;
                                        arrayList2 = new ArrayList();
                                        while (r4.hasNext()) {
                                        }
                                        if (arrayList2.isEmpty()) {
                                        }
                                        if (!fwwVar.c.isEmpty()) {
                                        }
                                        b = fwpVar22.c.b(str3, fwwVar.b.a);
                                        if (b != null) {
                                        }
                                        fwwVar2 = fwwVar;
                                        Trace.beginAsyncSection("pecan onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                        Trace.beginAsyncSection("autofill onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                        fvlVar = fwcVar.b;
                                        if (fvlVar != null) {
                                            d.l().K("[%s][onConversationTurn]: the conversationThreadId is changed, exit %s, enter %s", a, fvlVar, fwwVar2.e);
                                            String str202 = fwcVar.a;
                                            ComponentName componentName32 = gvpVar.a;
                                            ogo.d(componentName32, "componentName(...)");
                                            fvg fvgVar32 = new fvg(str202, componentName32);
                                            LruCache lruCache22 = this.j;
                                            fwd fwdVar22 = fwd.e;
                                            fwcVar3 = (fwc) lruCache22.get(fvgVar32);
                                            if (fwcVar3 == null) {
                                            }
                                            if (fvlVar2 != null) {
                                            }
                                            h(fvgVar, fwwVar2.b, fwwVar2.e, m(fwwVar2), fwd.b, fwcVar.e);
                                        }
                                        if (gvpVar.g) {
                                        }
                                        if (!this.b) {
                                        }
                                        j(fvgVar);
                                        if (!this.b) {
                                        }
                                        fwdVar = fwcVar2.c;
                                        if (fwdVar == fwd.e) {
                                        }
                                    }
                                    bool = null;
                                    if (bool != null) {
                                    }
                                    fvv fvvVar2222 = fvvVar;
                                    Instant instant2222 = gvpVar.d;
                                    ogo.d(instant2222, "timestamp(...)");
                                    fwwVar = new fww(fvuVar32, arrayList, z622, (fvl) null, fvcVar22, ax222, fvvVar2222, instant2222, 17);
                                    fwp fwpVar222 = this.f;
                                    arrayList2 = new ArrayList();
                                    while (r4.hasNext()) {
                                    }
                                    if (arrayList2.isEmpty()) {
                                    }
                                    if (!fwwVar.c.isEmpty()) {
                                    }
                                    b = fwpVar222.c.b(str3, fwwVar.b.a);
                                    if (b != null) {
                                    }
                                    fwwVar2 = fwwVar;
                                    Trace.beginAsyncSection("pecan onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                    Trace.beginAsyncSection("autofill onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                                    fvlVar = fwcVar.b;
                                    if (fvlVar != null) {
                                    }
                                    if (gvpVar.g) {
                                    }
                                    if (!this.b) {
                                    }
                                    j(fvgVar);
                                    if (!this.b) {
                                    }
                                    fwdVar = fwcVar2.c;
                                    if (fwdVar == fwd.e) {
                                    }
                                }
                            }
                        }
                    }
                }
                str = null;
                arrayList = new ArrayList(obr.aC(list));
                it = list.iterator();
                while (it.hasNext()) {
                }
                String str16222 = b2;
                fvgVar = fvgVar2;
                fwcVar = fwcVar4;
                String str17222 = str;
                String b5222 = gvpVar.b();
                ogo.d(b5222, "packageName(...)");
                fvu fvuVar322 = new fvu(b5222);
                boolean z6222 = !z;
                str2 = gvpVar.c;
                fvc fvcVar222 = fvc.c;
                fvj[] fvjVarArr222 = new fvj[4];
                if (str2 == null) {
                }
                fvjVarArr222[c] = fviVar;
                bqhVar = gvpVar.e;
                if (bqhVar == null) {
                }
                fvjVarArr222[c2] = fvfVar;
                ComponentName componentName2222 = gvpVar.a;
                String str18222 = gvpVar.b;
                ogo.d(str18222, "vcSessionId(...)");
                ogo.b(componentName2222);
                fvjVarArr222[2] = new fvg(str18222, componentName2222);
                iBinder = gvpVar.h;
                if (iBinder == null) {
                }
                fvjVarArr222[3] = fvhVar;
                List aT222 = obr.aT(fvjVarArr222);
                ArrayList arrayList4222 = new ArrayList();
                while (r4.hasNext()) {
                }
                Set ax2222 = obr.ax(arrayList4222);
                gvsVar = (gvs) obr.ai(list);
                if (gvsVar == null) {
                }
                if (!arrayList.isEmpty()) {
                }
                fxjVar = (fxj) obj;
                if (fxjVar == null) {
                }
                if (i != 0) {
                }
                bool = null;
                if (bool != null) {
                }
                fvv fvvVar22222 = fvvVar;
                Instant instant22222 = gvpVar.d;
                ogo.d(instant22222, "timestamp(...)");
                fwwVar = new fww(fvuVar322, arrayList, z6222, (fvl) null, fvcVar222, ax2222, fvvVar22222, instant22222, 17);
                fwp fwpVar2222 = this.f;
                arrayList2 = new ArrayList();
                while (r4.hasNext()) {
                }
                if (arrayList2.isEmpty()) {
                }
                if (!fwwVar.c.isEmpty()) {
                }
                b = fwpVar2222.c.b(str3, fwwVar.b.a);
                if (b != null) {
                }
                fwwVar2 = fwwVar;
                Trace.beginAsyncSection("pecan onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                Trace.beginAsyncSection("autofill onConversationTurn", (int) fwwVar2.i.toEpochMilli());
                fvlVar = fwcVar.b;
                if (fvlVar != null) {
                }
                if (gvpVar.g) {
                }
                if (!this.b) {
                }
                j(fvgVar);
                if (!this.b) {
                }
                fwdVar = fwcVar2.c;
                if (fwdVar == fwd.e) {
                }
            }
        }
    }
}
