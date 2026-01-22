.class public final Lnis;
.super Lniu;
.source "PG"


# instance fields
.field private final e:Lftc;


# direct methods
.method public constructor <init>(Lftc;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "grpc-status-details-bin"

    .line 3
    .line 4
    invoke-direct {p0, v1, v0, p1}, Lniu;-><init>(Ljava/lang/String;ZLjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "Binary header is named %s. It must end with %s"

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const-string v3, "-bin"

    .line 11
    .line 12
    invoke-static {v2, v0, v1, v3}, Lhgz;->ak(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "empty key name"

    .line 16
    .line 17
    invoke-static {v2, v0}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lnis;->e:Lftc;

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a([B)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lnis;->e:Lftc;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Lftc;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {p0}, Lmpk;->getParserForType()Lmpr;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Loam;->a:Lmnl;

    .line 10
    .line 11
    invoke-interface {p0, p1, v0}, Lmpr;->h([BLmnl;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catch Lmor; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object p0

    .line 16
    :catch_0
    move-exception p0

    .line 17
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    throw p1
    .line 23
    .line 24
    .line 25
.end method

.method public final b(Ljava/lang/Object;)[B
    .locals 0

    .line 1
    check-cast p1, Lmpk;

    .line 2
    .line 3
    invoke-interface {p1}, Lmpk;->toByteArray()[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
