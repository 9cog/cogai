package k6;

import com.google.android.libraries.barhopper.RecognitionOptions;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import f7.j;
import f7.k;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import o7.b;
import o7.o;
import p7.e0;
import p7.i;
import x6.a;
/* loaded from: classes.dex */
public final class a implements x6.a, k.c {

    /* renamed from: e  reason: collision with root package name */
    private k f11214e;

    private final String a(String str) {
        if (kotlin.jvm.internal.k.a(str, "AES_GCM")) {
            return "AES/GCM/NoPadding";
        }
        if (kotlin.jvm.internal.k.a(str, "CHACHA20_POLY1305_AEAD")) {
            return "ChaCha20/Poly1305/NoPadding";
        }
        return null;
    }

    private final void b(j jVar, k.d dVar) {
        HashMap e10;
        Provider[] providers = Security.getProviders();
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.k.b(providers);
        for (Provider provider : providers) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String name = provider.getName();
            kotlin.jvm.internal.k.d(name, "getName(...)");
            linkedHashMap.put("name", name);
            String info = provider.getInfo();
            kotlin.jvm.internal.k.d(info, "getInfo(...)");
            linkedHashMap.put("info", info);
            linkedHashMap.put("version", Double.valueOf(provider.getVersion()));
            String name2 = provider.getClass().getName();
            kotlin.jvm.internal.k.d(name2, "getName(...)");
            linkedHashMap.put("className", name2);
            ArrayList arrayList2 = new ArrayList();
            for (Provider.Service service : provider.getServices()) {
                e10 = e0.e(o.a("type", service.getType()), o.a("name", service.getAlgorithm()));
                arrayList2.add(e10);
            }
            linkedHashMap.put("services", arrayList2);
            arrayList.add(linkedHashMap);
        }
        dVar.success(arrayList);
    }

    private final void c(j jVar, k.d dVar) {
        Object obj = jVar.f8864b;
        kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.String");
        Object newInstance = Class.forName((String) obj).getConstructor(new Class[0]).newInstance(new Object[0]);
        kotlin.jvm.internal.k.c(newInstance, "null cannot be cast to non-null type java.security.Provider");
        Security.addProvider((Provider) newInstance);
    }

    private final Integer d(String str) {
        return (kotlin.jvm.internal.k.a(str, "AES_GCM") || kotlin.jvm.internal.k.a(str, "CHACHA20_POLY1305_AEAD")) ? 16 : null;
    }

    private final void e(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2;
        HashMap e10;
        String str3 = (String) jVar.a("algo");
        String a10 = a(str3);
        Integer d10 = d(str3);
        if (a10 == null || d10 == null) {
            sb = new StringBuilder();
            sb.append("cryptography_flutter does not support algorithm ");
            sb.append(str3);
            sb.append(" in Android.");
        } else {
            try {
                Cipher cipher = Cipher.getInstance(a10);
                kotlin.jvm.internal.k.d(cipher, "getInstance(...)");
                Object a11 = jVar.a("data");
                kotlin.jvm.internal.k.b(a11);
                byte[] bArr = (byte[]) a11;
                Object a12 = jVar.a("key");
                kotlin.jvm.internal.k.b(a12);
                byte[] bArr2 = (byte[]) a12;
                Object a13 = jVar.a("nonce");
                kotlin.jvm.internal.k.b(a13);
                byte[] bArr3 = (byte[]) a13;
                byte[] bArr4 = (byte[]) jVar.a("aad");
                byte[] bArr5 = (byte[]) jVar.a("mac");
                cipher.init(2, new SecretKeySpec(bArr2, a10), kotlin.jvm.internal.k.a(str3, "AES_GCM") ? new GCMParameterSpec(RecognitionOptions.ITF, bArr3) : new IvParameterSpec(bArr3));
                if (bArr4 != null) {
                    cipher.updateAAD(bArr4);
                }
                cipher.update(bArr);
                try {
                    e10 = e0.e(o.a("clearText", cipher.doFinal(bArr5)));
                    dVar.success(e10);
                    return;
                } catch (AEADBadTagException e11) {
                    str = "Caught error when decrypting " + a10 + ": " + e11.getMessage();
                    str2 = "INCORRECT_MAC";
                    dVar.error(str2, str, null);
                    return;
                } catch (BadPaddingException e12) {
                    str = "Caught error when decrypting " + a10 + ": " + e12.getMessage();
                    str2 = "INCORRECT_PADDING";
                    dVar.error(str2, str, null);
                    return;
                } catch (Throwable th) {
                    str = "Caught error when decrypting " + a10 + ": " + th.getMessage();
                    str2 = "CAUGHT_ERROR";
                    dVar.error(str2, str, null);
                    return;
                }
            } catch (NoSuchAlgorithmException unused) {
                sb = new StringBuilder();
                sb.append("Your version of Android does not support ");
                sb.append(a10);
                sb.append('.');
            }
        }
        dVar.error("UNSUPPORTED_ALGORITHM", sb.toString(), null);
    }

    private final void f(j jVar, k.d dVar) {
        String str;
        HashMap e10;
        Object a10 = jVar.a("curve");
        kotlin.jvm.internal.k.b(a10);
        String str2 = (String) a10;
        int hashCode = str2.hashCode();
        if (hashCode == 3386339) {
            if (str2.equals("p256")) {
                str = "prime256v1";
            }
            str = null;
        } else if (hashCode != 3387391) {
            if (hashCode == 3389124 && str2.equals("p521")) {
                str = "secp521r1";
            }
            str = null;
        } else {
            if (str2.equals("p384")) {
                str = "secp384r1";
            }
            str = null;
        }
        if (str == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
            return;
        }
        String str3 = (String) jVar.a("androidProvider");
        KeyPairGenerator keyPairGenerator = str3 == null ? KeyPairGenerator.getInstance("EC") : KeyPairGenerator.getInstance("EC", str3);
        keyPairGenerator.initialize(new ECGenParameterSpec(str));
        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
        PrivateKey privateKey = generateKeyPair.getPrivate();
        kotlin.jvm.internal.k.c(privateKey, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
        PublicKey publicKey = generateKeyPair.getPublic();
        kotlin.jvm.internal.k.c(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        e10 = e0.e(o.a("d", ((ECPrivateKey) privateKey).getS().toByteArray()), o.a("x", eCPublicKey.getW().getAffineX().toByteArray()), o.a("y", eCPublicKey.getW().getAffineY().toByteArray()));
        dVar.success(e10);
    }

    private final void g(j jVar, k.d dVar) {
        String str;
        HashMap e10;
        Object a10 = jVar.a("curve");
        kotlin.jvm.internal.k.b(a10);
        String str2 = (String) a10;
        int hashCode = str2.hashCode();
        if (hashCode == 3386339) {
            if (str2.equals("p256")) {
                str = "prime256v1";
            }
            str = null;
        } else if (hashCode != 3387391) {
            if (hashCode == 3389124 && str2.equals("p521")) {
                str = "secp521r1";
            }
            str = null;
        } else {
            if (str2.equals("p384")) {
                str = "secp384r1";
            }
            str = null;
        }
        if (str == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
            return;
        }
        Object a11 = jVar.a("localD");
        kotlin.jvm.internal.k.b(a11);
        byte[] bArr = (byte[]) a11;
        Object a12 = jVar.a("localX");
        kotlin.jvm.internal.k.b(a12);
        byte[] bArr2 = (byte[]) a12;
        Object a13 = jVar.a("localY");
        kotlin.jvm.internal.k.b(a13);
        byte[] bArr3 = (byte[]) a13;
        String str3 = (String) jVar.a("androidProvider");
        AlgorithmParameters algorithmParameters = str3 == null ? AlgorithmParameters.getInstance("EC") : AlgorithmParameters.getInstance("EC", str3);
        algorithmParameters.init(new ECGenParameterSpec(str));
        ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
        ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec(new BigInteger(bArr), eCParameterSpec);
        Object a14 = jVar.a("remoteX");
        kotlin.jvm.internal.k.b(a14);
        Object a15 = jVar.a("remoteY");
        kotlin.jvm.internal.k.b(a15);
        ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(new ECPoint(new BigInteger((byte[]) a14), new BigInteger((byte[]) a15)), eCParameterSpec);
        KeyFactory keyFactory = str3 == null ? KeyFactory.getInstance("EC") : KeyFactory.getInstance("EC", str3);
        PrivateKey generatePrivate = keyFactory.generatePrivate(eCPrivateKeySpec);
        kotlin.jvm.internal.k.c(generatePrivate, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
        ECPrivateKey eCPrivateKey = (ECPrivateKey) generatePrivate;
        PublicKey generatePublic = keyFactory.generatePublic(eCPublicKeySpec);
        kotlin.jvm.internal.k.c(generatePublic, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECPublicKey eCPublicKey = (ECPublicKey) generatePublic;
        KeyAgreement keyAgreement = str3 == null ? KeyAgreement.getInstance("ECDH") : KeyAgreement.getInstance("ECDH", str3);
        keyAgreement.init(eCPrivateKey);
        keyAgreement.doPhase(eCPublicKey, true);
        e10 = e0.e(o.a("bytes", keyAgreement.generateSecret()));
        dVar.success(e10);
    }

    private final void h(j jVar, k.d dVar) {
        String str;
        HashMap e10;
        Object a10 = jVar.a("curve");
        kotlin.jvm.internal.k.b(a10);
        String str2 = (String) a10;
        int hashCode = str2.hashCode();
        String str3 = null;
        if (hashCode == 3386339) {
            if (str2.equals("p256")) {
                str = "prime256v1";
            }
            str = null;
        } else if (hashCode != 3387391) {
            if (hashCode == 3389124 && str2.equals("p521")) {
                str = "secp521r1";
            }
            str = null;
        } else {
            if (str2.equals("p384")) {
                str = "secp384r1";
            }
            str = null;
        }
        if (str == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
            return;
        }
        int hashCode2 = str2.hashCode();
        if (hashCode2 != 3386339) {
            if (hashCode2 != 3387391) {
                if (hashCode2 == 3389124 && str2.equals("p521")) {
                    str3 = "SHA512withECDSA";
                }
            } else if (str2.equals("p384")) {
                str3 = "SHA384withECDSA";
            }
        } else if (str2.equals("p256")) {
            str3 = "SHA256withECDSA";
        }
        kotlin.jvm.internal.k.b(str3);
        Object a11 = jVar.a("data");
        kotlin.jvm.internal.k.b(a11);
        byte[] bArr = (byte[]) a11;
        Object a12 = jVar.a("d");
        kotlin.jvm.internal.k.b(a12);
        byte[] bArr2 = (byte[]) a12;
        Object a13 = jVar.a("x");
        kotlin.jvm.internal.k.b(a13);
        byte[] bArr3 = (byte[]) a13;
        Object a14 = jVar.a("y");
        kotlin.jvm.internal.k.b(a14);
        byte[] bArr4 = (byte[]) a14;
        String str4 = (String) jVar.a("androidProvider");
        AlgorithmParameters algorithmParameters = str4 == null ? AlgorithmParameters.getInstance("EC") : AlgorithmParameters.getInstance("EC", str4);
        algorithmParameters.init(new ECGenParameterSpec(str));
        PrivateKey generatePrivate = (str4 == null ? KeyFactory.getInstance("EC") : KeyFactory.getInstance("EC", str4)).generatePrivate(new ECPrivateKeySpec(new BigInteger(bArr2), (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class)));
        kotlin.jvm.internal.k.c(generatePrivate, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
        ECPrivateKey eCPrivateKey = (ECPrivateKey) generatePrivate;
        Signature signature = str4 == null ? Signature.getInstance(str3) : Signature.getInstance(str3, str4);
        signature.initSign(eCPrivateKey);
        signature.update(bArr);
        e10 = e0.e(o.a("signature", signature.sign()));
        dVar.success(e10);
    }

    private final void i(j jVar, k.d dVar) {
        String str;
        HashMap e10;
        Object a10 = jVar.a("curve");
        kotlin.jvm.internal.k.b(a10);
        String str2 = (String) a10;
        int hashCode = str2.hashCode();
        String str3 = null;
        if (hashCode == 3386339) {
            if (str2.equals("p256")) {
                str = "secp256r1";
            }
            str = null;
        } else if (hashCode != 3387391) {
            if (hashCode == 3389124 && str2.equals("p521")) {
                str = "secp521r1";
            }
            str = null;
        } else {
            if (str2.equals("p384")) {
                str = "secp384r1";
            }
            str = null;
        }
        if (str == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
            return;
        }
        int hashCode2 = str2.hashCode();
        if (hashCode2 != 3386339) {
            if (hashCode2 != 3387391) {
                if (hashCode2 == 3389124 && str2.equals("p521")) {
                    str3 = "SHA512withECDSA";
                }
            } else if (str2.equals("p384")) {
                str3 = "SHA384withECDSA";
            }
        } else if (str2.equals("p256")) {
            str3 = "SHA256withECDSA";
        }
        kotlin.jvm.internal.k.b(str3);
        Object a11 = jVar.a("data");
        kotlin.jvm.internal.k.b(a11);
        byte[] bArr = (byte[]) a11;
        Object a12 = jVar.a("x");
        kotlin.jvm.internal.k.b(a12);
        BigInteger bigInteger = new BigInteger((byte[]) a12);
        Object a13 = jVar.a("y");
        kotlin.jvm.internal.k.b(a13);
        BigInteger bigInteger2 = new BigInteger((byte[]) a13);
        Object a14 = jVar.a("signature");
        kotlin.jvm.internal.k.b(a14);
        byte[] bArr2 = (byte[]) a14;
        String str4 = (String) jVar.a("androidProvider");
        AlgorithmParameters algorithmParameters = str4 == null ? AlgorithmParameters.getInstance("EC") : AlgorithmParameters.getInstance("EC", str4);
        algorithmParameters.init(new ECGenParameterSpec(str));
        PublicKey generatePublic = (str4 == null ? KeyFactory.getInstance("EC") : KeyFactory.getInstance("EC", str4)).generatePublic(new ECPublicKeySpec(new ECPoint(bigInteger, bigInteger2), (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class)));
        kotlin.jvm.internal.k.c(generatePublic, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECPublicKey eCPublicKey = (ECPublicKey) generatePublic;
        Signature signature = str4 == null ? Signature.getInstance(str3) : Signature.getInstance(str3, str4);
        signature.initVerify(eCPublicKey);
        signature.update(bArr);
        e10 = e0.e(o.a("result", Boolean.valueOf(signature.verify(bArr2))));
        dVar.success(e10);
    }

    private final void j(j jVar, k.d dVar) {
        dVar.error("UNSUPPORTED_ALGORITHM", null, null);
    }

    private final void k(j jVar, k.d dVar) {
        dVar.error("UNSUPPORTED_ALGORITHM", null, null);
    }

    private final void l(j jVar, k.d dVar) {
        dVar.error("UNSUPPORTED_ALGORITHM", null, null);
    }

    private final void m(j jVar, k.d dVar) {
        byte[] f10;
        byte[] f11;
        HashMap e10;
        String str = (String) jVar.a("algo");
        String a10 = a(str);
        Integer d10 = d(str);
        if (a10 == null || d10 == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", "cryptography_flutter does not support algorithm " + str + " in Android.", null);
            return;
        }
        try {
            Cipher cipher = Cipher.getInstance(a10);
            kotlin.jvm.internal.k.d(cipher, "getInstance(...)");
            Object a11 = jVar.a("data");
            kotlin.jvm.internal.k.b(a11);
            byte[] bArr = (byte[]) a11;
            byte[] bArr2 = (byte[]) jVar.a("key");
            byte[] bArr3 = (byte[]) jVar.a("nonce");
            byte[] bArr4 = (byte[]) jVar.a("aad");
            String str2 = (String) jVar.a("macAlgo");
            cipher.init(1, new SecretKeySpec(bArr2, a10), kotlin.jvm.internal.k.a(str, "AES_GCM") ? new GCMParameterSpec(d10.intValue() * 8, bArr3) : new IvParameterSpec(bArr3));
            if (bArr4 != null) {
                cipher.updateAAD(bArr4);
            }
            byte[] doFinal = cipher.doFinal(bArr);
            int length = doFinal.length - d10.intValue();
            kotlin.jvm.internal.k.b(doFinal);
            f10 = i.f(doFinal, 0, length);
            f11 = i.f(doFinal, length, doFinal.length);
            e10 = e0.e(o.a("cipherText", f10), o.a("mac", f11));
            dVar.success(e10);
        } catch (NoSuchAlgorithmException unused) {
            dVar.error("UNSUPPORTED_ALGORITHM", "Your version of Android does not support " + a10 + '.', null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void n(j jVar, k.d dVar) {
        String str;
        HashMap e10;
        Object a10 = jVar.a("hash");
        kotlin.jvm.internal.k.b(a10);
        String str2 = (String) a10;
        switch (str2.hashCode()) {
            case -1523887821:
                if (str2.equals("SHA-224")) {
                    str = "HmacSHA224";
                    break;
                }
                str = null;
                break;
            case -1523887726:
                if (str2.equals("SHA-256")) {
                    str = "HmacSHA256";
                    break;
                }
                str = null;
                break;
            case -1523886674:
                if (str2.equals("SHA-384")) {
                    str = "HmacSHA384";
                    break;
                }
                str = null;
                break;
            case -1523884971:
                if (str2.equals("SHA-512")) {
                    str = "HmacSHA512";
                    break;
                }
                str = null;
                break;
            case 78861104:
                if (str2.equals("SHA-1")) {
                    str = "HmacSHA1";
                    break;
                }
                str = null;
                break;
            default:
                str = null;
                break;
        }
        if (str == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
            return;
        }
        Object a11 = jVar.a("key");
        kotlin.jvm.internal.k.b(a11);
        Object a12 = jVar.a("data");
        kotlin.jvm.internal.k.b(a12);
        Mac mac = Mac.getInstance(str);
        mac.init(new SecretKeySpec((byte[]) a11, str));
        e10 = e0.e(o.a("mac", mac.doFinal((byte[]) a12)));
        dVar.success(e10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void o(j jVar, k.d dVar) {
        String str;
        HashMap e10;
        Object a10 = jVar.a("mac");
        kotlin.jvm.internal.k.b(a10);
        String str2 = (String) a10;
        switch (str2.hashCode()) {
            case -714840245:
                if (str2.equals("HMAC-SHA1")) {
                    str = "PBKDF2WithHmacSHA1";
                    break;
                }
                str = null;
                break;
            case 233294478:
                if (str2.equals("HMAC-SHA224")) {
                    str = "PBKDF2WithHmacSHA224";
                    break;
                }
                str = null;
                break;
            case 233294573:
                if (str2.equals("HMAC-SHA256")) {
                    str = "PBKDF2WithHmacSHA256";
                    break;
                }
                str = null;
                break;
            case 233295625:
                if (str2.equals("HMAC-SHA384")) {
                    str = "PBKDF2WithHmacSHA384";
                    break;
                }
                str = null;
                break;
            case 233297328:
                if (str2.equals("HMAC-SHA512")) {
                    str = "PBKDF2WithHmacSHA512";
                    break;
                }
                str = null;
                break;
            default:
                str = null;
                break;
        }
        if (str == null) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
            return;
        }
        Object a11 = jVar.a("bits");
        kotlin.jvm.internal.k.b(a11);
        int intValue = ((Number) a11).intValue();
        Object a12 = jVar.a("iterations");
        kotlin.jvm.internal.k.b(a12);
        int intValue2 = ((Number) a12).intValue();
        Object a13 = jVar.a(URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD);
        kotlin.jvm.internal.k.b(a13);
        String str3 = (String) a13;
        Object a14 = jVar.a("nonce");
        kotlin.jvm.internal.k.b(a14);
        byte[] bArr = (byte[]) a14;
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(str);
            kotlin.jvm.internal.k.d(secretKeyFactory, "getInstance(...)");
            char[] charArray = str3.toCharArray();
            kotlin.jvm.internal.k.d(charArray, "this as java.lang.String).toCharArray()");
            e10 = e0.e(o.a("hash", secretKeyFactory.generateSecret(new PBEKeySpec(charArray, bArr, intValue2, intValue)).getEncoded()));
            dVar.success(e10);
        } catch (NoSuchAlgorithmException unused) {
            dVar.error("UNSUPPORTED_ALGORITHM", null, null);
        }
    }

    private final void p(j jVar, k.d dVar) {
        dVar.error("UNSUPPORTED_ALGORITHM", null, null);
    }

    private final void q(j jVar, k.d dVar) {
        dVar.error("UNSUPPORTED_ALGORITHM", null, null);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b flutterPluginBinding) {
        kotlin.jvm.internal.k.e(flutterPluginBinding, "flutterPluginBinding");
        k kVar = new k(flutterPluginBinding.b(), "cryptography_flutter");
        this.f11214e = kVar;
        kVar.e(this);
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        k kVar = this.f11214e;
        if (kVar == null) {
            kotlin.jvm.internal.k.o("channel");
            kVar = null;
        }
        kVar.e(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f4, code lost:
        if (r0.equals("Ecdsa.newKeyPair") == false) goto L86;
     */
    @Override // f7.k.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(j call, k.d result) {
        String b10;
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        try {
            String str = call.f8863a;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1981324781:
                        break;
                    case -1875870779:
                        if (!str.equals("Ecdh.newKeyPair")) {
                            break;
                        }
                        f(call, result);
                        return;
                    case -1663927927:
                        if (!str.equals("X25519.sign")) {
                            break;
                        } else {
                            q(call, result);
                            return;
                        }
                    case -1607257499:
                        if (!str.equals("encrypt")) {
                            break;
                        } else {
                            m(call, result);
                            return;
                        }
                    case -1435734736:
                        if (!str.equals("Ed25519.sign")) {
                            break;
                        } else {
                            k(call, result);
                            return;
                        }
                    case -994710377:
                        if (!str.equals("pbkdf2")) {
                            break;
                        } else {
                            o(call, result);
                            return;
                        }
                    case -974059732:
                        if (!str.equals("Ed25519.verify")) {
                            break;
                        } else {
                            l(call, result);
                            return;
                        }
                    case -830265742:
                        if (!str.equals("androidCryptoProviders")) {
                            break;
                        } else {
                            b(call, result);
                            return;
                        }
                    case -82709172:
                        if (!str.equals("Ed25519.newKeyPair")) {
                            break;
                        } else {
                            j(call, result);
                            return;
                        }
                    case 3206119:
                        if (!str.equals("hmac")) {
                            break;
                        } else {
                            n(call, result);
                            return;
                        }
                    case 270003407:
                        if (!str.equals("androidCryptoProvidersAdd")) {
                            break;
                        } else {
                            c(call, result);
                            return;
                        }
                    case 770226999:
                        if (!str.equals("Ecdsa.sign")) {
                            break;
                        } else {
                            h(call, result);
                            return;
                        }
                    case 935959269:
                        if (!str.equals("X25519.newKeyPair")) {
                            break;
                        } else {
                            p(call, result);
                            return;
                        }
                    case 1536290675:
                        if (!str.equals("Ecdsa.verify")) {
                            break;
                        } else {
                            i(call, result);
                            return;
                        }
                    case 1542543757:
                        if (!str.equals("decrypt")) {
                            break;
                        } else {
                            e(call, result);
                            return;
                        }
                    case 1886037630:
                        if (!str.equals("Ecdh.sharedSecretKey")) {
                            break;
                        } else {
                            g(call, result);
                            return;
                        }
                }
            }
            result.notImplemented();
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected error ");
            sb.append(th);
            sb.append(": ");
            sb.append(th.getMessage());
            sb.append("\nCause: ");
            sb.append(th.getCause());
            sb.append("\nStack stace:\n");
            b10 = b.b(th);
            sb.append(b10);
            result.error("CAUGHT_ERROR", sb.toString(), null);
        }
    }
}
