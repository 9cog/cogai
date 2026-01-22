.class final Lnta;
.super Lnfx;
.source "PG"


# instance fields
.field final synthetic a:Lntd;


# direct methods
.method public constructor <init>(Lntd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnta;->a:Lntd;

    .line 2
    .line 3
    invoke-direct {p0}, Lnfx;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final a(Lnjc;Lnfw;)Lnfz;
    .locals 8

    .line 1
    new-instance v7, Lnpa;

    .line 2
    .line 3
    iget-object v0, p0, Lnta;->a:Lntd;

    .line 4
    .line 5
    iget-object v0, v0, Lntd;->c:Lntg;

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Lntg;->e(Lnfw;)Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-boolean v1, v0, Lntg;->B:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Lnta;->a:Lntd;

    .line 18
    .line 19
    iget-object v1, v1, Lntd;->c:Lntg;

    .line 20
    .line 21
    iget-object v1, v1, Lntg;->i:Lnpg;

    .line 22
    .line 23
    invoke-interface {v1}, Lnpg;->c()Ljava/util/concurrent/ScheduledExecutorService;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    move-object v5, v1

    .line 28
    iget-object v4, v0, Lntg;->P:Lnsq;

    .line 29
    .line 30
    iget-object v0, p0, Lnta;->a:Lntd;

    .line 31
    .line 32
    iget-object v0, v0, Lntd;->c:Lntg;

    .line 33
    .line 34
    iget-object v6, v0, Lntg;->D:Lnoq;

    .line 35
    .line 36
    move-object v0, v7

    .line 37
    move-object v1, p1

    .line 38
    move-object v3, p2

    .line 39
    invoke-direct/range {v0 .. v6}, Lnpa;-><init>(Lnjc;Ljava/util/concurrent/Executor;Lnfw;Lnsq;Ljava/util/concurrent/ScheduledExecutorService;Lnoq;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, Lnta;->a:Lntd;

    .line 43
    .line 44
    iget-object p0, p0, Lntd;->c:Lntg;

    .line 45
    .line 46
    iget-object p0, p0, Lntg;->n:Lngx;

    .line 47
    .line 48
    iput-object p0, v7, Lnpa;->j:Lngx;

    .line 49
    .line 50
    return-object v7
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lnta;->a:Lntd;

    .line 2
    .line 3
    iget-object p0, p0, Lntd;->b:Ljava/lang/String;

    .line 4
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
