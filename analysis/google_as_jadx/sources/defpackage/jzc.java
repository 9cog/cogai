package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
/* compiled from: PG */
/* renamed from: jzc  reason: default package */
/* loaded from: classes.dex */
public final class jzc {
    static {
        mns createBuilder = ncl.a.createBuilder();
        ncf ncfVar = ncf.a;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ncl nclVar = (ncl) createBuilder.b;
        ncfVar.getClass();
        nclVar.c = ncfVar;
        nclVar.b = 1;
        ncl nclVar2 = (ncl) createBuilder.m();
        mns createBuilder2 = ncl.a.createBuilder();
        ncj ncjVar = ncj.a;
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        ncl nclVar3 = (ncl) createBuilder2.b;
        ncjVar.getClass();
        nclVar3.c = ncjVar;
        nclVar3.b = 2;
        ncl nclVar4 = (ncl) createBuilder2.m();
        mns createBuilder3 = ncl.a.createBuilder();
        nck nckVar = nck.a;
        if (!createBuilder3.b.isMutable()) {
            createBuilder3.o();
        }
        ncl nclVar5 = (ncl) createBuilder3.b;
        nckVar.getClass();
        nclVar5.c = nckVar;
        nclVar5.b = 3;
        ncl nclVar6 = (ncl) createBuilder3.m();
    }

    public static String a(ncm ncmVar) {
        int i;
        String str;
        ncj ncjVar;
        nck nckVar;
        ncn ncnVar;
        nch nchVar;
        String str2;
        boolean z;
        int i2 = lgq.d;
        lgl lglVar = new lgl();
        for (ncl nclVar : ncmVar.b) {
            int i3 = nclVar.b;
            boolean z2 = false;
            switch (i3) {
                case 0:
                    i = 7;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 3;
                    break;
                case 4:
                    i = 4;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    i = 5;
                    break;
                case Barcode.SMS /* 6 */:
                    i = 6;
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                int i4 = i - 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    if (i4 == 5) {
                                        str = "defrag";
                                    } else {
                                        throw new IllegalArgumentException("No transform specified");
                                    }
                                } else {
                                    if (i3 == 5) {
                                        nchVar = (nch) nclVar.c;
                                    } else {
                                        nchVar = nch.a;
                                    }
                                    if (nchVar.c.size() > 0) {
                                        lgl lglVar2 = new lgl();
                                        for (ncg ncgVar : nchVar.c) {
                                            if (1 != (ncgVar.b & 1)) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            hgz.aa(z);
                                            if ((ncgVar.b & 2) != 0) {
                                                lglVar2.h(ncgVar.c + "=" + b(ncgVar.d));
                                            } else {
                                                lglVar2.h(ncgVar.c);
                                            }
                                        }
                                        str2 = "(" + new kze(",").c(lglVar2.f()) + ")";
                                    } else {
                                        str2 = "";
                                    }
                                    str = String.valueOf(nchVar.b).concat(str2);
                                }
                            } else {
                                if (i3 == 4) {
                                    ncnVar = (ncn) nclVar.c;
                                } else {
                                    ncnVar = ncn.a;
                                }
                                if (1 == (ncnVar.b & 1)) {
                                    z2 = true;
                                }
                                hgz.aa(z2);
                                str = "zip(target=" + b(ncnVar.c) + ")";
                            }
                        } else {
                            if (i3 == 3) {
                                nckVar = (nck) nclVar.c;
                            } else {
                                nckVar = nck.a;
                            }
                            if (nckVar.b == 1) {
                                str = "integrity(sha256=" + b((String) nckVar.c) + ")";
                            } else {
                                str = "integrity";
                            }
                        }
                    } else {
                        if (i3 == 2) {
                            ncjVar = (ncj) nclVar.c;
                        } else {
                            ncjVar = ncj.a;
                        }
                        int i5 = ncjVar.b;
                        if (i5 == 1) {
                            str = "encrypt(aes_gcm_key=" + b((String) ncjVar.c) + ")";
                        } else if (i5 == 2) {
                            str = "encrypt(aes_gcm_hkdf_key=" + b((String) ncjVar.c) + ")";
                        } else {
                            str = "encrypt";
                        }
                    }
                } else {
                    str = "compress";
                }
                lglVar.h(str);
            } else {
                throw null;
            }
        }
        return jyf.a(lglVar.f());
    }

    private static final String b(String str) {
        try {
            return URLEncoder.encode(str, jyb.a.displayName());
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }
}
