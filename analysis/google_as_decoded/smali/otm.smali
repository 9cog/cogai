.class public final Lotm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;


# instance fields
.field public final A:Lftc;

.field public final c:Lota;

.field public final d:Ljava/util/List;

.field public final e:Ljava/util/List;

.field public final f:Z

.field public final g:Losp;

.field public final h:Z

.field public final i:Losz;

.field public final j:Lotc;

.field public final k:Ljava/net/Proxy;

.field public final l:Ljava/net/ProxySelector;

.field public final m:Losp;

.field public final n:Ljavax/net/SocketFactory;

.field public final o:Ljavax/net/ssl/SSLSocketFactory;

.field public final p:Ljavax/net/ssl/X509TrustManager;

.field public final q:Ljava/util/List;

.field public final r:Ljava/util/List;

.field public final s:Ljavax/net/ssl/HostnameVerifier;

.field public final t:Loss;

.field public final u:Loxo;

.field public final v:I

.field public final w:I

.field public final x:I

.field public final y:Lpac;

.field public final z:Lftc;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [Lotn;

    .line 3
    .line 4
    sget-object v2, Lotn;->d:Lotn;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object v2, v1, v3

    .line 8
    .line 9
    sget-object v2, Lotn;->b:Lotn;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    aput-object v2, v1, v4

    .line 13
    .line 14
    invoke-static {v1}, Loty;->n([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sput-object v1, Lotm;->a:Ljava/util/List;

    .line 19
    .line 20
    new-array v0, v0, [Losw;

    .line 21
    .line 22
    sget-object v1, Losw;->a:Losw;

    .line 23
    .line 24
    aput-object v1, v0, v3

    .line 25
    .line 26
    sget-object v1, Losw;->b:Losw;

    .line 27
    .line 28
    aput-object v1, v0, v4

    .line 29
    .line 30
    invoke-static {v0}, Loty;->n([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lotm;->b:Ljava/util/List;

    .line 35
    .line 36
    return-void
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lotl;

    invoke-direct {v0}, Lotl;-><init>()V

    invoke-direct {p0, v0}, Lotm;-><init>(Lotl;)V

    return-void
.end method

.method public constructor <init>(Lotl;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lotl;->a:Lota;

    iput-object v0, p0, Lotm;->c:Lota;

    iget-object v0, p1, Lotl;->y:Lftc;

    iput-object v0, p0, Lotm;->A:Lftc;

    iget-object v0, p1, Lotl;->b:Ljava/util/List;

    invoke-static {v0}, Loty;->o(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lotm;->d:Ljava/util/List;

    iget-object v0, p1, Lotl;->c:Ljava/util/List;

    .line 3
    invoke-static {v0}, Loty;->o(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lotm;->e:Ljava/util/List;

    iget-object v0, p1, Lotl;->w:Lpac;

    iput-object v0, p0, Lotm;->y:Lpac;

    iget-boolean v0, p1, Lotl;->d:Z

    iput-boolean v0, p0, Lotm;->f:Z

    iget-object v0, p1, Lotl;->e:Losp;

    iput-object v0, p0, Lotm;->g:Losp;

    iget-boolean v0, p1, Lotl;->f:Z

    iput-boolean v0, p0, Lotm;->h:Z

    iget-object v0, p1, Lotl;->g:Losz;

    iput-object v0, p0, Lotm;->i:Losz;

    iget-object v0, p1, Lotl;->h:Lotc;

    iput-object v0, p0, Lotm;->j:Lotc;

    iget-object v0, p1, Lotl;->i:Ljava/net/Proxy;

    iput-object v0, p0, Lotm;->k:Ljava/net/Proxy;

    iget-object v0, p1, Lotl;->i:Ljava/net/Proxy;

    if-eqz v0, :cond_0

    .line 4
    sget-object v0, Loxk;->a:Loxk;

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p1, Lotl;->j:Ljava/net/ProxySelector;

    if-nez v0, :cond_1

    .line 6
    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Loxk;->a:Loxk;

    .line 7
    :cond_1
    :goto_0
    iput-object v0, p0, Lotm;->l:Ljava/net/ProxySelector;

    iget-object v0, p1, Lotl;->k:Losp;

    iput-object v0, p0, Lotm;->m:Losp;

    iget-object v0, p1, Lotl;->l:Ljavax/net/SocketFactory;

    iput-object v0, p0, Lotm;->n:Ljavax/net/SocketFactory;

    iget-object v0, p1, Lotl;->o:Ljava/util/List;

    iput-object v0, p0, Lotm;->q:Ljava/util/List;

    iget-object v1, p1, Lotl;->p:Ljava/util/List;

    iput-object v1, p0, Lotm;->r:Ljava/util/List;

    iget-object v1, p1, Lotl;->q:Ljavax/net/ssl/HostnameVerifier;

    iput-object v1, p0, Lotm;->s:Ljavax/net/ssl/HostnameVerifier;

    iget v1, p1, Lotl;->t:I

    iput v1, p0, Lotm;->v:I

    iget v1, p1, Lotl;->u:I

    iput v1, p0, Lotm;->w:I

    iget v1, p1, Lotl;->v:I

    iput v1, p0, Lotm;->x:I

    iget-object v1, p1, Lotl;->x:Lftc;

    const/4 v2, 0x0

    if-nez v1, :cond_2

    new-instance v1, Lftc;

    .line 8
    invoke-direct {v1, v2}, Lftc;-><init>([B)V

    :cond_2
    iput-object v1, p0, Lotm;->z:Lftc;

    .line 9
    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_3

    goto/16 :goto_1

    .line 10
    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Losw;

    iget-boolean v1, v1, Losw;->c:Z

    if-eqz v1, :cond_4

    iget-object v0, p1, Lotl;->m:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_5

    iput-object v0, p0, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    iget-object v0, p1, Lotl;->s:Loxo;

    .line 11
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    iput-object v0, p0, Lotm;->u:Loxo;

    iget-object v1, p1, Lotl;->n:Ljavax/net/ssl/X509TrustManager;

    .line 12
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    iput-object v1, p0, Lotm;->p:Ljavax/net/ssl/X509TrustManager;

    iget-object p1, p1, Lotl;->r:Loss;

    .line 13
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Loss;->a(Loxo;)Loss;

    move-result-object p1

    iput-object p1, p0, Lotm;->t:Loss;

    goto :goto_2

    .line 14
    :cond_5
    sget-object v0, Loxc;->b:Loxc;

    .line 15
    invoke-static {}, Ljavax/net/ssl/TrustManagerFactory;->getDefaultAlgorithm()Ljava/lang/String;

    move-result-object v0

    .line 16
    invoke-static {v0}, Ljavax/net/ssl/TrustManagerFactory;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/TrustManagerFactory;

    move-result-object v0

    .line 17
    invoke-virtual {v0, v2}, Ljavax/net/ssl/TrustManagerFactory;->init(Ljava/security/KeyStore;)V

    .line 18
    invoke-virtual {v0}, Ljavax/net/ssl/TrustManagerFactory;->getTrustManagers()[Ljavax/net/ssl/TrustManager;

    move-result-object v0

    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    .line 19
    array-length v1, v0

    const/4 v3, 0x1

    if-ne v1, v3, :cond_6

    const/4 v1, 0x0

    aget-object v1, v0, v1

    instance-of v3, v1, Ljavax/net/ssl/X509TrustManager;

    if-eqz v3, :cond_6

    const-string v0, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager"

    .line 20
    invoke-static {v1, v0}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljavax/net/ssl/X509TrustManager;

    iput-object v1, p0, Lotm;->p:Ljavax/net/ssl/X509TrustManager;

    sget-object v0, Loxc;->b:Loxc;

    .line 21
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Loxc;->k(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    iput-object v0, p0, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    .line 22
    invoke-static {v1}, Logo;->b(Ljava/lang/Object;)V

    const-string v0, "trustManager"

    .line 23
    invoke-static {v1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Loxc;->b:Loxc;

    .line 24
    invoke-virtual {v0, v1}, Loxc;->c(Ljavax/net/ssl/X509TrustManager;)Loxo;

    move-result-object v0

    iput-object v0, p0, Lotm;->u:Loxo;

    iget-object p1, p1, Lotl;->r:Loss;

    .line 25
    invoke-static {v0}, Logo;->b(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Loss;->a(Loxo;)Loss;

    move-result-object p1

    iput-object p1, p0, Lotm;->t:Loss;

    goto :goto_2

    .line 26
    :cond_6
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString(...)"

    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Unexpected default trust managers: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 27
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 28
    :cond_7
    :goto_1
    iput-object v2, p0, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v2, p0, Lotm;->u:Loxo;

    iput-object v2, p0, Lotm;->p:Ljavax/net/ssl/X509TrustManager;

    .line 29
    sget-object p1, Loss;->a:Loss;

    iput-object p1, p0, Lotm;->t:Loss;

    :goto_2
    iget-object p1, p0, Lotm;->d:Ljava/util/List;

    .line 30
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    invoke-static {p1, v0}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_13

    iget-object p1, p0, Lotm;->e:Ljava/util/List;

    .line 31
    invoke-static {p1, v0}, Logo;->c(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    iget-object p1, p0, Lotm;->q:Ljava/util/List;

    .line 32
    instance-of v0, p1, Ljava/util/Collection;

    if-eqz v0, :cond_8

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_3

    .line 33
    :cond_8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Losw;

    iget-boolean v0, v0, Losw;->c:Z

    if-eqz v0, :cond_9

    iget-object p1, p0, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz p1, :cond_c

    .line 34
    iget-object p1, p0, Lotm;->u:Loxo;

    if-eqz p1, :cond_b

    .line 35
    iget-object p0, p0, Lotm;->p:Ljavax/net/ssl/X509TrustManager;

    if-eqz p0, :cond_a

    goto :goto_4

    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "x509TrustManager == null"

    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 37
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "certificateChainCleaner == null"

    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 39
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "sslSocketFactory == null"

    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 41
    :cond_d
    :goto_3
    iget-object p1, p0, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    const-string v0, "Check failed."

    if-nez p1, :cond_11

    iget-object p1, p0, Lotm;->u:Loxo;

    if-nez p1, :cond_10

    iget-object p1, p0, Lotm;->p:Ljavax/net/ssl/X509TrustManager;

    if-nez p1, :cond_f

    iget-object p0, p0, Lotm;->t:Loss;

    sget-object p1, Loss;->a:Loss;

    .line 42
    invoke-static {p0, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_e

    :goto_4
    return-void

    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 43
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 45
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 47
    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 49
    :cond_12
    iget-object p0, p0, Lotm;->e:Ljava/util/List;

    .line 50
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Null network interceptor: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 51
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 52
    :cond_13
    iget-object p0, p0, Lotm;->d:Ljava/util/List;

    .line 53
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Null interceptor: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    .line 1
    iget-object p0, p0, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "CLEARTEXT-only client"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
