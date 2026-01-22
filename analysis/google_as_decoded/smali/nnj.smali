.class public final Lnnj;
.super Lnhd;
.source "PG"


# instance fields
.field final a:Ljava/net/SocketAddress;

.field public b:Lnud;

.field private final c:Lnxd;


# direct methods
.method public constructor <init>(Ljava/net/SocketAddress;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lnhd;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lnrh;->o:Lnxo;

    .line 5
    .line 6
    new-instance v1, Lnxq;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lnxq;-><init>(Lnxo;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lnnj;->b:Lnud;

    .line 12
    .line 13
    iput-object p1, p0, Lnnj;->a:Ljava/net/SocketAddress;

    .line 14
    .line 15
    new-instance p1, Lnxd;

    .line 16
    .line 17
    new-instance v0, Lnni;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lnni;-><init>(Lnnj;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, v0}, Lnxd;-><init>(Lnxb;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lnnj;->c:Lnxd;

    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    iput-boolean p0, p1, Lnxd;->n:Z

    .line 29
    .line 30
    iput-boolean p0, p1, Lnxd;->o:Z

    .line 31
    .line 32
    sget-object p0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    const-string v1, "handshake timeout is %s, but must be positive"

    .line 36
    .line 37
    const-wide v2, 0x7fffffffffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    invoke-static {v0, v1, v2, v3}, Lhgz;->ae(ZLjava/lang/String;J)V

    .line 43
    .line 44
    .line 45
    const-string v0, "unit"

    .line 46
    .line 47
    invoke-static {p0, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    iput-wide v0, p1, Lnxd;->l:J

    .line 55
    .line 56
    return-void
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method public final d()Logl;
    .locals 0

    .line 1
    iget-object p0, p0, Lnnj;->c:Lnxd;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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
