.class public final Lnha;
.super Lngz;
.source "PG"


# instance fields
.field public final a:Lntm;

.field public final b:Lnld;


# direct methods
.method protected constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lnko;Landroid/content/Context;Logl;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lngz;-><init>()V

    new-instance v0, Lnld;

    invoke-direct {v0}, Lnld;-><init>()V

    .line 3
    invoke-static {p2}, Lhgz;->at(Ljava/lang/Object;)V

    iput-object p2, v0, Lnld;->a:Landroid/content/Context;

    iput-object p3, v0, Lnld;->i:Logl;

    iput-object v0, p0, Lnha;->b:Lnld;

    .line 4
    new-instance p2, Lntm;

    .line 5
    invoke-virtual {p1}, Lnko;->d()Ljava/lang/String;

    move-result-object p3

    .line 6
    invoke-direct {p2, p1, p3, v0}, Lntm;-><init>(Ljava/net/SocketAddress;Ljava/lang/String;Lnti;)V

    iput-object p2, p0, Lnha;->a:Lntm;

    const-wide/16 p1, 0x3c

    sget-object p3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lnha;->d(JLjava/util/concurrent/TimeUnit;)V

    return-void
.end method

.method public static c(Lnko;Landroid/content/Context;)Lnha;
    .locals 3

    .line 1
    new-instance v0, Lnha;

    .line 2
    .line 3
    new-instance v1, Logl;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, Logl;-><init>([C)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p0, p1, v1}, Lnha;-><init>(Lnko;Landroid/content/Context;Logl;)V

    .line 10
    .line 11
    .line 12
    return-object v0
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


# virtual methods
.method public final a()Lnim;
    .locals 2

    .line 1
    iget-object v0, p0, Lnha;->a:Lntm;

    .line 2
    .line 3
    iget-object v0, v0, Lntm;->g:Lnud;

    .line 4
    .line 5
    const-string v1, "offloadExecutorPool"

    .line 6
    .line 7
    invoke-static {v0, v1}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lnha;->b:Lnld;

    .line 11
    .line 12
    iput-object v0, v1, Lnld;->b:Lnud;

    .line 13
    .line 14
    invoke-super {p0}, Lngz;->a()Lnim;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final b()Lnio;
    .locals 0

    .line 1
    iget-object p0, p0, Lnha;->a:Lntm;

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

.method public final d(JLjava/util/concurrent/TimeUnit;)V
    .locals 4

    .line 1
    const-string v0, "Idle timeouts are not supported when strict lifecycle management is enabled"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1, v0}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v0, p1, v2

    .line 10
    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    const-string v0, "idle timeout is %s, but must be positive"

    .line 16
    .line 17
    invoke-static {v1, v0, p1, p2}, Lhgz;->ae(ZLjava/lang/String;J)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toDays(J)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iget-object p0, p0, Lnha;->a:Lntm;

    .line 25
    .line 26
    const-wide/16 v2, 0x1e

    .line 27
    .line 28
    cmp-long v0, v0, v2

    .line 29
    .line 30
    if-ltz v0, :cond_1

    .line 31
    .line 32
    const-wide/16 p1, -0x1

    .line 33
    .line 34
    iput-wide p1, p0, Lntm;->p:J

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide p1

    .line 41
    sget-wide v0, Lntm;->c:J

    .line 42
    .line 43
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide p1

    .line 47
    iput-wide p1, p0, Lntm;->p:J

    .line 48
    .line 49
    return-void
    .line 50
.end method

.method public final e(Lnkv;)V
    .locals 1

    .line 1
    const-string v0, "inboundParcelablePolicy"

    .line 2
    .line 3
    invoke-static {p1, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lnha;->b:Lnld;

    .line 7
    .line 8
    iput-object p1, p0, Lnld;->g:Lnkv;

    .line 9
    .line 10
    return-void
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

.method public final f(Lnkz;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lnha;->b:Lnld;

    .line 2
    .line 3
    iput-object p1, p0, Lnld;->e:Lnkz;

    .line 4
    .line 5
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final g(Lngg;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lnha;->a:Lntm;

    .line 2
    .line 3
    iput-object p1, p0, Lntm;->o:Lngg;

    .line 4
    .line 5
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final h(Lngx;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lnha;->a:Lntm;

    .line 2
    .line 3
    iput-object p1, p0, Lntm;->n:Lngx;

    .line 4
    .line 5
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
