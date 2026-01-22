.class final Lnwk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnxg;


# instance fields
.field public final a:Lnwl;

.field private final b:Lngm;

.field private final c:Lnxl;


# direct methods
.method public constructor <init>(Lnwl;Lnxl;Lngm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lnwk;->a:Lnwl;

    .line 5
    .line 6
    iput-object p2, p0, Lnwk;->c:Lnxl;

    .line 7
    .line 8
    iput-object p3, p0, Lnwk;->b:Lngm;

    .line 9
    .line 10
    new-instance p1, Lnwj;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Lnwj;-><init>(Lnwk;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Llzj;->a:Llzj;

    .line 16
    .line 17
    invoke-virtual {p3, p1, p0}, Lngt;->d(Lngn;Ljava/util/concurrent/Executor;)V

    .line 18
    .line 19
    .line 20
    return-void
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


# virtual methods
.method public final a(Lnkf;)V
    .locals 3

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lnkf;->h()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lnwk;->c:Lnxl;

    .line 11
    .line 12
    invoke-virtual {p1}, Lnxl;->c()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lnwk;->a:Lnwl;

    .line 17
    .line 18
    invoke-static {p1}, Lnwl;->c(Lnwl;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lnwk;->c:Lnxl;

    .line 22
    .line 23
    invoke-virtual {p1}, Lnxl;->b()V

    .line 24
    .line 25
    .line 26
    sget-object p1, Lnkf;->c:Lnkf;

    .line 27
    .line 28
    const-string v1, "RPC cancelled"

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v1, Lnhs;->a:Lniu;

    .line 35
    .line 36
    new-instance v1, Lnki;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-direct {v1, p1, v0, v2}, Lnki;-><init>(Lnkf;Lniy;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    move-object v0, v1

    .line 43
    :goto_0
    iget-object p0, p0, Lnwk;->b:Lngm;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lngm;->j(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    iget-object p0, p0, Lnwk;->b:Lngm;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lngm;->j(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw p1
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
.end method

.method public final b()V
    .locals 1

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnwk;->a:Lnwl;

    .line 4
    .line 5
    iget-boolean v0, v0, Lnwl;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p0, p0, Lnwk;->c:Lnxl;

    .line 11
    .line 12
    invoke-virtual {p0}, Lnxl;->d()V

    .line 13
    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method public final d(Lnxt;)V
    .locals 3

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnwk;->a:Lnwl;

    .line 4
    .line 5
    iget-boolean v0, v0, Lnwl;->f:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :goto_0
    :try_start_0
    invoke-interface {p1}, Lnxt;->g()Ljava/io/InputStream;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    :try_start_1
    iget-object v1, p0, Lnwk;->c:Lnxl;

    .line 16
    .line 17
    iget-object v2, p0, Lnwk;->a:Lnwl;

    .line 18
    .line 19
    iget-object v2, v2, Lnwl;->b:Lnjc;

    .line 20
    .line 21
    iget-object v2, v2, Lnjc;->d:Lnja;

    .line 22
    .line 23
    invoke-interface {v2, v0}, Lnja;->b(Ljava/io/InputStream;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Lnxl;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    :try_start_2
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    invoke-static {v0}, Lnrh;->g(Ljava/io/Closeable;)V

    .line 36
    .line 37
    .line 38
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 39
    :cond_0
    return-void

    .line 40
    :catchall_1
    move-exception p0

    .line 41
    invoke-static {p1}, Lnrh;->f(Lnxt;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Llag;->b(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, Ljava/lang/RuntimeException;

    .line 48
    .line 49
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_1
    invoke-static {p1}, Lnrh;->f(Lnxt;)V

    .line 54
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

.method public final e()V
    .locals 1

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnwk;->a:Lnwl;

    .line 4
    .line 5
    iget-boolean v0, v0, Lnwl;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p0, p0, Lnwk;->c:Lnxl;

    .line 11
    .line 12
    invoke-virtual {p0}, Lnxl;->f()V

    .line 13
    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method
