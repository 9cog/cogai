.class final Lnwp;
.super Lnpp;
.source "PG"


# instance fields
.field final synthetic a:Lnxt;

.field final synthetic b:Lnwr;


# direct methods
.method public constructor <init>(Lnwr;Lnxt;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lnwp;->a:Lnxt;

    .line 2
    .line 3
    iput-object p1, p0, Lnwp;->b:Lnwr;

    .line 4
    .line 5
    iget-object p1, p1, Lnwr;->a:Lngm;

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
.method public final a()V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lobq;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    .line 3
    :try_start_1
    iget-object v0, p0, Lnwp;->b:Lnwr;

    .line 4
    .line 5
    invoke-virtual {v0}, Lnwr;->c()Lnxg;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lnwp;->a:Lnxt;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lnxg;->d(Lnxt;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 17
    :catchall_1
    move-exception v0

    .line 18
    iget-object p0, p0, Lnwp;->b:Lnwr;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lnwr;->f(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    throw v0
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
.end method
