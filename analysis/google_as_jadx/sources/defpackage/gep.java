package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: gep  reason: default package */
/* loaded from: classes.dex */
public final class gep {
    private static final lph a = flx.a;
    private static final kru b;
    private static final Pattern c;
    private final Context d;
    private final hdy e;
    private final mar f;
    private PrivateKey g;

    static {
        kru kruVar = new kru();
        kruVar.algorithm = "RS256";
        kruVar.type = "JWT";
        b = kruVar;
        c = Pattern.compile("^0+");
    }

    public gep(Context context, hdy hdyVar, mar marVar) {
        this.d = context;
        this.e = hdyVar;
        this.f = marVar;
        if (((gem) hdyVar.f()).i) {
            marVar.execute(new Runnable() { // from class: geo
                @Override // java.lang.Runnable
                public final void run() {
                    gep.this.b();
                }
            });
            if (this.g == null) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/screenshot/gpay/GPayIntent", "<init>", 354, "GPayIntent.java")).s("Successfully loaded private keys.");
            }
        }
    }

    private static String c(String str) {
        return c.matcher(str).replaceFirst("");
    }

    private final synchronized void d() {
        if (this.g == null) {
            Context context = this.d;
            KeyStore keyStore = KeyStore.getInstance("PKCS12");
            InputStream open = context.getAssets().open("gpap-flights-0d5cb188abd7.p12");
            keyStore.load(open, "notasecret".toCharArray());
            open.close();
            this.g = (PrivateKey) keyStore.getKey("privatekey", "notasecret".toCharArray());
        }
    }

    private static String e(mgw mgwVar, mlx mlxVar, LocalDate localDate) {
        String str;
        String str2 = "";
        if ((mlxVar.b & 32) == 0) {
            str = "";
        } else {
            str = gbr.d(mgwVar, mlxVar, localDate).toString();
        }
        mlw mlwVar = mgwVar.c;
        if (mlwVar == null) {
            mlwVar = mlw.a;
        }
        if ((mlwVar.b & 1) != 0) {
            mlw mlwVar2 = mgwVar.c;
            if (mlwVar2 == null) {
                mlwVar2 = mlw.a;
            }
            str2 = String.valueOf(mlwVar2.c.hashCode());
        }
        String str3 = mlxVar.f;
        String str4 = mlxVar.d;
        String str5 = mlxVar.e;
        String c2 = c(mlxVar.g);
        return "3375174582043162302." + str + str3 + str4 + str5 + c2 + str2;
    }

    public final synchronized Intent a(long j, mgw mgwVar) {
        String str;
        int A;
        mlx c2;
        LocalTime localTime;
        mlw mlwVar = mgwVar.c;
        if (mlwVar == null) {
            mlwVar = mlw.a;
        }
        String str2 = null;
        if (mlwVar.c.isEmpty()) {
            return null;
        }
        if (mgwVar.m) {
            return null;
        }
        mlx c3 = gbr.c(mgwVar);
        if (c3 == null || c3.c.isEmpty() || c3.d.isEmpty() || c3.e.isEmpty() || c3.f.isEmpty() || c(c3.g).isEmpty()) {
            return null;
        }
        try {
            LocalDate now = LocalDate.now(ZoneId.systemDefault());
            ktp ktpVar = new ktp();
            String str3 = c3.f;
            ktpVar.issuerName = str3;
            ktpVar.id = e(mgwVar, c3, now);
            ktpVar.reviewStatus = "underReview";
            ksx ksxVar = new ksx();
            ksxVar.airportIataCode = c3.d;
            ktpVar.origin = ksxVar;
            ksx ksxVar2 = new ksx();
            ksxVar2.airportIataCode = c3.e;
            ktpVar.destination = ksxVar2;
            ktq ktqVar = new ktq();
            ktqVar.flightNumber = c(c3.g);
            kto ktoVar = new kto();
            if (str3.length() == 2) {
                ktoVar.carrierIataCode = str3;
            } else {
                ktoVar.carrierIcaoCode = str3;
            }
            ktqVar.carrier = ktoVar;
            ktpVar.flightHeader = ktqVar;
            mlx c4 = gbr.c(mgwVar);
            if (c4 != null && (c4.b & 32) != 0) {
                LocalDate d = gbr.d(mgwVar, c4, now);
                int i = mgwVar.b;
                if ((i & 64) != 0) {
                    localTime = gbr.f(mgwVar);
                } else if ((i & 128) != 0) {
                    localTime = gbr.e(mgwVar);
                } else {
                    localTime = LocalTime.NOON;
                }
                str = gbr.g(d, localTime);
            } else {
                str = null;
            }
            if (str != null) {
                ktpVar.localScheduledDepartureDateTime = str;
            }
            if ((mgwVar.b & 128) != 0 && (c2 = gbr.c(mgwVar)) != null && (c2.b & 32) != 0) {
                LocalDate d2 = gbr.d(mgwVar, c2, now);
                LocalTime e = gbr.e(mgwVar);
                LocalTime f = gbr.f(mgwVar);
                if (f != null && e.getHour() == 23 && f.getHour() == 0) {
                    d2 = d2.minusDays(1L);
                }
                str2 = gbr.g(d2, e);
            }
            if (str2 != null) {
                ktpVar.localBoardingDateTime = str2;
            }
            ktr ktrVar = new ktr();
            String e2 = e(mgwVar, c3, LocalDate.now(ZoneId.systemDefault()));
            mlw mlwVar2 = mgwVar.c;
            if (mlwVar2 == null) {
                mlwVar2 = mlw.a;
            }
            ktrVar.id = e2 + "_" + mlwVar2.c.hashCode() + "_" + c(c3.j);
            ktrVar.classId = ktpVar.id;
            ktrVar.classReference = ktpVar;
            ktrVar.state = "active";
            ktb ktbVar = new ktb();
            ktbVar.type = mgwVar.d;
            ktbVar.value = mgwVar.e;
            ktrVar.barcode = ktbVar;
            ktd ktdVar = new ktd();
            ktdVar.seatNumber = c(c3.j);
            if ((mgwVar.b & 512) != 0) {
                ktdVar.boardingGroup = mgwVar.l;
            }
            ktrVar.boardingAndSeatingInfo = ktdVar;
            mlw mlwVar3 = mgwVar.c;
            if (mlwVar3 == null) {
                mlwVar3 = mlw.a;
            }
            ktrVar.passengerName = mlwVar3.c;
            kui kuiVar = new kui();
            kuiVar.confirmationCode = c3.c;
            ktrVar.reservationInfo = kuiVar;
            String str4 = ((gem) this.e.f()).b;
            if (!str4.isEmpty() && (A = a.A(mgwVar.k)) != 0 && A == 2) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/screenshot/gpay/GPayIntent", "createFlightObject", 327, "GPayIntent.java")).v("Setting TSA Precheck URL: %s", str4);
                kty ktyVar = new kty();
                ktyVar.uri = str4;
                ktw ktwVar = new ktw();
                ktwVar.sourceUri = ktyVar;
                ktrVar.securityProgramLogo = ktwVar;
            }
            d();
            PrivateKey privateKey = this.g;
            hgz.at(privateKey);
            krw krwVar = new krw();
            krwVar.f("flightObjects", lgq.m(ktrVar));
            krwVar.f("flightClasses", lgq.m(ktpVar));
            krw krwVar2 = new krw();
            krwVar2.issuer = "screenshot-intelligence@gpap-flights.iam.gserviceaccount.com";
            krwVar2.audience = "google";
            krwVar2.type = "savetogooglepay";
            krwVar2.issuedAtTimeSeconds = Long.valueOf(j / 1000);
            krwVar2.f("payload", krwVar);
            krwVar2.f("origins", lmc.a);
            String str5 = ksb.a(kjt.s(b)) + "." + ksb.a(kjt.s(krwVar2));
            int i2 = ksr.a;
            byte[] bytes = str5.getBytes(StandardCharsets.UTF_8);
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(bytes);
            String concat = "https://pay.google.com/gp/v/save/".concat(str5 + "." + ksb.a(signature.sign()));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setData(Uri.parse(concat));
            return intent;
        } catch (IOException | IllegalArgumentException | GeneralSecurityException e3) {
            throw new IllegalStateException("Failed to create boarding pass intent", e3);
        }
    }

    public final /* synthetic */ void b() {
        try {
            d();
        } catch (IOException | GeneralSecurityException e) {
            ((lpe) ((lpe) ((lpe) a.g()).i(e)).j("com/google/android/apps/miphone/aiai/screenshot/gpay/GPayIntent", "loadPrivateKeys", (char) 291, "GPayIntent.java")).s("Failed to load private keys");
        }
    }
}
