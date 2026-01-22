.class final Lnoy;
.super Lnpp;
.source "PG"


# instance fields
.field final synthetic a:Lnoz;


# direct methods
.method public constructor <init>(Lnoz;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnoy;->a:Lnoz;

    .line 2
    .line 3
    iget-object p1, p1, Lnoz;->b:Lnpa;

    .line 4
    .line 5
    iget-object p1, p1, Lnpa;->e:Lngt;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lnpp;-><init>(Lngt;)V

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


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnoy;->a:Lnoz;

    .line 4
    .line 5
    iget-object v1, v0, Lnoz;->a:Lnkf;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    iget-object v0, v0, Lnoz;->c:Logl;

    .line 11
    .line 12
    invoke-virtual {v0}, Logl;->ag()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    iget-object p0, p0, Lnoy;->a:Lnoz;

    .line 18
    .line 19
    sget-object v1, Lnkf;->c:Lnkf;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "Failed to call onReady."

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, Lnoz;->b(Lnkf;)V

    .line 32
    .line 33
    .line 34
    return-void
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
