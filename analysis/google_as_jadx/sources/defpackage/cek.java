package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.nio.channels.DesugarChannels;
import j$.time.Duration;
import j$.util.Optional;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Map;
/* compiled from: PG */
/* renamed from: cek  reason: default package */
/* loaded from: classes.dex */
public final class cek implements cej {
    private static final lph b = flc.a;
    final cen a;
    private boolean c = false;
    private final Object d = new Object();
    private float[][] e;
    private FileInputStream f;
    private paq g;

    /* JADX WARN: Removed duplicated region for block: B:140:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x029b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0354 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cek(Map map) {
        int i;
        int i2;
        boolean z;
        mnz mnzVar;
        boolean z2;
        mnz mnzVar2;
        int i3;
        mnz mnzVar3;
        int i4;
        mnz mnzVar4;
        boolean z3;
        moo mooVar;
        mns createBuilder = cen.a.createBuilder();
        for (Map.Entry entry : ((lgy) map).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            float floatValue = ((Float) entry.getValue()).floatValue();
            switch (intValue) {
                case 0:
                    i = 3;
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case Barcode.PRODUCT /* 5 */:
                case Barcode.TEXT /* 7 */:
                case Barcode.WIFI /* 9 */:
                case Barcode.DRIVER_LICENSE /* 12 */:
                case 17:
                case 20:
                case 23:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 78:
                case 83:
                case 85:
                case 87:
                case 90:
                case 92:
                case 93:
                case 94:
                default:
                    throw new IllegalArgumentException(a.ak(intValue, "Unsupported index: "));
                case Barcode.SMS /* 6 */:
                    i = 5;
                    break;
                case 8:
                    i = 36;
                    break;
                case Barcode.GEO /* 10 */:
                    i = 54;
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    i = 56;
                    break;
                case Barcode.BOARDING_PASS /* 13 */:
                    i = 13;
                    break;
                case 14:
                    i = 35;
                    break;
                case 15:
                    i = 52;
                    break;
                case 16:
                    i = 30;
                    break;
                case 18:
                    i = 22;
                    break;
                case 19:
                    i = 41;
                    break;
                case 21:
                case 75:
                    i = 15;
                    break;
                case 22:
                    i = 19;
                    break;
                case 24:
                    i = 51;
                    break;
                case 25:
                    i = 49;
                    break;
                case 26:
                    i = 38;
                    break;
                case 27:
                    i = 39;
                    break;
                case 28:
                    i = 14;
                    break;
                case 29:
                    i = 58;
                    break;
                case 30:
                    i = 10;
                    break;
                case 36:
                    i = 34;
                    break;
                case 37:
                    i = 29;
                    break;
                case 38:
                    i = 23;
                    break;
                case 39:
                    i = 24;
                    break;
                case 40:
                    i = 53;
                    break;
                case 41:
                    i = 8;
                    break;
                case 42:
                    i = 50;
                    break;
                case 43:
                    i = 43;
                    break;
                case 44:
                    i = 21;
                    break;
                case 45:
                    i = 33;
                    break;
                case 46:
                    i = 44;
                    break;
                case 47:
                    i = 18;
                    break;
                case 48:
                    i = 47;
                    break;
                case 49:
                    i = 40;
                    break;
                case 50:
                    i = 42;
                    break;
                case 51:
                    i = 31;
                    break;
                case 52:
                    i = 57;
                    break;
                case 53:
                    i = 9;
                    break;
                case 54:
                    i = 37;
                    break;
                case 73:
                    i = 55;
                    break;
                case 74:
                    i = 45;
                    break;
                case 76:
                    i = 27;
                    break;
                case 77:
                    i = 28;
                    break;
                case 79:
                    i = 12;
                    break;
                case 80:
                    i = 7;
                    break;
                case 81:
                    i = 20;
                    break;
                case 82:
                    i = 46;
                    break;
                case 84:
                    i = 25;
                    break;
                case 86:
                    i = 26;
                    break;
                case 88:
                    i = 32;
                    break;
                case 89:
                    i = 6;
                    break;
                case 91:
                    i = 48;
                    break;
                case 95:
                    i = 17;
                    break;
                case 96:
                    i = 11;
                    break;
                case 97:
                    i = 4;
                    break;
            }
            mns createBuilder2 = cel.a.createBuilder();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar5 = createBuilder2.b;
            cel celVar = (cel) mnzVar5;
            int i5 = i - 2;
            celVar.d = i5;
            celVar.b |= 2;
            if (!mnzVar5.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar6 = createBuilder2.b;
            cel celVar2 = (cel) mnzVar6;
            celVar2.b |= 1;
            celVar2.c = intValue;
            if (!mnzVar6.isMutable()) {
                createBuilder2.o();
            }
            cel celVar3 = (cel) createBuilder2.b;
            celVar3.b |= 4;
            celVar3.e = floatValue;
            switch (i5) {
                case 1:
                case 26:
                    i2 = 3;
                    break;
                case 2:
                case 15:
                    i2 = 4;
                    break;
                case 3:
                    i2 = 6;
                    break;
                case 4:
                    i2 = 48;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    i2 = 42;
                    break;
                case Barcode.SMS /* 6 */:
                    i2 = 26;
                    break;
                case Barcode.TEXT /* 7 */:
                case Barcode.BOARDING_PASS /* 13 */:
                case 20:
                case 28:
                    i2 = 10;
                    break;
                case 8:
                    i2 = 20;
                    break;
                case Barcode.WIFI /* 9 */:
                    i2 = 5;
                    break;
                case Barcode.GEO /* 10 */:
                    i2 = 41;
                    break;
                case Barcode.CALENDAR_EVENT /* 11 */:
                case 33:
                case 34:
                case 54:
                    i2 = 7;
                    break;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    i2 = 18;
                    break;
                case 14:
                    i2 = 12;
                    break;
                case 16:
                    i2 = 32;
                    break;
                case 17:
                case 43:
                case 47:
                    i2 = 13;
                    break;
                case 18:
                    i2 = 43;
                    break;
                case 19:
                    i2 = 29;
                    break;
                case 21:
                    i2 = 23;
                    break;
                case 22:
                    i2 = 24;
                    break;
                case 23:
                    i2 = 45;
                    break;
                case 24:
                    i2 = 46;
                    break;
                case 25:
                    i2 = 40;
                    break;
                case 27:
                    i2 = 22;
                    break;
                case 29:
                    i2 = 36;
                    break;
                case 30:
                    i2 = 47;
                    break;
                case 31:
                    i2 = 30;
                    break;
                case 32:
                default:
                    i2 = 21;
                    break;
                case 35:
                    i2 = 38;
                    break;
                case 36:
                    i2 = 16;
                    break;
                case 37:
                    i2 = 17;
                    break;
                case 38:
                    i2 = 34;
                    break;
                case 39:
                    i2 = 11;
                    break;
                case 40:
                    i2 = 35;
                    break;
                case 41:
                    i2 = 28;
                    break;
                case 42:
                    i2 = 31;
                    break;
                case 44:
                    i2 = 44;
                    break;
                case 45:
                    i2 = 33;
                    break;
                case 46:
                    i2 = 49;
                    break;
                case 48:
                    i2 = 27;
                    break;
                case 49:
                    i2 = 14;
                    break;
                case 50:
                    i2 = 9;
                    break;
                case 51:
                    i2 = 25;
                    break;
                case 52:
                    i2 = 8;
                    break;
                case 53:
                    i2 = 39;
                    break;
                case 55:
                    i2 = 37;
                    break;
                case 56:
                    i2 = 19;
                    break;
            }
            mns createBuilder3 = cem.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mnz mnzVar7 = createBuilder3.b;
            cem cemVar = (cem) mnzVar7;
            int i6 = i2 - 2;
            cemVar.c = i6;
            cemVar.b |= 1;
            if (i6 != 2 && i6 != 3 && i6 != 5 && i6 != 7 && i6 != 23 && i6 != 26 && i6 != 39) {
                switch (i6) {
                    default:
                        switch (i6) {
                            case 45:
                            case 46:
                            case 47:
                                break;
                            default:
                                z = false;
                                break;
                        }
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        z = true;
                        break;
                }
                if (!mnzVar7.isMutable()) {
                    createBuilder3.o();
                }
                mnzVar = createBuilder3.b;
                cem cemVar2 = (cem) mnzVar;
                cemVar2.b |= 2;
                cemVar2.d = z;
                if (i6 != 19 && i6 != 20 && i6 != 23 && i6 != 45) {
                    switch (i6) {
                        case 15:
                        case 16:
                        case 17:
                            break;
                        default:
                            z2 = false;
                            break;
                    }
                    if (!mnzVar.isMutable()) {
                        createBuilder3.o();
                    }
                    mnzVar2 = createBuilder3.b;
                    cem cemVar3 = (cem) mnzVar2;
                    cemVar3.b |= 8;
                    cemVar3.f = z2;
                    if (i2 != 47) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (!mnzVar2.isMutable()) {
                        createBuilder3.o();
                    }
                    mnzVar3 = createBuilder3.b;
                    cem cemVar4 = (cem) mnzVar3;
                    cemVar4.b |= 4;
                    cemVar4.e = i3;
                    if (i6 == 2 && i6 != 3 && i6 != 5 && i6 != 8 && i6 != 11 && i6 != 21 && i6 != 30 && i6 != 45 && i6 != 14 && i6 != 15 && i6 != 27 && i6 != 28) {
                        i4 = 1;
                    } else {
                        i4 = 2;
                    }
                    if (!mnzVar3.isMutable()) {
                        createBuilder3.o();
                    }
                    mnzVar4 = createBuilder3.b;
                    cem cemVar5 = (cem) mnzVar4;
                    cemVar5.b |= 16;
                    cemVar5.g = i4;
                    if (i6 == 2 && i6 != 8 && i6 != 14 && i6 != 21 && i6 != 27 && i6 != 30) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!mnzVar4.isMutable()) {
                        createBuilder3.o();
                    }
                    cem cemVar6 = (cem) createBuilder3.b;
                    cemVar6.b |= 32;
                    cemVar6.h = z3;
                    cem cemVar7 = (cem) createBuilder3.m();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    cel celVar4 = (cel) createBuilder2.b;
                    cemVar7.getClass();
                    celVar4.f = cemVar7;
                    celVar4.b |= 8;
                    cel celVar5 = (cel) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    cen cenVar = (cen) createBuilder.b;
                    celVar5.getClass();
                    mooVar = cenVar.b;
                    if (mooVar.c()) {
                        cenVar.b = mnz.mutableCopy(mooVar);
                    }
                    cenVar.b.add(celVar5);
                }
                z2 = true;
                if (!mnzVar.isMutable()) {
                }
                mnzVar2 = createBuilder3.b;
                cem cemVar32 = (cem) mnzVar2;
                cemVar32.b |= 8;
                cemVar32.f = z2;
                if (i2 != 47) {
                }
                if (!mnzVar2.isMutable()) {
                }
                mnzVar3 = createBuilder3.b;
                cem cemVar42 = (cem) mnzVar3;
                cemVar42.b |= 4;
                cemVar42.e = i3;
                if (i6 == 2) {
                }
                i4 = 2;
                if (!mnzVar3.isMutable()) {
                }
                mnzVar4 = createBuilder3.b;
                cem cemVar52 = (cem) mnzVar4;
                cemVar52.b |= 16;
                cemVar52.g = i4;
                if (i6 == 2) {
                }
                z3 = true;
                if (!mnzVar4.isMutable()) {
                }
                cem cemVar62 = (cem) createBuilder3.b;
                cemVar62.b |= 32;
                cemVar62.h = z3;
                cem cemVar72 = (cem) createBuilder3.m();
                if (!createBuilder2.b.isMutable()) {
                }
                cel celVar42 = (cel) createBuilder2.b;
                cemVar72.getClass();
                celVar42.f = cemVar72;
                celVar42.b |= 8;
                cel celVar52 = (cel) createBuilder2.m();
                if (!createBuilder.b.isMutable()) {
                }
                cen cenVar2 = (cen) createBuilder.b;
                celVar52.getClass();
                mooVar = cenVar2.b;
                if (mooVar.c()) {
                }
                cenVar2.b.add(celVar52);
            }
            z = true;
            if (!mnzVar7.isMutable()) {
            }
            mnzVar = createBuilder3.b;
            cem cemVar22 = (cem) mnzVar;
            cemVar22.b |= 2;
            cemVar22.d = z;
            if (i6 != 19) {
                switch (i6) {
                }
                if (!mnzVar.isMutable()) {
                }
                mnzVar2 = createBuilder3.b;
                cem cemVar322 = (cem) mnzVar2;
                cemVar322.b |= 8;
                cemVar322.f = z2;
                if (i2 != 47) {
                }
                if (!mnzVar2.isMutable()) {
                }
                mnzVar3 = createBuilder3.b;
                cem cemVar422 = (cem) mnzVar3;
                cemVar422.b |= 4;
                cemVar422.e = i3;
                if (i6 == 2) {
                }
                i4 = 2;
                if (!mnzVar3.isMutable()) {
                }
                mnzVar4 = createBuilder3.b;
                cem cemVar522 = (cem) mnzVar4;
                cemVar522.b |= 16;
                cemVar522.g = i4;
                if (i6 == 2) {
                }
                z3 = true;
                if (!mnzVar4.isMutable()) {
                }
                cem cemVar622 = (cem) createBuilder3.b;
                cemVar622.b |= 32;
                cemVar622.h = z3;
                cem cemVar722 = (cem) createBuilder3.m();
                if (!createBuilder2.b.isMutable()) {
                }
                cel celVar422 = (cel) createBuilder2.b;
                cemVar722.getClass();
                celVar422.f = cemVar722;
                celVar422.b |= 8;
                cel celVar522 = (cel) createBuilder2.m();
                if (!createBuilder.b.isMutable()) {
                }
                cen cenVar22 = (cen) createBuilder.b;
                celVar522.getClass();
                mooVar = cenVar22.b;
                if (mooVar.c()) {
                }
                cenVar22.b.add(celVar522);
            }
            z2 = true;
            if (!mnzVar.isMutable()) {
            }
            mnzVar2 = createBuilder3.b;
            cem cemVar3222 = (cem) mnzVar2;
            cemVar3222.b |= 8;
            cemVar3222.f = z2;
            if (i2 != 47) {
            }
            if (!mnzVar2.isMutable()) {
            }
            mnzVar3 = createBuilder3.b;
            cem cemVar4222 = (cem) mnzVar3;
            cemVar4222.b |= 4;
            cemVar4222.e = i3;
            if (i6 == 2) {
            }
            i4 = 2;
            if (!mnzVar3.isMutable()) {
            }
            mnzVar4 = createBuilder3.b;
            cem cemVar5222 = (cem) mnzVar4;
            cemVar5222.b |= 16;
            cemVar5222.g = i4;
            if (i6 == 2) {
            }
            z3 = true;
            if (!mnzVar4.isMutable()) {
            }
            cem cemVar6222 = (cem) createBuilder3.b;
            cemVar6222.b |= 32;
            cemVar6222.h = z3;
            cem cemVar7222 = (cem) createBuilder3.m();
            if (!createBuilder2.b.isMutable()) {
            }
            cel celVar4222 = (cel) createBuilder2.b;
            cemVar7222.getClass();
            celVar4222.f = cemVar7222;
            celVar4222.b |= 8;
            cel celVar5222 = (cel) createBuilder2.m();
            if (!createBuilder.b.isMutable()) {
            }
            cen cenVar222 = (cen) createBuilder.b;
            celVar5222.getClass();
            mooVar = cenVar222.b;
            if (mooVar.c()) {
            }
            cenVar222.b.add(celVar5222);
        }
        this.a = (cen) createBuilder.m();
    }

    @Override // defpackage.cdm
    public final int a() {
        return 20960;
    }

    @Override // defpackage.cej
    public final cee b(byte[] bArr, Duration duration, Duration duration2) {
        int i;
        chz chzVar;
        float[] q = a.q(bArr);
        synchronized (this.d) {
            this.g.b(q, this.e);
        }
        float[] fArr = this.e[0];
        Optional p = a.p(bArr, this.c);
        ArrayList arrayList = new ArrayList();
        for (cel celVar : this.a.b) {
            float f = fArr[celVar.c];
            float f2 = celVar.e;
            int i2 = 1;
            if (f >= f2) {
                float f3 = f - f2;
                lpe lpeVar = (lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer", "convertToLabeledScores", 139, "VocalBurstSoundRecognizer.java");
                int p2 = wr.p(celVar.d);
                if (p2 == 0) {
                    p2 = 1;
                }
                Integer valueOf = Integer.valueOf(celVar.c);
                Float valueOf2 = Float.valueOf(fArr[celVar.c]);
                Float valueOf3 = Float.valueOf(f3);
                lpeVar.L("VocalBurstSoundRecognizer: label = %s, index = %s, score = %s, priorityScore = %s", wr.o(p2), valueOf, valueOf2, valueOf3);
                cem cemVar = celVar.f;
                if (cemVar == null) {
                    cemVar = cem.a;
                }
                int i3 = cemVar.g;
                int i4 = cemVar.e;
                boolean z = cemVar.f;
                boolean z2 = cemVar.h;
                boolean z3 = cemVar.d;
                cec cecVar = new cec(null);
                switch (cemVar.c) {
                    case 0:
                        i = 2;
                        break;
                    case 1:
                        i = 3;
                        break;
                    case 2:
                        i = 4;
                        break;
                    case 3:
                        i = 5;
                        break;
                    case 4:
                        i = 6;
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        i = 7;
                        break;
                    case Barcode.SMS /* 6 */:
                        i = 8;
                        break;
                    case Barcode.TEXT /* 7 */:
                        i = 9;
                        break;
                    case 8:
                        i = 10;
                        break;
                    case Barcode.WIFI /* 9 */:
                        i = 11;
                        break;
                    case Barcode.GEO /* 10 */:
                        i = 12;
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        i = 13;
                        break;
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        i = 14;
                        break;
                    case Barcode.BOARDING_PASS /* 13 */:
                        i = 15;
                        break;
                    case 14:
                        i = 16;
                        break;
                    case 15:
                        i = 17;
                        break;
                    case 16:
                        i = 18;
                        break;
                    case 17:
                        i = 19;
                        break;
                    case 18:
                        i = 20;
                        break;
                    case 19:
                        i = 21;
                        break;
                    case 20:
                        i = 22;
                        break;
                    case 21:
                        i = 23;
                        break;
                    case 22:
                        i = 24;
                        break;
                    case 23:
                        i = 25;
                        break;
                    case 24:
                        i = 26;
                        break;
                    case 25:
                        i = 27;
                        break;
                    case 26:
                        i = 28;
                        break;
                    case 27:
                        i = 29;
                        break;
                    case 28:
                        i = 30;
                        break;
                    case 29:
                        i = 31;
                        break;
                    case 30:
                        i = 32;
                        break;
                    case 31:
                        i = 33;
                        break;
                    case 32:
                        i = 34;
                        break;
                    case 33:
                        i = 35;
                        break;
                    case 34:
                        i = 36;
                        break;
                    case 35:
                        i = 37;
                        break;
                    case 36:
                        i = 38;
                        break;
                    case 37:
                        i = 39;
                        break;
                    case 38:
                        i = 40;
                        break;
                    case 39:
                        i = 41;
                        break;
                    case 40:
                        i = 42;
                        break;
                    case 41:
                        i = 43;
                        break;
                    case 42:
                        i = 44;
                        break;
                    case 43:
                        i = 45;
                        break;
                    case 44:
                        i = 46;
                        break;
                    case 45:
                        i = 47;
                        break;
                    case 46:
                        i = 48;
                        break;
                    case 47:
                        i = 49;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i != 0) {
                    i2 = i;
                }
                switch (i2 - 2) {
                    case 1:
                        chzVar = chz.SPEECH;
                        break;
                    case 2:
                        chzVar = chz.APPLAUSE;
                        break;
                    case 3:
                        chzVar = chz.CHEERING;
                        break;
                    case 4:
                        chzVar = chz.BABBLING;
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        chzVar = chz.SCREAMING;
                        break;
                    case Barcode.SMS /* 6 */:
                        chzVar = chz.WHOOP;
                        break;
                    case Barcode.TEXT /* 7 */:
                        chzVar = chz.WHISPERING;
                        break;
                    case 8:
                        chzVar = chz.LAUGHTER;
                        break;
                    case Barcode.WIFI /* 9 */:
                        chzVar = chz.SNICKER;
                        break;
                    case Barcode.GEO /* 10 */:
                        chzVar = chz.CHUCKLING;
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        chzVar = chz.CRY;
                        break;
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        chzVar = chz.WHIMPER;
                        break;
                    case Barcode.BOARDING_PASS /* 13 */:
                    default:
                        throw new IllegalArgumentException("Unsupported sound group type");
                    case 14:
                        chzVar = chz.SIGH;
                        break;
                    case 15:
                        chzVar = chz.SINGING;
                        break;
                    case 16:
                        chzVar = chz.CHOIR;
                        break;
                    case 17:
                        chzVar = chz.YODELING;
                        break;
                    case 18:
                        chzVar = chz.CHANT;
                        break;
                    case 19:
                        chzVar = chz.RAPPING;
                        break;
                    case 20:
                        chzVar = chz.HUMMING;
                        break;
                    case 21:
                        chzVar = chz.GROAN;
                        break;
                    case 22:
                        chzVar = chz.GRUNT;
                        break;
                    case 23:
                        chzVar = chz.WHISTLING;
                        break;
                    case 24:
                        chzVar = chz.BREATHING;
                        break;
                    case 25:
                        chzVar = chz.WHEEZE;
                        break;
                    case 26:
                        chzVar = chz.SNORING;
                        break;
                    case 27:
                        chzVar = chz.GASP;
                        break;
                    case 28:
                        chzVar = chz.PANT;
                        break;
                    case 29:
                        chzVar = chz.SNORT;
                        break;
                    case 30:
                        chzVar = chz.COUGH;
                        break;
                    case 31:
                        chzVar = chz.THROAT_CLEARING;
                        break;
                    case 32:
                        chzVar = chz.SNEEZE;
                        break;
                    case 33:
                        chzVar = chz.SNIFF;
                        break;
                    case 34:
                        chzVar = chz.MOAN;
                        break;
                    case 35:
                        chzVar = chz.YELP;
                        break;
                    case 36:
                        chzVar = chz.SHRIEK;
                        break;
                    case 37:
                        chzVar = chz.YAWN;
                        break;
                    case 38:
                        chzVar = chz.HUMAN_SOUNDS;
                        break;
                    case 39:
                        chzVar = chz.CHEWING;
                        break;
                    case 40:
                        chzVar = chz.BITING;
                        break;
                    case 41:
                        chzVar = chz.GARGLING;
                        break;
                    case 42:
                        chzVar = chz.STOMACH_RUMBLE;
                        break;
                    case 43:
                        chzVar = chz.HICCUP;
                        break;
                    case 44:
                        chzVar = chz.HUMAN_GROUP_ACTIONS;
                        break;
                    case 45:
                        chzVar = chz.MUSIC;
                        break;
                    case 46:
                        chzVar = chz.BELL;
                        break;
                    case 47:
                        chzVar = chz.VEHICLE;
                        break;
                }
                cecVar.g(chzVar);
                cecVar.i(fArr[celVar.c]);
                cecVar.k(duration);
                cecVar.b(duration2);
                cecVar.h(valueOf3);
                cecVar.j(Integer.valueOf(i3));
                cecVar.d(Integer.valueOf(i4));
                cecVar.f(Boolean.valueOf(z));
                cecVar.l(Boolean.valueOf(z2));
                cecVar.e(Boolean.valueOf(z3));
                arrayList.add(cecVar.a());
            } else if (f >= 0.01d) {
                lpe lpeVar2 = (lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer", "convertToLabeledScores", 166, "VocalBurstSoundRecognizer.java");
                int p3 = wr.p(celVar.d);
                if (p3 != 0) {
                    i2 = p3;
                }
                lpeVar2.L("VocalBurstSoundRecognizer: low confidence label = %s, index = %s, score = %s, threshold = %s", wr.o(i2), Integer.valueOf(celVar.c), Float.valueOf(fArr[celVar.c]), Float.valueOf(celVar.e));
            }
        }
        return cee.a(arrayList, p);
    }

    @Override // defpackage.cej
    public final synchronized void c(String str, boolean z) {
        FileInputStream fileInputStream = new FileInputStream(new File(new File(str, "vb_audio_set_640ms.tflite").getAbsolutePath()));
        this.f = fileInputStream;
        FileChannel convertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel());
        this.g = obr.bi(convertMaybeLegacyFileChannelFromLibrary.map(FileChannel.MapMode.READ_ONLY, 0L, convertMaybeLegacyFileChannelFromLibrary.size()), new pap());
        this.e = (float[][]) Array.newInstance(Float.TYPE, 1, 98);
        this.c = z;
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer", "initialize", 77, "VocalBurstSoundRecognizer.java")).s("VocalBurstSoundRecognizer initialized");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        synchronized (this.d) {
            paq paqVar = this.g;
            if (paqVar != null) {
                paqVar.close();
            }
        }
        try {
            FileInputStream fileInputStream = this.f;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/ecimpl/VocalBurstSoundRecognizer", "close", 'w', "VocalBurstSoundRecognizer.java")).s("Failed to close model input stream");
        }
    }

    @Override // defpackage.cej
    public final boolean d(String str) {
        return new File(str, "vb_audio_set_640ms.tflite").exists();
    }
}
