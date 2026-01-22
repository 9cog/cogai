package defpackage;
/* compiled from: PG */
/* renamed from: gen  reason: default package */
/* loaded from: classes.dex */
public final class gen implements edk {
    public static final gen a = new gen();

    @Override // defpackage.edk
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        gcw a2;
        doz dozVar = (doz) obj;
        nfi nfiVar = (nfi) obj2;
        gel gelVar = new gel();
        gelVar.m("");
        gelVar.j(false);
        gelVar.b(true);
        gelVar.g(false);
        gelVar.a(true);
        gelVar.l(gcw.a);
        gelVar.i(false);
        gelVar.e(false);
        gelVar.c(false);
        gelVar.d(false);
        gelVar.f(false);
        gelVar.h(false);
        gelVar.k(false);
        gelVar.j(nfiVar.m);
        gelVar.m(nfiVar.q);
        gelVar.a(nfiVar.b);
        gelVar.b(nfiVar.a);
        gelVar.g(nfiVar.g);
        boolean z = nfiVar.o;
        gcv a3 = gcw.a();
        a3.d(nfiVar.p);
        if (z) {
            a3.c(true);
            a2 = a3.a();
        } else {
            a3.b(nfiVar.k);
            a2 = a3.a();
        }
        gelVar.l(a2);
        gelVar.i(nfiVar.l);
        gelVar.e(nfiVar.e);
        gelVar.c(nfiVar.c);
        gelVar.d(nfiVar.d);
        gelVar.f(true);
        gelVar.h(nfiVar.h);
        gelVar.k(nfiVar.n);
        if (gelVar.n == 2047 && gelVar.b != null && gelVar.f != null) {
            return new gek(gelVar.a, gelVar.b, gelVar.c, gelVar.d, gelVar.e, gelVar.f, gelVar.g, gelVar.h, gelVar.i, gelVar.j, gelVar.k, gelVar.l, gelVar.m);
        }
        StringBuilder sb = new StringBuilder();
        if ((gelVar.n & 1) == 0) {
            sb.append(" enableScreenshotNotificationSmartActions");
        }
        if (gelVar.b == null) {
            sb.append(" screenshotBoardingPassTsaPrecheckUrl");
        }
        if ((gelVar.n & 2) == 0) {
            sb.append(" canUseGPayToSaveBoardingPass");
        }
        if ((gelVar.n & 4) == 0) {
            sb.append(" canUseGmsCoreToSaveBoardingPass");
        }
        if ((gelVar.n & 8) == 0) {
            sb.append(" enableInWorkProfile");
        }
        if (gelVar.f == null) {
            sb.append(" lensScreenshotFeatures");
        }
        if ((gelVar.n & 16) == 0) {
            sb.append(" enableQuickShareSmartAction");
        }
        if ((gelVar.n & 32) == 0) {
            sb.append(" enableCovidCardAction");
        }
        if ((gelVar.n & 64) == 0) {
            sb.append(" enableAddToWalletTitle");
        }
        if ((gelVar.n & 128) == 0) {
            sb.append(" enableBarhopperLateLoading");
        }
        if ((gelVar.n & 256) == 0) {
            sb.append(" enableCovidCardInflateBuffer");
        }
        if ((gelVar.n & 512) == 0) {
            sb.append(" enableJwtPrivateKeyEarlyLoading");
        }
        if ((gelVar.n & 1024) == 0) {
            sb.append(" enableWalletableResourceIntent");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
