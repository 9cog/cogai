.class final Lnoz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnpd;


# instance fields
.field public a:Lnkf;

.field final synthetic b:Lnpa;

.field public final c:Logl;


# direct methods
.method public constructor <init>(Lnpa;Logl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnoz;->b:Lnpa;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lnoz;->c:Logl;

    .line 7
    .line 8
    return-void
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
.method public final a(Lnkf;Lnpc;Lniy;)V
    .locals 2

    .line 1
    sget p2, Lobq;->a:I

    .line 2
    .line 3
    iget-object p2, p0, Lnoz;->b:Lnpa;

    .line 4
    .line 5
    invoke-virtual {p2}, Lnpa;->f()Lngu;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p1, Lnkf;->n:Lnkc;

    .line 10
    .line 11
    sget-object v1, Lnkc;->b:Lnkc;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2}, Lngu;->e()Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lnoz;->b:Lnpa;

    .line 24
    .line 25
    iget-object p1, p1, Lnpa;->f:Lnou;

    .line 26
    .line 27
    invoke-virtual {p1}, Lnou;->b()Lnkf;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance p3, Lniy;

    .line 32
    .line 33
    invoke-direct {p3}, Lniy;-><init>()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p2, p0, Lnoz;->b:Lnpa;

    .line 37
    .line 38
    iget-object p2, p2, Lnpa;->c:Ljava/util/concurrent/Executor;

    .line 39
    .line 40
    new-instance v0, Lnox;

    .line 41
    .line 42
    invoke-direct {v0, p0, p1, p3}, Lnox;-><init>(Lnoz;Lnkf;Lniy;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    return-void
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final b(Lnkf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnoz;->a:Lnkf;

    .line 2
    .line 3
    iget-object p0, p0, Lnoz;->b:Lnpa;

    .line 4
    .line 5
    iget-object p0, p0, Lnpa;->h:Lnpb;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lnpb;->c(Lnkf;)V

    .line 8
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

.method public final c(Lniy;)V
    .locals 2

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnoz;->b:Lnpa;

    .line 4
    .line 5
    iget-object v0, v0, Lnpa;->c:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    new-instance v1, Lnov;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lnov;-><init>(Lnoz;Lniy;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final d(Lnxt;)V
    .locals 2

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnoz;->b:Lnpa;

    .line 4
    .line 5
    iget-object v0, v0, Lnpa;->c:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    new-instance v1, Lnow;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lnow;-><init>(Lnoz;Lnxt;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lnoz;->b:Lnpa;

    .line 2
    .line 3
    iget-object v0, v0, Lnpa;->b:Lnjc;

    .line 4
    .line 5
    iget-object v0, v0, Lnjc;->a:Lnjb;

    .line 6
    .line 7
    invoke-virtual {v0}, Lnjb;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    sget v0, Lobq;->a:I

    .line 15
    .line 16
    iget-object v0, p0, Lnoz;->b:Lnpa;

    .line 17
    .line 18
    iget-object v0, v0, Lnpa;->c:Ljava/util/concurrent/Executor;

    .line 19
    .line 20
    new-instance v1, Lnoy;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lnoy;-><init>(Lnoz;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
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
