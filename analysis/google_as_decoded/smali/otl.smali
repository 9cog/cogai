.class public final Lotl;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Lota;

.field public final b:Ljava/util/List;

.field public final c:Ljava/util/List;

.field public d:Z

.field public final e:Losp;

.field public f:Z

.field public final g:Losz;

.field public final h:Lotc;

.field public i:Ljava/net/Proxy;

.field public j:Ljava/net/ProxySelector;

.field public final k:Losp;

.field public final l:Ljavax/net/SocketFactory;

.field public m:Ljavax/net/ssl/SSLSocketFactory;

.field public n:Ljavax/net/ssl/X509TrustManager;

.field public final o:Ljava/util/List;

.field public final p:Ljava/util/List;

.field public q:Ljavax/net/ssl/HostnameVerifier;

.field public final r:Loss;

.field public s:Loxo;

.field public t:I

.field public u:I

.field public v:I

.field public w:Lpac;

.field public x:Lftc;

.field public final y:Lftc;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lota;

    invoke-direct {v0}, Lota;-><init>()V

    iput-object v0, p0, Lotl;->a:Lota;

    new-instance v0, Lftc;

    const/4 v1, 0x0

    .line 2
    invoke-direct {v0, v1}, Lftc;-><init>([C)V

    iput-object v0, p0, Lotl;->y:Lftc;

    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lotl;->b:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    .line 4
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lotl;->c:Ljava/util/List;

    sget-object v0, Lotd;->b:Lotd;

    .line 5
    sget-object v1, Loty;->a:[B

    new-instance v1, Lpac;

    invoke-direct {v1, v0}, Lpac;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lotl;->w:Lpac;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lotl;->d:Z

    sget-object v1, Losp;->a:Losp;

    iput-object v1, p0, Lotl;->e:Losp;

    iput-boolean v0, p0, Lotl;->f:Z

    sget-object v0, Losz;->a:Losz;

    iput-object v0, p0, Lotl;->g:Losz;

    sget-object v0, Lotc;->a:Lotc;

    iput-object v0, p0, Lotl;->h:Lotc;

    iput-object v1, p0, Lotl;->k:Losp;

    .line 6
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    move-result-object v0

    const-string v1, "getDefault(...)"

    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lotl;->l:Ljavax/net/SocketFactory;

    .line 7
    sget-object v0, Lotm;->b:Ljava/util/List;

    iput-object v0, p0, Lotl;->o:Ljava/util/List;

    sget-object v0, Lotm;->a:Ljava/util/List;

    iput-object v0, p0, Lotl;->p:Ljava/util/List;

    sget-object v0, Loxp;->a:Loxp;

    iput-object v0, p0, Lotl;->q:Ljavax/net/ssl/HostnameVerifier;

    .line 8
    sget-object v0, Loss;->a:Loss;

    iput-object v0, p0, Lotl;->r:Loss;

    const/16 v0, 0x2710

    iput v0, p0, Lotl;->t:I

    iput v0, p0, Lotl;->u:I

    iput v0, p0, Lotl;->v:I

    return-void
.end method

.method public constructor <init>(Lotm;)V
    .locals 2

    .line 9
    invoke-direct {p0}, Lotl;-><init>()V

    iget-object v0, p1, Lotm;->c:Lota;

    iput-object v0, p0, Lotl;->a:Lota;

    iget-object v0, p1, Lotm;->A:Lftc;

    iput-object v0, p0, Lotl;->y:Lftc;

    iget-object v0, p0, Lotl;->b:Ljava/util/List;

    iget-object v1, p1, Lotm;->d:Ljava/util/List;

    .line 10
    invoke-static {v0, v1}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    iget-object v0, p0, Lotl;->c:Ljava/util/List;

    iget-object v1, p1, Lotm;->e:Ljava/util/List;

    .line 11
    invoke-static {v0, v1}, Lobr;->aA(Ljava/util/Collection;Ljava/lang/Iterable;)V

    iget-object v0, p1, Lotm;->y:Lpac;

    iput-object v0, p0, Lotl;->w:Lpac;

    iget-boolean v0, p1, Lotm;->f:Z

    iput-boolean v0, p0, Lotl;->d:Z

    iget-object v0, p1, Lotm;->g:Losp;

    iput-object v0, p0, Lotl;->e:Losp;

    iget-boolean v0, p1, Lotm;->h:Z

    iput-boolean v0, p0, Lotl;->f:Z

    iget-object v0, p1, Lotm;->i:Losz;

    iput-object v0, p0, Lotl;->g:Losz;

    iget-object v0, p1, Lotm;->j:Lotc;

    iput-object v0, p0, Lotl;->h:Lotc;

    iget-object v0, p1, Lotm;->k:Ljava/net/Proxy;

    iput-object v0, p0, Lotl;->i:Ljava/net/Proxy;

    iget-object v0, p1, Lotm;->l:Ljava/net/ProxySelector;

    iput-object v0, p0, Lotl;->j:Ljava/net/ProxySelector;

    iget-object v0, p1, Lotm;->m:Losp;

    iput-object v0, p0, Lotl;->k:Losp;

    iget-object v0, p1, Lotm;->n:Ljavax/net/SocketFactory;

    iput-object v0, p0, Lotl;->l:Ljavax/net/SocketFactory;

    iget-object v0, p1, Lotm;->o:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v0, p0, Lotl;->m:Ljavax/net/ssl/SSLSocketFactory;

    iget-object v0, p1, Lotm;->p:Ljavax/net/ssl/X509TrustManager;

    iput-object v0, p0, Lotl;->n:Ljavax/net/ssl/X509TrustManager;

    iget-object v0, p1, Lotm;->q:Ljava/util/List;

    iput-object v0, p0, Lotl;->o:Ljava/util/List;

    iget-object v0, p1, Lotm;->r:Ljava/util/List;

    iput-object v0, p0, Lotl;->p:Ljava/util/List;

    iget-object v0, p1, Lotm;->s:Ljavax/net/ssl/HostnameVerifier;

    iput-object v0, p0, Lotl;->q:Ljavax/net/ssl/HostnameVerifier;

    iget-object v0, p1, Lotm;->t:Loss;

    iput-object v0, p0, Lotl;->r:Loss;

    iget-object v0, p1, Lotm;->u:Loxo;

    iput-object v0, p0, Lotl;->s:Loxo;

    iget v0, p1, Lotm;->v:I

    iput v0, p0, Lotl;->t:I

    iget v0, p1, Lotm;->w:I

    iput v0, p0, Lotl;->u:I

    iget v0, p1, Lotm;->x:I

    iput v0, p0, Lotl;->v:I

    iget-object p1, p1, Lotm;->z:Lftc;

    iput-object p1, p0, Lotl;->x:Lftc;

    return-void
.end method


# virtual methods
.method public final a(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2, p3}, Loty;->A(JLjava/util/concurrent/TimeUnit;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lotl;->t:I

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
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
.end method

.method public final b(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2, p3}, Loty;->A(JLjava/util/concurrent/TimeUnit;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lotl;->u:I

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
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
.end method
