package defpackage;

import android.util.Base64;
import android.util.Log;
import j$.net.URLDecoder;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iyd  reason: default package */
/* loaded from: classes.dex */
public final class iyd implements Runnable, Delayed {
    final /* synthetic */ iya a;
    final /* synthetic */ iyh b;

    public iyd() {
        throw null;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return 0;
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return 0L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:7|(2:9|10)(3:25|26|(7:28|(1:30)|31|32|(1:34)|36|37)(16:40|41|(4:437|438|439|(4:441|(5:444|445|(2:447|448)(2:450|(1:456)(3:452|453|454))|449|442)|490|(15:492|493|494|495|496|497|498|385|(1:387)|388|389|(1:391)|208|17|18)(2:504|505))(2:506|507))(3:43|44|(19:374|375|376|377|378|379|380|381|382|383|384|385|(0)|388|389|(0)|208|17|18)(15:46|47|48|50|51|(5:54|55|(2:56|(2:58|59))|61|52)|120|121|122|(2:358|359)|124|125|126|127|31a))|430|431|373|67|68|(1:70)(2:88|(7:90|72|(1:74)|75|76|(1:78)|(2:81|82)(3:(2:84|85)|17|18))(3:91|(1:93)(3:95|(1:97)|98)|94))|71|72|(0)|75|76|(0)|(0)(0)))|11|(1:13)|14|15|(1:20)|17|18|(4:(0)|(1:323)|(1:403)|(1:284))) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:(4:437|438|439|(4:441|(5:444|445|(2:447|448)(2:450|(1:456)(3:452|453|454))|449|442)|490|(15:492|493|494|495|496|497|498|385|(1:387)|388|389|(1:391)|208|17|18)(2:504|505))(2:506|507))(3:43|44|(19:374|375|376|377|378|379|380|381|382|383|384|385|(0)|388|389|(0)|208|17|18)(15:46|47|48|50|51|(5:54|55|(2:56|(2:58|59))|61|52)|120|121|122|(2:358|359)|124|125|126|127|31a))|67|68|(1:70)(2:88|(7:90|72|(1:74)|75|76|(1:78)|(2:81|82)(3:(2:84|85)|17|18))(3:91|(1:93)(3:95|(1:97)|98)|94))|71|72|(0)|75|76|(0)|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:129|130|(8:330|331|332|333|334|335|336|337)(5:132|133|134|136|(2:138|(1:140)(2:152|(7:154|(1:156)|157|158|(1:160)|162|163)(2:166|167)))(16:168|169|170|171|(2:173|(26:175|176|177|(1:179)(1:293)|(1:182)|(1:(1:185)(1:186))|187|(20:288|289|290|192|193|194|(1:196)|197|198|199|200|201|202|(1:204)|205|206|(1:209)|208|17|18)|191|192|193|194|(0)|197|198|199|200|201|202|(0)|205|206|(0)|208|17|18))|296|297|298|(1:300)(1:301)|142|(1:144)|145|146|(1:148)|17|18))|141|142|(0)|145|146|(0)|17|18) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:(20:288|289|290|192|193|194|(1:196)|197|198|199|200|201|202|(1:204)|205|206|(1:209)|208|17|18)|198|199|200|201|202|(0)|205|206|(0)|208|17|18) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:171|(2:173|(26:175|176|177|(1:179)(1:293)|(1:182)|(1:(1:185)(1:186))|187|(20:288|289|290|192|193|194|(1:196)|197|198|199|200|201|202|(1:204)|205|206|(1:209)|208|17|18)|191|192|193|194|(0)|197|198|199|200|201|202|(0)|205|206|(0)|208|17|18))|296|297|298|(1:300)(1:301)|142|(1:144)|145|146|(1:148)|17|18) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(13:(20:288|289|290|192|193|194|(1:196)|197|198|199|200|201|202|(1:204)|205|206|(1:209)|208|17|18)|198|199|200|201|202|(0)|205|206|(0)|208|17|18)|192|193|194|(0)|197) */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0280, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0281, code lost:
        r1 = r0;
        r3 = defpackage.iyh.a;
        r8 = "Maybe reset connectionAttempts failed, see exception: ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0286, code lost:
        android.util.Log.w(r3, r8, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0429, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x042a, code lost:
        r1 = r0;
        r3 = defpackage.iyh.a;
        r5 = "Maybe reset connectionAttempts failed, see exception: ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0431, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0432, code lost:
        r3 = 2;
        r19 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0435, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0439, code lost:
        if ((r0 instanceof defpackage.iyg) == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0442, code lost:
        throw new defpackage.iyg(r0, 11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0445, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0446, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x04b2, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x04c3, code lost:
        r10 = 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x04c5, code lost:
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0512, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0513, code lost:
        r1 = r0;
        r3 = defpackage.iyh.a;
        r8 = "Maybe reset connectionAttempts failed, see exception: ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x051c, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0560, code lost:
        r10 = 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0562, code lost:
        r5 = r0;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x05f0, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x05f1, code lost:
        android.util.Log.w(defpackage.iyh.a, "Maybe reset connectionAttempts failed, see exception: ", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0219 A[Catch: IOException -> 0x021c, TRY_LEAVE, TryCatch #48 {IOException -> 0x021c, blocks: (B:111:0x0211, B:113:0x0219), top: B:505:0x0211 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x027d A[Catch: IOException -> 0x0280, TRY_LEAVE, TryCatch #20 {IOException -> 0x0280, blocks: (B:152:0x0275, B:154:0x027d), top: B:478:0x0275 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0424 A[Catch: IOException -> 0x0429, TRY_LEAVE, TryCatch #42 {IOException -> 0x0429, blocks: (B:266:0x041c, B:268:0x0424), top: B:499:0x041c }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x050d A[Catch: IOException -> 0x0512, TRY_LEAVE, TryCatch #36 {IOException -> 0x0512, blocks: (B:343:0x0505, B:345:0x050d), top: B:491:0x0505 }] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x05a3 A[Catch: all -> 0x0605, TryCatch #67 {all -> 0x0605, blocks: (B:399:0x059d, B:401:0x05a3, B:403:0x05ad, B:406:0x05b9, B:408:0x05c4, B:410:0x05ce, B:413:0x05d4), top: B:523:0x059d }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x05ad A[Catch: all -> 0x0605, TryCatch #67 {all -> 0x0605, blocks: (B:399:0x059d, B:401:0x05a3, B:403:0x05ad, B:406:0x05b9, B:408:0x05c4, B:410:0x05ce, B:413:0x05d4), top: B:523:0x059d }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x05ec A[Catch: IOException -> 0x05f0, TRY_LEAVE, TryCatch #3 {IOException -> 0x05f0, blocks: (B:418:0x05e4, B:420:0x05ec), top: B:457:0x05e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x061e A[Catch: IOException -> 0x0622, TRY_LEAVE, TryCatch #46 {IOException -> 0x0622, blocks: (B:435:0x0616, B:437:0x061e), top: B:503:0x0616 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bc  */
    /* JADX WARN: Type inference failed for: r10v60 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r10v73, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v77 */
    /* JADX WARN: Type inference failed for: r12v33, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v28 */
    /* JADX WARN: Type inference failed for: r19v29 */
    /* JADX WARN: Type inference failed for: r19v32, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r19v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v0, types: [iyh] */
    /* JADX WARN: Type inference failed for: r3v126, types: [int] */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v132 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v21, types: [int] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v34, types: [iyk] */
    /* JADX WARN: Type inference failed for: r8v36, types: [iyk] */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v73 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ixx ixxVar;
        boolean f;
        ?? r5;
        File file;
        String str;
        ?? a;
        boolean g;
        iyk iykVar;
        ixz a2;
        lit litVar;
        int i;
        File file2;
        Throwable th;
        iyk iykVar2;
        int i2;
        Throwable th2;
        int i3;
        iyk iykVar3;
        ixz ixzVar;
        Throwable th3;
        ixw ixwVar;
        HttpURLConnection httpURLConnection;
        boolean z;
        ixw ixwVar2;
        iyk iykVar4;
        boolean z2;
        iyk iykVar5;
        int i4;
        iyk iykVar6;
        ixw a3;
        ixw ixwVar3;
        boolean z3;
        int i5;
        iyk iykVar7;
        boolean k;
        ?? r8;
        ?? r9;
        ?? r92;
        ixu ixuVar;
        ixz ixzVar2;
        boolean z4;
        int i6;
        char c;
        String str2;
        int i7;
        int i8;
        int i9;
        iyk iykVar8;
        iyk iykVar9;
        ?? r3;
        Throwable th4;
        FileInputStream fileInputStream;
        FileNotFoundException fileNotFoundException;
        HttpURLConnection b;
        HttpURLConnection httpURLConnection2;
        Throwable th5;
        HttpURLConnection httpURLConnection3;
        int i10;
        int i11;
        long a4;
        int i12;
        Throwable th6;
        long j;
        HttpURLConnection httpURLConnection4;
        long j2;
        HttpURLConnection httpURLConnection5;
        IOException iOException;
        int i13;
        long j3;
        HttpURLConnection httpURLConnection6;
        ixw ixwVar4;
        int i14;
        Throwable th7;
        int i15;
        int i16;
        int responseCode;
        int i17;
        String headerField;
        String headerField2;
        long parseLong;
        InputStream inputStream;
        int i18;
        Throwable th8;
        boolean z5;
        int i19;
        iyk iykVar10;
        ?? r2 = this.b;
        iya iyaVar = this.a;
        synchronized (r2) {
            ixxVar = iyaVar.d;
            f = iyaVar.f();
            r5 = iyaVar.a;
            file = iyaVar.b;
            str = iyaVar.c;
            a = ixv.a(r5);
            g = iya.g(r5);
            iykVar = iyaVar.e;
            a2 = iyaVar.a();
            ixy ixyVar = iyaVar.j;
            litVar = iyaVar.f;
            i = iyaVar.i + 1;
            iyaVar.i = i;
        }
        File file3 = new File(file, str);
        long j4 = 0;
        try {
            try {
            } catch (IOException | RuntimeException e) {
                i2 = 11;
                file2 = file3;
                th2 = e;
                i3 = 2;
                iykVar3 = iykVar;
                ixzVar = a2;
            }
            if (f) {
                i7 = -1;
                file2 = file3;
                ixwVar3 = new ixw(2, -1, null, null);
                iykVar10 = iykVar;
                r3 = 1;
            } else {
                try {
                    k = r2.k(a2);
                } catch (IOException | RuntimeException e2) {
                    e = e2;
                    i5 = 11;
                    file2 = file3;
                    i3 = 2;
                    iykVar7 = iykVar;
                    ixzVar = a2;
                } catch (Throwable th9) {
                    th = th9;
                }
                if (!k) {
                    if (iyaVar.k != -1) {
                        r2.e();
                    }
                    try {
                        if (iykVar.a() > 0) {
                            iyaVar.i = 1;
                        }
                    } catch (IOException e3) {
                        Log.w(iyh.a, "Maybe reset connectionAttempts failed, see exception: ", e3);
                    }
                    r2.f(iyaVar);
                    return;
                }
                try {
                } catch (Throwable th10) {
                    th = th10;
                }
                try {
                    if (a != 0) {
                        try {
                            try {
                                hgz.aa(ixv.a(r5));
                                r8 = r5.indexOf(44);
                                r92 = -1;
                                r9 = -1;
                                try {
                                    try {
                                    } catch (ixu e4) {
                                        e = e4;
                                        ixuVar = e;
                                        z4 = k;
                                        a = r8;
                                        ixzVar2 = r9;
                                        try {
                                            try {
                                                i6 = ixuVar.a;
                                            } catch (IOException | RuntimeException e5) {
                                                e = e5;
                                                iykVar = 2;
                                            }
                                            try {
                                            } catch (IOException | RuntimeException e6) {
                                                e = e6;
                                                th2 = e;
                                                ixzVar = ixzVar2;
                                                i3 = iykVar;
                                                iykVar8 = a;
                                                i2 = 11;
                                                iykVar3 = iykVar8;
                                                z = false;
                                                ixwVar2 = null;
                                                httpURLConnection = null;
                                                iykVar6 = iykVar3;
                                                i4 = i2;
                                                if (iyaVar.f()) {
                                                }
                                                z3 = false;
                                                iyh.j(httpURLConnection);
                                                if (iyaVar.k != -1) {
                                                }
                                                if (iykVar6.a() > j4) {
                                                }
                                                if (!z) {
                                                }
                                            }
                                            if (i6 == 0) {
                                                if (i6 != z4) {
                                                    c = 2;
                                                    c = 2;
                                                    c = 2;
                                                    if (i6 != 2) {
                                                        if (i6 != 3) {
                                                            str2 = "INVALID_PAYLOAD";
                                                        } else {
                                                            str2 = "INVALID_ENCODING";
                                                        }
                                                    } else {
                                                        str2 = "UNKNOWN_OPTION";
                                                    }
                                                } else {
                                                    c = 2;
                                                    str2 = "MALFORMED";
                                                }
                                                try {
                                                    ixwVar3 = new ixw(3, -1, "DataUri error type: ".concat(str2), null);
                                                    i7 = -1;
                                                    r3 = z4;
                                                    iykVar10 = a;
                                                    if (iyaVar.k != i7) {
                                                    }
                                                    if (iykVar10.a() > 0) {
                                                    }
                                                } catch (IOException | RuntimeException e7) {
                                                    e = e7;
                                                    iykVar = c;
                                                    th2 = e;
                                                    ixzVar = ixzVar2;
                                                    i3 = iykVar;
                                                    iykVar8 = a;
                                                    i2 = 11;
                                                    iykVar3 = iykVar8;
                                                    z = false;
                                                    ixwVar2 = null;
                                                    httpURLConnection = null;
                                                    iykVar6 = iykVar3;
                                                    i4 = i2;
                                                    if (iyaVar.f()) {
                                                    }
                                                    z3 = false;
                                                    iyh.j(httpURLConnection);
                                                    if (iyaVar.k != -1) {
                                                    }
                                                    if (iykVar6.a() > j4) {
                                                    }
                                                    if (!z) {
                                                    }
                                                }
                                                r2.m(file, str, ixxVar, ixwVar3, file2);
                                            }
                                            throw null;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            th = th;
                                            iykVar2 = a;
                                            th3 = th;
                                            ixwVar = null;
                                            httpURLConnection = null;
                                            iykVar4 = iykVar2;
                                            z2 = false;
                                            iykVar5 = iykVar4;
                                            iyh.j(httpURLConnection);
                                            if (iyaVar.k != -1) {
                                                r2.e();
                                            }
                                            try {
                                                if (iykVar5.a() > j4) {
                                                    iyaVar.i = 1;
                                                }
                                            } catch (IOException e8) {
                                                Log.w(iyh.a, "Maybe reset connectionAttempts failed, see exception: ", e8);
                                            }
                                            if (z2) {
                                                r2.i(iyaVar);
                                            } else {
                                                r2.m(file, str, ixxVar, ixwVar, file2);
                                            }
                                            throw th3;
                                        }
                                    }
                                } catch (IOException | RuntimeException e9) {
                                    e = e9;
                                    th2 = e;
                                    ixzVar = r92;
                                    iykVar9 = r8;
                                    i3 = 2;
                                    iykVar8 = iykVar9;
                                    i2 = 11;
                                    iykVar3 = iykVar8;
                                    z = false;
                                    ixwVar2 = null;
                                    httpURLConnection = null;
                                    iykVar6 = iykVar3;
                                    i4 = i2;
                                    if (iyaVar.f()) {
                                    }
                                    z3 = false;
                                    iyh.j(httpURLConnection);
                                    if (iyaVar.k != -1) {
                                    }
                                    if (iykVar6.a() > j4) {
                                    }
                                    if (!z) {
                                    }
                                }
                            } catch (IOException | RuntimeException e10) {
                                e = e10;
                                file2 = file3;
                                r8 = iykVar;
                                r92 = a2;
                            }
                        } catch (ixu e11) {
                            e = e11;
                            k = true;
                            file2 = file3;
                            r8 = iykVar;
                            r9 = a2;
                        } catch (Throwable th12) {
                            th = th12;
                            file2 = file3;
                            a = iykVar;
                            th = th;
                            iykVar2 = a;
                            th3 = th;
                            ixwVar = null;
                            httpURLConnection = null;
                            iykVar4 = iykVar2;
                            z2 = false;
                            iykVar5 = iykVar4;
                            iyh.j(httpURLConnection);
                            if (iyaVar.k != -1) {
                            }
                            if (iykVar5.a() > j4) {
                            }
                            if (z2) {
                            }
                            throw th3;
                        }
                        if (r8 != -1) {
                            String substring = r5.substring(r8 + 1);
                            String[] split = r5.substring(5, r8).split(";");
                            boolean z6 = false;
                            for (int i20 = 1; i20 < split.length; i20++) {
                                try {
                                    String str3 = split[i20];
                                    if (str3.equals("base64")) {
                                        z6 = true;
                                    } else if (!str3.startsWith("charset=")) {
                                        Log.e(ixv.a, "Unknown data-URI option '" + str3 + "' in " + r5);
                                        throw new ixu(2);
                                    }
                                } catch (ixu e12) {
                                    z4 = true;
                                    file2 = file3;
                                    ixuVar = e12;
                                    a = iykVar;
                                    ixzVar2 = a2;
                                    i6 = ixuVar.a;
                                    if (i6 == 0) {
                                    }
                                }
                            }
                            if (z6) {
                                try {
                                    byte[] decode = Base64.decode(substring, 0);
                                    Log.i(ixv.a, "Successfully decoded data uri: ".concat(String.valueOf((Object) r5)));
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(decode);
                                    file2 = file3;
                                    i8 = 1;
                                    a = iykVar;
                                    iykVar.b(byteArrayInputStream, 0L, -1L);
                                    byteArrayInputStream.close();
                                    file2.toString();
                                    i9 = -1;
                                    if (iyaVar.k != i9) {
                                        r2.e();
                                    }
                                    try {
                                        if (a.a() > 0) {
                                            iyaVar.i = i8;
                                        }
                                    } catch (IOException e13) {
                                        IOException iOException2 = e13;
                                        String str4 = iyh.a;
                                        String str5 = "Maybe reset connectionAttempts failed, see exception: ";
                                        Log.w(str4, str5, iOException2);
                                        ixwVar3 = null;
                                        r2.m(file, str, ixxVar, ixwVar3, file2);
                                    }
                                    ixwVar3 = null;
                                    r2.m(file, str, ixxVar, ixwVar3, file2);
                                } catch (IllegalArgumentException unused) {
                                    Log.e(ixv.a, "Invalid base64 payload in data URI: ".concat(String.valueOf((Object) r5)));
                                    throw new ixu(4);
                                }
                            }
                            Log.e(ixv.a, "We only understand base64-encoded data URIs: ".concat(String.valueOf((Object) r5)));
                            throw new ixu(3);
                        }
                        Log.e(ixv.a, "Comma not found in data URI: ".concat(String.valueOf((Object) r5)));
                        throw new ixu(1);
                    }
                    r3 = 1;
                    i8 = 1;
                    i8 = 1;
                    file2 = file3;
                    a = iykVar;
                    ixzVar = a2;
                    try {
                    } catch (IOException | RuntimeException e14) {
                        e = e14;
                    }
                    if (g) {
                        try {
                            try {
                                File file4 = new File(URLDecoder.decode(r5, "UTF-8").replace("file:/", ""));
                                FileInputStream fileInputStream2 = new FileInputStream(file4);
                                try {
                                    long length = file4.length();
                                    i9 = -1;
                                    try {
                                        a.b(fileInputStream2, 0L, length);
                                        file2.toString();
                                        try {
                                            fileInputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                        if (iyaVar.k != i9) {
                                        }
                                        if (a.a() > 0) {
                                        }
                                        ixwVar3 = null;
                                    } catch (FileNotFoundException e15) {
                                        e = e15;
                                        fileNotFoundException = e;
                                        fileInputStream = fileInputStream2;
                                        try {
                                            throw new iyg(fileNotFoundException, 9);
                                        } catch (Throwable th13) {
                                            th4 = th13;
                                            if (fileInputStream != null) {
                                                try {
                                                    fileInputStream.close();
                                                } catch (IOException unused3) {
                                                }
                                            }
                                            throw th4;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        th4 = th;
                                        fileInputStream = fileInputStream2;
                                        if (fileInputStream != null) {
                                        }
                                        throw th4;
                                    }
                                } catch (FileNotFoundException e16) {
                                    e = e16;
                                } catch (Throwable th15) {
                                    th = th15;
                                }
                            } catch (FileNotFoundException e17) {
                                fileNotFoundException = e17;
                                fileInputStream = null;
                            } catch (Throwable th16) {
                                th4 = th16;
                                fileInputStream = null;
                            }
                        } catch (UnsupportedEncodingException | IllegalArgumentException unused4) {
                            i7 = -1;
                            ixwVar3 = new ixw(3, -1, a.aq(r5, "Badly encoded file url: "), null);
                            iykVar10 = a;
                        } catch (IOException | RuntimeException e18) {
                            e = e18;
                            th2 = e;
                            iykVar9 = a;
                            i3 = 2;
                            iykVar8 = iykVar9;
                            i2 = 11;
                            iykVar3 = iykVar8;
                            z = false;
                            ixwVar2 = null;
                            httpURLConnection = null;
                            iykVar6 = iykVar3;
                            i4 = i2;
                            if (iyaVar.f()) {
                            }
                            z3 = false;
                            iyh.j(httpURLConnection);
                            if (iyaVar.k != -1) {
                            }
                            if (iykVar6.a() > j4) {
                            }
                            if (!z) {
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            th = th;
                            iykVar2 = a;
                            th3 = th;
                            ixwVar = null;
                            httpURLConnection = null;
                            iykVar4 = iykVar2;
                            z2 = false;
                            iykVar5 = iykVar4;
                            iyh.j(httpURLConnection);
                            if (iyaVar.k != -1) {
                            }
                            if (iykVar5.a() > j4) {
                            }
                            if (z2) {
                            }
                            throw th3;
                        }
                        r2.m(file, str, ixxVar, ixwVar3, file2);
                    }
                    try {
                        b = r2.b(iyh.a(file, str), r5);
                        try {
                            for (String str6 : litVar.v()) {
                                try {
                                    Iterator it = ((lcu) litVar).b(str6).iterator();
                                    while (true) {
                                        httpURLConnection5 = it.hasNext();
                                        if (httpURLConnection5 != 0) {
                                            b.setRequestProperty(str6, (String) it.next());
                                        }
                                    }
                                } catch (IOException | RuntimeException e19) {
                                    th2 = e19;
                                    httpURLConnection3 = b;
                                    i3 = 2;
                                    i10 = 11;
                                    httpURLConnection = httpURLConnection3;
                                    i11 = i10;
                                    z = false;
                                    ixwVar2 = null;
                                    iykVar6 = a;
                                    i4 = i11;
                                    if (iyaVar.f()) {
                                    }
                                    z3 = false;
                                    iyh.j(httpURLConnection);
                                    if (iyaVar.k != -1) {
                                    }
                                    if (iykVar6.a() > j4) {
                                    }
                                    if (!z) {
                                    }
                                } catch (Throwable th18) {
                                    th5 = th18;
                                    httpURLConnection2 = b;
                                    th3 = th5;
                                    httpURLConnection = httpURLConnection2;
                                    ixwVar = null;
                                    iykVar4 = a;
                                    z2 = false;
                                    iykVar5 = iykVar4;
                                    iyh.j(httpURLConnection);
                                    if (iyaVar.k != -1) {
                                    }
                                    if (iykVar5.a() > j4) {
                                    }
                                    if (z2) {
                                    }
                                    throw th3;
                                }
                            }
                            a4 = a.a();
                            i12 = (a4 > 0L ? 1 : (a4 == 0L ? 0 : -1));
                            if (i12 > 0) {
                                try {
                                    try {
                                        b.setRequestProperty("Range", "bytes=" + a4 + "-");
                                    } catch (IOException | RuntimeException e20) {
                                        th2 = e20;
                                        j2 = a4;
                                        httpURLConnection5 = b;
                                        i3 = 2;
                                        int i21 = 11;
                                        httpURLConnection = httpURLConnection5;
                                        j4 = j2;
                                        i11 = i21;
                                        z = false;
                                        ixwVar2 = null;
                                        iykVar6 = a;
                                        i4 = i11;
                                        if (iyaVar.f()) {
                                        }
                                        z3 = false;
                                        iyh.j(httpURLConnection);
                                        if (iyaVar.k != -1) {
                                        }
                                        if (iykVar6.a() > j4) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                } catch (Throwable th19) {
                                    th6 = th19;
                                    j = a4;
                                    httpURLConnection4 = b;
                                    th3 = th6;
                                    httpURLConnection = httpURLConnection4;
                                    j4 = j;
                                    ixwVar = null;
                                    iykVar4 = a;
                                    z2 = false;
                                    iykVar5 = iykVar4;
                                    iyh.j(httpURLConnection);
                                    if (iyaVar.k != -1) {
                                    }
                                    if (iykVar5.a() > j4) {
                                    }
                                    if (z2) {
                                    }
                                    throw th3;
                                }
                            }
                            try {
                                r2.n(iyaVar.k);
                                b.connect();
                                iOException = null;
                            } catch (IOException e21) {
                                iOException = e21;
                            }
                            try {
                                try {
                                } catch (IOException | RuntimeException e22) {
                                    e = e22;
                                    j2 = a4;
                                    httpURLConnection5 = b;
                                    i3 = 2;
                                }
                            } catch (Throwable th20) {
                                th = th20;
                                j = a4;
                                httpURLConnection5 = b;
                            }
                        } catch (IOException | RuntimeException e23) {
                            httpURLConnection3 = b;
                            i3 = 2;
                            i10 = 11;
                            th2 = e23;
                        } catch (Throwable th21) {
                            httpURLConnection2 = b;
                            th5 = th21;
                        }
                    } catch (IOException | RuntimeException e24) {
                        e = e24;
                        i3 = 2;
                        i5 = 11;
                        iykVar7 = a;
                        th2 = e;
                        iykVar3 = iykVar7;
                        i2 = i5;
                        z = false;
                        ixwVar2 = null;
                        httpURLConnection = null;
                        iykVar6 = iykVar3;
                        i4 = i2;
                        if (iyaVar.f()) {
                        }
                        z3 = false;
                        iyh.j(httpURLConnection);
                        if (iyaVar.k != -1) {
                        }
                        if (iykVar6.a() > j4) {
                        }
                        if (!z) {
                        }
                    }
                    synchronized (r2) {
                        try {
                            if (iyaVar.f()) {
                                try {
                                    iyh.j(b);
                                    i16 = 2;
                                    try {
                                        ixw ixwVar5 = new ixw(2, -1, null, null);
                                        try {
                                            ixwVar3 = ixwVar5;
                                        } catch (Throwable th22) {
                                            th7 = th22;
                                            j3 = a4;
                                            httpURLConnection6 = b;
                                            i14 = 11;
                                            ixwVar4 = ixwVar5;
                                            i3 = 2;
                                            while (true) {
                                                try {
                                                    try {
                                                        break;
                                                    } catch (IOException | RuntimeException e25) {
                                                        th2 = e25;
                                                        ixwVar2 = ixwVar4;
                                                        httpURLConnection = httpURLConnection6;
                                                        j4 = j3;
                                                        z = false;
                                                        iykVar6 = a;
                                                        i4 = i14;
                                                    } catch (Throwable th23) {
                                                        th3 = th23;
                                                        ixwVar = ixwVar4;
                                                        httpURLConnection = httpURLConnection6;
                                                        j4 = j3;
                                                        iykVar4 = a;
                                                        z2 = false;
                                                        iykVar5 = iykVar4;
                                                        iyh.j(httpURLConnection);
                                                        if (iyaVar.k != -1) {
                                                        }
                                                        if (iykVar5.a() > j4) {
                                                        }
                                                        if (z2) {
                                                        }
                                                        throw th3;
                                                    }
                                                } catch (Throwable th24) {
                                                    th7 = th24;
                                                }
                                            }
                                            throw th7;
                                        }
                                    } catch (Throwable th25) {
                                        th = th25;
                                        th7 = th;
                                        j3 = a4;
                                        httpURLConnection6 = b;
                                        i3 = i16;
                                        i15 = 11;
                                        ixwVar4 = null;
                                        i14 = i15;
                                        while (true) {
                                            break;
                                            break;
                                        }
                                        throw th7;
                                    }
                                } catch (Throwable th26) {
                                    th = th26;
                                    i16 = 2;
                                }
                            } else {
                                try {
                                    try {
                                    } catch (IOException | RuntimeException e26) {
                                        th2 = e26;
                                        j2 = a4;
                                        httpURLConnection5 = b;
                                        i3 = 2;
                                        int i212 = 11;
                                        httpURLConnection = httpURLConnection5;
                                        j4 = j2;
                                        i11 = i212;
                                        z = false;
                                        ixwVar2 = null;
                                        iykVar6 = a;
                                        i4 = i11;
                                        if (iyaVar.f()) {
                                        }
                                        z3 = false;
                                        iyh.j(httpURLConnection);
                                        if (iyaVar.k != -1) {
                                        }
                                        if (iykVar6.a() > j4) {
                                        }
                                        if (!z) {
                                        }
                                    }
                                    if (iOException != null) {
                                        if (iOException instanceof iyf) {
                                            ixwVar3 = new ixw(3, -1, iOException.getMessage(), null);
                                        } else if (i < r2.c.a) {
                                            iyh.j(b);
                                            if (iyaVar.k != -1) {
                                                r2.e();
                                            }
                                            try {
                                                if (a.a() > a4) {
                                                    iyaVar.i = 1;
                                                }
                                            } catch (IOException e27) {
                                                Log.w(iyh.a, "Maybe reset connectionAttempts failed, see exception: ", e27);
                                            }
                                            r2.i(iyaVar);
                                            return;
                                        } else {
                                            throw new iyg(iOException, 5);
                                        }
                                    } else {
                                        try {
                                            responseCode = b.getResponseCode();
                                        } catch (IOException | RuntimeException e28) {
                                            e = e28;
                                            j2 = a4;
                                            httpURLConnection5 = b;
                                            i3 = 2;
                                        }
                                        try {
                                            if (responseCode >= 200) {
                                                i13 = 300;
                                                i13 = 300;
                                                if (responseCode < 300) {
                                                    try {
                                                        if (b.getResponseCode() == 206) {
                                                            i17 = 1;
                                                        } else {
                                                            i17 = 0;
                                                        }
                                                        if (i17 != 0 && i12 == 0) {
                                                            i13 = "Got partial HTTP response, but no existing bytes";
                                                            Log.e(iyh.a, "Got partial HTTP response, but no existing bytes");
                                                        }
                                                        if (i12 > 0) {
                                                            if (i17 != 0) {
                                                                file2.getName();
                                                            } else {
                                                                file2.getName();
                                                            }
                                                        }
                                                        headerField = b.getHeaderField("Transfer-Encoding");
                                                    } catch (IOException | RuntimeException e29) {
                                                        e = e29;
                                                        j2 = a4;
                                                        httpURLConnection5 = b;
                                                        i17 = 2;
                                                    }
                                                    try {
                                                        try {
                                                            if ((headerField == null || headerField.equals("identity")) && (headerField2 = b.getHeaderField("Content-Length")) != null) {
                                                                try {
                                                                    parseLong = Long.parseLong(headerField2);
                                                                } catch (NumberFormatException unused5) {
                                                                    Log.e(iyh.a, a.aq(headerField2, "Unparseable Content-Length: "));
                                                                }
                                                                inputStream = b.getInputStream();
                                                                if (1 == i17) {
                                                                    j4 = a4;
                                                                }
                                                                j2 = a4;
                                                                httpURLConnection5 = b;
                                                                i17 = 2;
                                                                a.b(inputStream, j4, parseLong);
                                                                inputStream.close();
                                                                iyh.j(httpURLConnection5);
                                                                if (iyaVar.k != -1) {
                                                                    r2.e();
                                                                }
                                                                if (a.a() > j2) {
                                                                    iyaVar.i = 1;
                                                                }
                                                                ixwVar3 = null;
                                                                r2.m(file, str, ixxVar, ixwVar3, file2);
                                                            }
                                                            a.b(inputStream, j4, parseLong);
                                                            inputStream.close();
                                                            iyh.j(httpURLConnection5);
                                                            if (iyaVar.k != -1) {
                                                            }
                                                            if (a.a() > j2) {
                                                            }
                                                            ixwVar3 = null;
                                                            r2.m(file, str, ixxVar, ixwVar3, file2);
                                                        } catch (IOException e30) {
                                                            i18 = 11;
                                                            i19 = 11;
                                                            try {
                                                                if (!(e30 instanceof iyg)) {
                                                                    if (e30 instanceof SocketTimeoutException) {
                                                                        try {
                                                                            throw new iyg(e30, 8);
                                                                        } catch (Throwable th27) {
                                                                            th8 = th27;
                                                                            z5 = true;
                                                                            try {
                                                                                try {
                                                                                    inputStream.close();
                                                                                    throw th8;
                                                                                } catch (IOException e31) {
                                                                                    if (!(e31 instanceof iyg)) {
                                                                                        throw new iyg(e31, i19 == 1 ? 1 : 0);
                                                                                    }
                                                                                    throw e31;
                                                                                }
                                                                            } catch (IOException | RuntimeException e32) {
                                                                                z = z5;
                                                                                httpURLConnection = httpURLConnection5;
                                                                                j4 = j2;
                                                                                ixwVar2 = null;
                                                                                th2 = e32;
                                                                                i3 = 2;
                                                                                iykVar6 = a;
                                                                                i4 = i19;
                                                                            } catch (Throwable th28) {
                                                                                th3 = th28;
                                                                                z2 = z5;
                                                                                httpURLConnection = httpURLConnection5;
                                                                                j4 = j2;
                                                                                ixwVar = null;
                                                                                iykVar5 = a;
                                                                                iyh.j(httpURLConnection);
                                                                                if (iyaVar.k != -1) {
                                                                                }
                                                                                if (iykVar5.a() > j4) {
                                                                                }
                                                                                if (z2) {
                                                                                }
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        throw new iyg(e30, 11);
                                                                    }
                                                                } else {
                                                                    throw e30;
                                                                }
                                                            } catch (Throwable th29) {
                                                                th = th29;
                                                                th8 = th;
                                                                z5 = false;
                                                                i19 = i18;
                                                                inputStream.close();
                                                                throw th8;
                                                            }
                                                        } catch (Throwable th30) {
                                                            th = th30;
                                                            i18 = 11;
                                                            th8 = th;
                                                            z5 = false;
                                                            i19 = i18;
                                                            inputStream.close();
                                                            throw th8;
                                                        }
                                                        inputStream = b.getInputStream();
                                                        if (1 == i17) {
                                                        }
                                                        j2 = a4;
                                                        httpURLConnection5 = b;
                                                        i17 = 2;
                                                    } catch (IOException e33) {
                                                        e = e33;
                                                        throw new iyg(e, 6);
                                                    } catch (ClassCastException e34) {
                                                        try {
                                                            throw e34;
                                                        } catch (IOException e35) {
                                                            e = e35;
                                                            throw new iyg(e, 6);
                                                        }
                                                    }
                                                    parseLong = -1;
                                                }
                                            }
                                            j2 = a4;
                                            httpURLConnection5 = b;
                                            i3 = 2;
                                            i13 = 11;
                                            Log.e(iyh.a, "Non-success http response code " + responseCode + " for: " + r5);
                                            if (responseCode == 416) {
                                                ixwVar3 = null;
                                            } else {
                                                ixwVar3 = new ixw(4, responseCode, null, null);
                                            }
                                            iyh.j(httpURLConnection5);
                                            if (iyaVar.k != -1) {
                                                r2.e();
                                            }
                                            if (a.a() > j2) {
                                                iyaVar.i = 1;
                                            }
                                            r2.m(file, str, ixxVar, ixwVar3, file2);
                                        } catch (Throwable th31) {
                                            th = th31;
                                            th6 = th;
                                            httpURLConnection4 = httpURLConnection5;
                                            th3 = th6;
                                            httpURLConnection = httpURLConnection4;
                                            j4 = j;
                                            ixwVar = null;
                                            iykVar4 = a;
                                            z2 = false;
                                            iykVar5 = iykVar4;
                                            iyh.j(httpURLConnection);
                                            if (iyaVar.k != -1) {
                                            }
                                            if (iykVar5.a() > j4) {
                                            }
                                            if (z2) {
                                            }
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th32) {
                                    th = th32;
                                    j3 = a4;
                                    httpURLConnection6 = b;
                                    i3 = 2;
                                    i15 = 11;
                                    th7 = th;
                                    ixwVar4 = null;
                                    i14 = i15;
                                    while (true) {
                                        break;
                                        break;
                                    }
                                    throw th7;
                                }
                            }
                            j2 = a4;
                            httpURLConnection5 = b;
                            iyh.j(httpURLConnection5);
                            if (iyaVar.k != -1) {
                            }
                            if (a.a() > j2) {
                            }
                            r2.m(file, str, ixxVar, ixwVar3, file2);
                        } catch (Throwable th33) {
                            th = th33;
                            j3 = a4;
                            httpURLConnection6 = b;
                            i3 = 2;
                        }
                    }
                    if (iyaVar.f()) {
                        ixwVar3 = new ixw(i3, -1, null, null);
                    } else if (!r2.k(ixzVar)) {
                        ixwVar3 = ixwVar2;
                        z3 = true;
                        iyh.j(httpURLConnection);
                        if (iyaVar.k != -1) {
                            r2.e();
                        }
                        if (iykVar6.a() > j4) {
                            iyaVar.i = 1;
                        }
                        if (!z) {
                            r2.i(iyaVar);
                            return;
                        }
                        if (z3) {
                            r2.f(iyaVar);
                            return;
                        }
                        r2.m(file, str, ixxVar, ixwVar3, file2);
                    } else {
                        Log.w(iyh.a, "Request failed for unknown reason, see exception: ", th2);
                        if (th2 instanceof iyg) {
                            iyg iygVar = (iyg) th2;
                            a3 = ixw.a(iygVar.a, iygVar);
                        } else {
                            int i22 = i4;
                            if (true != (th2 instanceof IOException)) {
                                i22 = 1;
                            }
                            a3 = ixw.a(i22, th2);
                        }
                        ixwVar3 = a3;
                    }
                    z3 = false;
                    iyh.j(httpURLConnection);
                    if (iyaVar.k != -1) {
                    }
                    if (iykVar6.a() > j4) {
                    }
                    if (!z) {
                    }
                } catch (Throwable th34) {
                    z2 = z;
                    ixwVar = ixwVar2;
                    th3 = th34;
                    iykVar5 = iykVar6;
                    iyh.j(httpURLConnection);
                    if (iyaVar.k != -1) {
                    }
                    if (iykVar5.a() > j4) {
                    }
                    if (z2) {
                    }
                    throw th3;
                }
                i3 = 2;
                iykVar8 = iykVar9;
                i2 = 11;
                iykVar3 = iykVar8;
                z = false;
                ixwVar2 = null;
                httpURLConnection = null;
                iykVar6 = iykVar3;
                i4 = i2;
            }
            if (iyaVar.k != i7) {
                r2.e();
            }
            if (iykVar10.a() > 0) {
                iyaVar.i = r3;
            }
            r2.m(file, str, ixxVar, ixwVar3, file2);
        } catch (Throwable th35) {
            file2 = file3;
            th = th35;
            iykVar2 = iykVar;
        }
    }

    public iyd(iyh iyhVar, iya iyaVar) {
        this.a = iyaVar;
        this.b = iyhVar;
    }
}
