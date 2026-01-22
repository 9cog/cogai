.class public final Lk6/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Lf7/k$c;


# instance fields
.field private e:Lf7/k;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "AES_GCM"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "AES/GCM/NoPadding"

    goto :goto_0

    :cond_0
    const-string v0, "CHACHA20_POLY1305_AEAD"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "ChaCha20/Poly1305/NoPadding"

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method private final b(Lf7/j;Lf7/k$d;)V
    .locals 12

    invoke-static {}, Ljava/security/Security;->getProviders()[Ljava/security/Provider;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    array-length v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, p1, v3

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v4}, Ljava/security/Provider;->getName()Ljava/lang/String;

    move-result-object v6

    const-string v7, "getName(...)"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "name"

    invoke-interface {v5, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, Ljava/security/Provider;->getInfo()Ljava/lang/String;

    move-result-object v6

    const-string v9, "getInfo(...)"

    invoke-static {v6, v9}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "info"

    invoke-interface {v5, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, Ljava/security/Provider;->getVersion()D

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    const-string v9, "version"

    invoke-interface {v5, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v7}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "className"

    invoke-interface {v5, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/security/Provider;->getServices()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/security/Provider$Service;

    const/4 v9, 0x2

    new-array v9, v9, [Lo7/j;

    invoke-virtual {v7}, Ljava/security/Provider$Service;->getType()Ljava/lang/String;

    move-result-object v10

    const-string v11, "type"

    invoke-static {v11, v10}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v10

    aput-object v10, v9, v2

    invoke-virtual {v7}, Ljava/security/Provider$Service;->getAlgorithm()Ljava/lang/String;

    move-result-object v7

    invoke-static {v8, v7}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v7

    const/4 v10, 0x1

    aput-object v7, v9, v10

    invoke-static {v9}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    const-string v4, "services"

    invoke-interface {v5, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_1
    invoke-interface {p2, v0}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private final c(Lf7/j;Lf7/k$d;)V
    .locals 1

    iget-object p1, p1, Lf7/j;->b:Ljava/lang/Object;

    const-string p2, "null cannot be cast to non-null type kotlin.String"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    const/4 p2, 0x0

    new-array v0, p2, [Ljava/lang/Class;

    invoke-virtual {p1, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p1

    new-array p2, p2, [Ljava/lang/Object;

    invoke-virtual {p1, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type java.security.Provider"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/security/Provider;

    invoke-static {p1}, Ljava/security/Security;->addProvider(Ljava/security/Provider;)I

    return-void
.end method

.method private final d(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 2

    const-string v0, "AES_GCM"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "CHACHA20_POLY1305_AEAD"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return-object v1
.end method

.method private final e(Lf7/j;Lf7/k$d;)V
    .locals 11

    const-string v0, ": "

    const-string v1, "Caught error when decrypting "

    const-string v2, "algo"

    invoke-virtual {p1, v2}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {p0, v2}, Lk6/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v2}, Lk6/a;->d(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v4

    const-string v5, "UNSUPPORTED_ALGORITHM"

    const/4 v6, 0x0

    if-eqz v3, :cond_3

    if-nez v4, :cond_0

    goto/16 :goto_4

    :cond_0
    :try_start_0
    invoke-static {v3}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v4

    const-string v7, "getInstance(...)"

    invoke-static {v4, v7}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_2

    const-string v5, "data"

    invoke-virtual {p1, v5}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v5, [B

    const-string v7, "key"

    invoke-virtual {p1, v7}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v7, [B

    const-string v8, "nonce"

    invoke-virtual {p1, v8}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v8, [B

    const-string v9, "aad"

    invoke-virtual {p1, v9}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, [B

    const-string v10, "mac"

    invoke-virtual {p1, v10}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    const-string v10, "AES_GCM"

    invoke-static {v2, v10}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, Ljavax/crypto/spec/GCMParameterSpec;

    const/16 v10, 0x80

    invoke-direct {v2, v10, v8}, Ljavax/crypto/spec/GCMParameterSpec;-><init>(I[B)V

    goto :goto_0

    :cond_1
    new-instance v2, Ljavax/crypto/spec/IvParameterSpec;

    invoke-direct {v2, v8}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    :goto_0
    const/4 v8, 0x2

    new-instance v10, Ljavax/crypto/spec/SecretKeySpec;

    invoke-direct {v10, v7, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    invoke-virtual {v4, v8, v10, v2}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    if-eqz v9, :cond_2

    invoke-virtual {v4, v9}, Ljavax/crypto/Cipher;->updateAAD([B)V

    :cond_2
    invoke-virtual {v4, v5}, Ljavax/crypto/Cipher;->update([B)[B

    :try_start_1
    invoke-virtual {v4, p1}, Ljavax/crypto/Cipher;->doFinal([B)[B

    move-result-object p1

    const/4 v2, 0x1

    new-array v2, v2, [Lo7/j;

    const/4 v4, 0x0

    const-string v5, "clearText"

    invoke-static {v5, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v2, v4

    invoke-static {v2}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljavax/crypto/AEADBadTagException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljavax/crypto/BadPaddingException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CAUGHT_ERROR"

    goto :goto_1

    :catch_0
    move-exception p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "INCORRECT_PADDING"

    goto :goto_1

    :catch_1
    move-exception p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "INCORRECT_MAC"

    :goto_1
    invoke-interface {p2, v0, p1, v6}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_2
    return-void

    :catch_2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Your version of Android does not support "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2e

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_3
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v5, p1, v6}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_3
    :goto_4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "cryptography_flutter does not support algorithm "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " in Android."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3
.end method

.method private final f(Lf7/j;Lf7/k$d;)V
    .locals 4

    const-string v0, "curve"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, 0x33abe3

    const/4 v3, 0x0

    if-eq v1, v2, :cond_4

    const v2, 0x33afff

    if-eq v1, v2, :cond_2

    const v2, 0x33b6c4

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "p521"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "secp521r1"

    goto :goto_1

    :cond_2
    const-string v1, "p384"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const-string v0, "secp384r1"

    goto :goto_1

    :cond_4
    const-string v1, "p256"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :goto_0
    move-object v0, v3

    goto :goto_1

    :cond_5
    const-string v0, "prime256v1"

    :goto_1
    if-nez v0, :cond_6

    const-string p1, "UNSUPPORTED_ALGORITHM"

    invoke-interface {p2, p1, v3, v3}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_6
    const-string v1, "androidProvider"

    invoke-virtual {p1, v1}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const-string v1, "EC"

    if-nez p1, :cond_7

    invoke-static {v1}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    move-result-object p1

    goto :goto_2

    :cond_7
    invoke-static {v1, p1}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    move-result-object p1

    :goto_2
    new-instance v1, Ljava/security/spec/ECGenParameterSpec;

    invoke-direct {v1, v0}, Ljava/security/spec/ECGenParameterSpec;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/security/KeyPairGenerator;->initialize(Ljava/security/spec/AlgorithmParameterSpec;)V

    invoke-virtual {p1}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    move-result-object p1

    invoke-virtual {p1}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/security/interfaces/ECPrivateKey;

    invoke-virtual {p1}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    move-result-object p1

    const-string v1, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/security/interfaces/ECPublicKey;

    const/4 v1, 0x3

    new-array v1, v1, [Lo7/j;

    const/4 v2, 0x0

    invoke-interface {v0}, Ljava/security/interfaces/ECPrivateKey;->getS()Ljava/math/BigInteger;

    move-result-object v0

    invoke-virtual {v0}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object v0

    const-string v3, "d"

    invoke-static {v3, v0}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v0

    aput-object v0, v1, v2

    const/4 v0, 0x1

    invoke-interface {p1}, Ljava/security/interfaces/ECPublicKey;->getW()Ljava/security/spec/ECPoint;

    move-result-object v2

    invoke-virtual {v2}, Ljava/security/spec/ECPoint;->getAffineX()Ljava/math/BigInteger;

    move-result-object v2

    invoke-virtual {v2}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object v2

    const-string v3, "x"

    invoke-static {v3, v2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v2

    aput-object v2, v1, v0

    const/4 v0, 0x2

    invoke-interface {p1}, Ljava/security/interfaces/ECPublicKey;->getW()Ljava/security/spec/ECPoint;

    move-result-object p1

    invoke-virtual {p1}, Ljava/security/spec/ECPoint;->getAffineY()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p1

    const-string v2, "y"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v1, v0

    invoke-static {v1}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private final g(Lf7/j;Lf7/k$d;)V
    .locals 7

    const-string v0, "curve"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, 0x33abe3

    const/4 v3, 0x0

    if-eq v1, v2, :cond_4

    const v2, 0x33afff

    if-eq v1, v2, :cond_2

    const v2, 0x33b6c4

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "p521"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "secp521r1"

    goto :goto_1

    :cond_2
    const-string v1, "p384"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const-string v0, "secp384r1"

    goto :goto_1

    :cond_4
    const-string v1, "p256"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :goto_0
    move-object v0, v3

    goto :goto_1

    :cond_5
    const-string v0, "prime256v1"

    :goto_1
    if-nez v0, :cond_6

    const-string p1, "UNSUPPORTED_ALGORITHM"

    invoke-interface {p2, p1, v3, v3}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_6
    const-string v1, "localD"

    invoke-virtual {p1, v1}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v1, [B

    const-string v2, "localX"

    invoke-virtual {p1, v2}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v2, [B

    const-string v2, "localY"

    invoke-virtual {p1, v2}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v2, [B

    const-string v2, "androidProvider"

    invoke-virtual {p1, v2}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v3, "EC"

    if-nez v2, :cond_7

    invoke-static {v3}, Ljava/security/AlgorithmParameters;->getInstance(Ljava/lang/String;)Ljava/security/AlgorithmParameters;

    move-result-object v4

    goto :goto_2

    :cond_7
    invoke-static {v3, v2}, Ljava/security/AlgorithmParameters;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/AlgorithmParameters;

    move-result-object v4

    :goto_2
    new-instance v5, Ljava/security/spec/ECGenParameterSpec;

    invoke-direct {v5, v0}, Ljava/security/spec/ECGenParameterSpec;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Ljava/security/AlgorithmParameters;->init(Ljava/security/spec/AlgorithmParameterSpec;)V

    const-class v0, Ljava/security/spec/ECParameterSpec;

    invoke-virtual {v4, v0}, Ljava/security/AlgorithmParameters;->getParameterSpec(Ljava/lang/Class;)Ljava/security/spec/AlgorithmParameterSpec;

    move-result-object v0

    check-cast v0, Ljava/security/spec/ECParameterSpec;

    new-instance v4, Ljava/security/spec/ECPrivateKeySpec;

    new-instance v5, Ljava/math/BigInteger;

    invoke-direct {v5, v1}, Ljava/math/BigInteger;-><init>([B)V

    invoke-direct {v4, v5, v0}, Ljava/security/spec/ECPrivateKeySpec;-><init>(Ljava/math/BigInteger;Ljava/security/spec/ECParameterSpec;)V

    const-string v1, "remoteX"

    invoke-virtual {p1, v1}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v1, [B

    const-string v5, "remoteY"

    invoke-virtual {p1, v5}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast p1, [B

    new-instance v5, Ljava/security/spec/ECPoint;

    new-instance v6, Ljava/math/BigInteger;

    invoke-direct {v6, v1}, Ljava/math/BigInteger;-><init>([B)V

    new-instance v1, Ljava/math/BigInteger;

    invoke-direct {v1, p1}, Ljava/math/BigInteger;-><init>([B)V

    invoke-direct {v5, v6, v1}, Ljava/security/spec/ECPoint;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    new-instance p1, Ljava/security/spec/ECPublicKeySpec;

    invoke-direct {p1, v5, v0}, Ljava/security/spec/ECPublicKeySpec;-><init>(Ljava/security/spec/ECPoint;Ljava/security/spec/ECParameterSpec;)V

    if-nez v2, :cond_8

    invoke-static {v3}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v0

    goto :goto_3

    :cond_8
    invoke-static {v3, v2}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v0

    :goto_3
    invoke-virtual {v0, v4}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    move-result-object v1

    const-string v3, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/security/interfaces/ECPrivateKey;

    invoke-virtual {v0, p1}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/security/interfaces/ECPublicKey;

    const-string v0, "ECDH"

    if-nez v2, :cond_9

    invoke-static {v0}, Ljavax/crypto/KeyAgreement;->getInstance(Ljava/lang/String;)Ljavax/crypto/KeyAgreement;

    move-result-object v0

    goto :goto_4

    :cond_9
    invoke-static {v0, v2}, Ljavax/crypto/KeyAgreement;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljavax/crypto/KeyAgreement;

    move-result-object v0

    :goto_4
    invoke-virtual {v0, v1}, Ljavax/crypto/KeyAgreement;->init(Ljava/security/Key;)V

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Ljavax/crypto/KeyAgreement;->doPhase(Ljava/security/Key;Z)Ljava/security/Key;

    invoke-virtual {v0}, Ljavax/crypto/KeyAgreement;->generateSecret()[B

    move-result-object p1

    new-array v0, v1, [Lo7/j;

    const/4 v1, 0x0

    const-string v2, "bytes"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private final h(Lf7/j;Lf7/k$d;)V
    .locals 10

    const-string v0, "curve"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const-string v2, "p521"

    const-string v3, "p384"

    const-string v4, "p256"

    const v5, 0x33b6c4

    const v6, 0x33afff

    const v7, 0x33abe3

    const/4 v8, 0x0

    if-eq v1, v7, :cond_4

    if-eq v1, v6, :cond_2

    if-eq v1, v5, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "secp521r1"

    goto :goto_1

    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const-string v1, "secp384r1"

    goto :goto_1

    :cond_4
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    :goto_0
    move-object v1, v8

    goto :goto_1

    :cond_5
    const-string v1, "prime256v1"

    :goto_1
    if-nez v1, :cond_6

    const-string p1, "UNSUPPORTED_ALGORITHM"

    invoke-interface {p2, p1, v8, v8}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v9

    if-eq v9, v7, :cond_b

    if-eq v9, v6, :cond_9

    if-eq v9, v5, :cond_7

    goto :goto_2

    :cond_7
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_2

    :cond_8
    const-string v8, "SHA512withECDSA"

    goto :goto_2

    :cond_9
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto :goto_2

    :cond_a
    const-string v8, "SHA384withECDSA"

    goto :goto_2

    :cond_b
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_2

    :cond_c
    const-string v8, "SHA256withECDSA"

    :goto_2
    invoke-static {v8}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    const-string v0, "data"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, [B

    const-string v2, "d"

    invoke-virtual {p1, v2}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v2, [B

    const-string v3, "x"

    invoke-virtual {p1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v3, [B

    const-string v3, "y"

    invoke-virtual {p1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v3, [B

    const-string v3, "androidProvider"

    invoke-virtual {p1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const-string v3, "EC"

    if-nez p1, :cond_d

    invoke-static {v3}, Ljava/security/AlgorithmParameters;->getInstance(Ljava/lang/String;)Ljava/security/AlgorithmParameters;

    move-result-object v4

    goto :goto_3

    :cond_d
    invoke-static {v3, p1}, Ljava/security/AlgorithmParameters;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/AlgorithmParameters;

    move-result-object v4

    :goto_3
    new-instance v5, Ljava/security/spec/ECGenParameterSpec;

    invoke-direct {v5, v1}, Ljava/security/spec/ECGenParameterSpec;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Ljava/security/AlgorithmParameters;->init(Ljava/security/spec/AlgorithmParameterSpec;)V

    const-class v1, Ljava/security/spec/ECParameterSpec;

    invoke-virtual {v4, v1}, Ljava/security/AlgorithmParameters;->getParameterSpec(Ljava/lang/Class;)Ljava/security/spec/AlgorithmParameterSpec;

    move-result-object v1

    check-cast v1, Ljava/security/spec/ECParameterSpec;

    new-instance v4, Ljava/security/spec/ECPrivateKeySpec;

    new-instance v5, Ljava/math/BigInteger;

    invoke-direct {v5, v2}, Ljava/math/BigInteger;-><init>([B)V

    invoke-direct {v4, v5, v1}, Ljava/security/spec/ECPrivateKeySpec;-><init>(Ljava/math/BigInteger;Ljava/security/spec/ECParameterSpec;)V

    if-nez p1, :cond_e

    invoke-static {v3}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v1

    goto :goto_4

    :cond_e
    invoke-static {v3, p1}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v1

    :goto_4
    invoke-virtual {v1, v4}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/security/interfaces/ECPrivateKey;

    if-nez p1, :cond_f

    invoke-static {v8}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    move-result-object p1

    goto :goto_5

    :cond_f
    invoke-static {v8, p1}, Ljava/security/Signature;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/Signature;

    move-result-object p1

    :goto_5
    invoke-virtual {p1, v1}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;)V

    invoke-virtual {p1, v0}, Ljava/security/Signature;->update([B)V

    invoke-virtual {p1}, Ljava/security/Signature;->sign()[B

    move-result-object p1

    const/4 v0, 0x1

    new-array v0, v0, [Lo7/j;

    const/4 v1, 0x0

    const-string v2, "signature"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private final i(Lf7/j;Lf7/k$d;)V
    .locals 10

    const-string v0, "curve"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const-string v2, "p521"

    const-string v3, "p384"

    const-string v4, "p256"

    const v5, 0x33b6c4

    const v6, 0x33afff

    const v7, 0x33abe3

    const/4 v8, 0x0

    if-eq v1, v7, :cond_4

    if-eq v1, v6, :cond_2

    if-eq v1, v5, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "secp521r1"

    goto :goto_1

    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const-string v1, "secp384r1"

    goto :goto_1

    :cond_4
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    :goto_0
    move-object v1, v8

    goto :goto_1

    :cond_5
    const-string v1, "secp256r1"

    :goto_1
    if-nez v1, :cond_6

    const-string p1, "UNSUPPORTED_ALGORITHM"

    invoke-interface {p2, p1, v8, v8}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v9

    if-eq v9, v7, :cond_b

    if-eq v9, v6, :cond_9

    if-eq v9, v5, :cond_7

    goto :goto_2

    :cond_7
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_2

    :cond_8
    const-string v8, "SHA512withECDSA"

    goto :goto_2

    :cond_9
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto :goto_2

    :cond_a
    const-string v8, "SHA384withECDSA"

    goto :goto_2

    :cond_b
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_2

    :cond_c
    const-string v8, "SHA256withECDSA"

    :goto_2
    invoke-static {v8}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    const-string v0, "data"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, [B

    new-instance v2, Ljava/math/BigInteger;

    const-string v3, "x"

    invoke-virtual {p1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v3, [B

    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>([B)V

    new-instance v3, Ljava/math/BigInteger;

    const-string v4, "y"

    invoke-virtual {p1, v4}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v4, [B

    invoke-direct {v3, v4}, Ljava/math/BigInteger;-><init>([B)V

    const-string v4, "signature"

    invoke-virtual {p1, v4}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v4, [B

    const-string v5, "androidProvider"

    invoke-virtual {p1, v5}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const-string v5, "EC"

    if-nez p1, :cond_d

    invoke-static {v5}, Ljava/security/AlgorithmParameters;->getInstance(Ljava/lang/String;)Ljava/security/AlgorithmParameters;

    move-result-object v6

    goto :goto_3

    :cond_d
    invoke-static {v5, p1}, Ljava/security/AlgorithmParameters;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/AlgorithmParameters;

    move-result-object v6

    :goto_3
    new-instance v7, Ljava/security/spec/ECGenParameterSpec;

    invoke-direct {v7, v1}, Ljava/security/spec/ECGenParameterSpec;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v7}, Ljava/security/AlgorithmParameters;->init(Ljava/security/spec/AlgorithmParameterSpec;)V

    const-class v1, Ljava/security/spec/ECParameterSpec;

    invoke-virtual {v6, v1}, Ljava/security/AlgorithmParameters;->getParameterSpec(Ljava/lang/Class;)Ljava/security/spec/AlgorithmParameterSpec;

    move-result-object v1

    check-cast v1, Ljava/security/spec/ECParameterSpec;

    new-instance v6, Ljava/security/spec/ECPoint;

    invoke-direct {v6, v2, v3}, Ljava/security/spec/ECPoint;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;)V

    new-instance v2, Ljava/security/spec/ECPublicKeySpec;

    invoke-direct {v2, v6, v1}, Ljava/security/spec/ECPublicKeySpec;-><init>(Ljava/security/spec/ECPoint;Ljava/security/spec/ECParameterSpec;)V

    if-nez p1, :cond_e

    invoke-static {v5}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v1

    goto :goto_4

    :cond_e
    invoke-static {v5, p1}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyFactory;

    move-result-object v1

    :goto_4
    invoke-virtual {v1, v2}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/security/interfaces/ECPublicKey;

    if-nez p1, :cond_f

    invoke-static {v8}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    move-result-object p1

    goto :goto_5

    :cond_f
    invoke-static {v8, p1}, Ljava/security/Signature;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/Signature;

    move-result-object p1

    :goto_5
    invoke-virtual {p1, v1}, Ljava/security/Signature;->initVerify(Ljava/security/PublicKey;)V

    invoke-virtual {p1, v0}, Ljava/security/Signature;->update([B)V

    invoke-virtual {p1, v4}, Ljava/security/Signature;->verify([B)Z

    move-result p1

    const/4 v0, 0x1

    new-array v0, v0, [Lo7/j;

    const/4 v1, 0x0

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const-string v2, "result"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private final j(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string p1, "UNSUPPORTED_ALGORITHM"

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final k(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string p1, "UNSUPPORTED_ALGORITHM"

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final l(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string p1, "UNSUPPORTED_ALGORITHM"

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final m(Lf7/j;Lf7/k$d;)V
    .locals 9

    const-string v0, "algo"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {p0, v0}, Lk6/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0}, Lk6/a;->d(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x0

    const-string v4, "UNSUPPORTED_ALGORITHM"

    if-eqz v1, :cond_3

    if-nez v2, :cond_0

    goto/16 :goto_1

    :cond_0
    :try_start_0
    invoke-static {v1}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v5

    const-string v6, "getInstance(...)"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v3, "data"

    invoke-virtual {p1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v3, [B

    const-string v4, "key"

    invoke-virtual {p1, v4}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [B

    const-string v6, "nonce"

    invoke-virtual {p1, v6}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [B

    const-string v7, "aad"

    invoke-virtual {p1, v7}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [B

    const-string v8, "macAlgo"

    invoke-virtual {p1, v8}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const-string p1, "AES_GCM"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Ljavax/crypto/spec/GCMParameterSpec;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v0

    mul-int/lit8 v0, v0, 0x8

    invoke-direct {p1, v0, v6}, Ljavax/crypto/spec/GCMParameterSpec;-><init>(I[B)V

    goto :goto_0

    :cond_1
    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;

    invoke-direct {p1, v6}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    :goto_0
    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    invoke-direct {v0, v4, v1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    const/4 v1, 0x1

    invoke-virtual {v5, v1, v0, p1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    if-eqz v7, :cond_2

    invoke-virtual {v5, v7}, Ljavax/crypto/Cipher;->updateAAD([B)V

    :cond_2
    invoke-virtual {v5, v3}, Ljavax/crypto/Cipher;->doFinal([B)[B

    move-result-object p1

    array-length v0, p1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    const/4 v2, 0x0

    invoke-static {p1, v2, v0}, Lp7/f;->f([BII)[B

    move-result-object v3

    array-length v4, p1

    invoke-static {p1, v0, v4}, Lp7/f;->f([BII)[B

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Lo7/j;

    const-string v4, "cipherText"

    invoke-static {v4, v3}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v3

    aput-object v3, v0, v2

    const-string v2, "mac"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :catch_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Your version of Android does not support "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2e

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v4, p1, v3}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_3
    :goto_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "cryptography_flutter does not support algorithm "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " in Android."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v4, p1, v3}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final n(Lf7/j;Lf7/k$d;)V
    .locals 4

    const-string v0, "hash"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "SHA-1"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "HmacSHA1"

    goto :goto_1

    :sswitch_1
    const-string v1, "SHA-512"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "HmacSHA512"

    goto :goto_1

    :sswitch_2
    const-string v1, "SHA-384"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "HmacSHA384"

    goto :goto_1

    :sswitch_3
    const-string v1, "SHA-256"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const-string v0, "HmacSHA256"

    goto :goto_1

    :sswitch_4
    const-string v1, "SHA-224"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    const-string v0, "HmacSHA224"

    goto :goto_1

    :goto_0
    move-object v0, v2

    :goto_1
    if-nez v0, :cond_5

    const-string p1, "UNSUPPORTED_ALGORITHM"

    invoke-interface {p2, p1, v2, v2}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_5
    const-string v1, "key"

    invoke-virtual {p1, v1}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v1, [B

    const-string v2, "data"

    invoke-virtual {p1, v2}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast p1, [B

    invoke-static {v0}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    move-result-object v2

    new-instance v3, Ljavax/crypto/spec/SecretKeySpec;

    invoke-direct {v3, v1, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    invoke-virtual {v2, v3}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    invoke-virtual {v2, p1}, Ljavax/crypto/Mac;->doFinal([B)[B

    move-result-object p1

    const/4 v0, 0x1

    new-array v0, v0, [Lo7/j;

    const/4 v1, 0x0

    const-string v2, "mac"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5ad4aecd -> :sswitch_4
        -0x5ad4ae6e -> :sswitch_3
        -0x5ad4aa52 -> :sswitch_2
        -0x5ad4a3ab -> :sswitch_1
        0x4b35330 -> :sswitch_0
    .end sparse-switch
.end method

.method private final o(Lf7/j;Lf7/k$d;)V
    .locals 7

    const-string v0, "mac"

    invoke-virtual {p1, v0}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "HMAC-SHA512"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "PBKDF2WithHmacSHA512"

    goto :goto_1

    :sswitch_1
    const-string v1, "HMAC-SHA384"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "PBKDF2WithHmacSHA384"

    goto :goto_1

    :sswitch_2
    const-string v1, "HMAC-SHA256"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "PBKDF2WithHmacSHA256"

    goto :goto_1

    :sswitch_3
    const-string v1, "HMAC-SHA224"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const-string v0, "PBKDF2WithHmacSHA224"

    goto :goto_1

    :sswitch_4
    const-string v1, "HMAC-SHA1"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "PBKDF2WithHmacSHA1"

    goto :goto_1

    :cond_4
    :goto_0
    move-object v0, v2

    :goto_1
    const-string v1, "UNSUPPORTED_ALGORITHM"

    if-nez v0, :cond_5

    invoke-interface {p2, v1, v2, v2}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_5
    const-string v3, "bits"

    invoke-virtual {p1, v3}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "iterations"

    invoke-virtual {p1, v4}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    const-string v5, "password"

    invoke-virtual {p1, v5}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast v5, Ljava/lang/String;

    const-string v6, "nonce"

    invoke-virtual {p1, v6}, Lf7/j;->a(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    check-cast p1, [B

    :try_start_0
    invoke-static {v0}, Ljavax/crypto/SecretKeyFactory;->getInstance(Ljava/lang/String;)Ljavax/crypto/SecretKeyFactory;

    move-result-object v0

    const-string v6, "getInstance(...)"

    invoke-static {v0, v6}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v1, Ljavax/crypto/spec/PBEKeySpec;

    invoke-virtual {v5}, Ljava/lang/String;->toCharArray()[C

    move-result-object v2

    const-string v5, "this as java.lang.String).toCharArray()"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2, p1, v4, v3}, Ljavax/crypto/spec/PBEKeySpec;-><init>([C[BII)V

    invoke-virtual {v0, v1}, Ljavax/crypto/SecretKeyFactory;->generateSecret(Ljava/security/spec/KeySpec;)Ljavax/crypto/SecretKey;

    move-result-object p1

    const/4 v0, 0x1

    new-array v0, v0, [Lo7/j;

    const/4 v1, 0x0

    invoke-interface {p1}, Ljava/security/Key;->getEncoded()[B

    move-result-object p1

    const-string v2, "hash"

    invoke-static {v2, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->e([Lo7/j;)Ljava/util/HashMap;

    move-result-object p1

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void

    :catch_0
    invoke-interface {p2, v1, v2, v2}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x2a9b98b5 -> :sswitch_4
        0xde7ca8e -> :sswitch_3
        0xde7caed -> :sswitch_2
        0xde7cf09 -> :sswitch_1
        0xde7d5b0 -> :sswitch_0
    .end sparse-switch
.end method

.method private final p(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string p1, "UNSUPPORTED_ALGORITHM"

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final q(Lf7/j;Lf7/k$d;)V
    .locals 1

    const-string p1, "UNSUPPORTED_ALGORITHM"

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 2

    const-string v0, "flutterPluginBinding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lf7/k;

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object p1

    const-string v1, "cryptography_flutter"

    invoke-direct {v0, p1, v1}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Lk6/a;->e:Lf7/k;

    invoke-virtual {v0, p0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 1

    const-string v0, "binding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lk6/a;->e:Lf7/k;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p1, "channel"

    invoke-static {p1}, Lkotlin/jvm/internal/k;->o(Ljava/lang/String;)V

    move-object p1, v0

    :cond_0
    invoke-virtual {p1, v0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method public onMethodCall(Lf7/j;Lf7/k$d;)V
    .locals 2

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p1, Lf7/j;->a:Ljava/lang/String;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "Ecdh.sharedSecretKey"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_0

    :cond_0
    invoke-direct {p0, p1, p2}, Lk6/a;->g(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_1
    const-string v1, "decrypt"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_0

    :cond_1
    invoke-direct {p0, p1, p2}, Lk6/a;->e(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_2
    const-string v1, "Ecdsa.verify"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_0

    :cond_2
    invoke-direct {p0, p1, p2}, Lk6/a;->i(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_3
    const-string v1, "X25519.newKeyPair"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto/16 :goto_0

    :cond_3
    invoke-direct {p0, p1, p2}, Lk6/a;->p(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_4
    const-string v1, "Ecdsa.sign"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto/16 :goto_0

    :cond_4
    invoke-direct {p0, p1, p2}, Lk6/a;->h(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_5
    const-string v1, "androidCryptoProvidersAdd"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_0

    :cond_5
    invoke-direct {p0, p1, p2}, Lk6/a;->c(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_6
    const-string v1, "hmac"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto/16 :goto_0

    :cond_6
    invoke-direct {p0, p1, p2}, Lk6/a;->n(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_7
    const-string v1, "Ed25519.newKeyPair"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto/16 :goto_0

    :cond_7
    invoke-direct {p0, p1, p2}, Lk6/a;->j(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_8
    const-string v1, "androidCryptoProviders"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_0

    :cond_8
    invoke-direct {p0, p1, p2}, Lk6/a;->b(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_9
    const-string v1, "Ed25519.verify"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_0

    :cond_9
    invoke-direct {p0, p1, p2}, Lk6/a;->l(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_a
    const-string v1, "pbkdf2"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto :goto_0

    :cond_a
    invoke-direct {p0, p1, p2}, Lk6/a;->o(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_b
    const-string v1, "Ed25519.sign"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_0

    :cond_b
    invoke-direct {p0, p1, p2}, Lk6/a;->k(Lf7/j;Lf7/k$d;)V

    goto/16 :goto_1

    :sswitch_c
    const-string v1, "encrypt"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_0

    :cond_c
    invoke-direct {p0, p1, p2}, Lk6/a;->m(Lf7/j;Lf7/k$d;)V

    goto :goto_1

    :sswitch_d
    const-string v1, "X25519.sign"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_0

    :cond_d
    invoke-direct {p0, p1, p2}, Lk6/a;->q(Lf7/j;Lf7/k$d;)V

    goto :goto_1

    :sswitch_e
    const-string v1, "Ecdh.newKeyPair"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    goto :goto_0

    :cond_e
    invoke-direct {p0, p1, p2}, Lk6/a;->f(Lf7/j;Lf7/k$d;)V

    goto :goto_1

    :sswitch_f
    const-string v1, "Ecdsa.newKeyPair"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    :cond_f
    :goto_0
    invoke-interface {p2}, Lf7/k$d;->notImplemented()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unexpected error "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\nCause: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\nStack stace:\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lo7/a;->b(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    const-string v1, "CAUGHT_ERROR"

    invoke-interface {p2, v1, p1, v0}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x76189ded -> :sswitch_f
        -0x6fcf843b -> :sswitch_e
        -0x632d8677 -> :sswitch_d
        -0x5fcccd9b -> :sswitch_c
        -0x559392d0 -> :sswitch_b
        -0x3b4a1369 -> :sswitch_a
        -0x3a0ef8d4 -> :sswitch_9
        -0x317cd98e -> :sswitch_8
        -0x4ee0ab4 -> :sswitch_7
        0x30ebe7 -> :sswitch_6
        0x1017eccf -> :sswitch_5
        0x2de8bb37 -> :sswitch_4
        0x37c99ae5 -> :sswitch_3
        0x5b91ef73 -> :sswitch_2
        0x5bf1598d -> :sswitch_1
        0x706aa67e -> :sswitch_0
    .end sparse-switch
.end method
