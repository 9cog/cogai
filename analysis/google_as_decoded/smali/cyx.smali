.class final Lcyx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcrj;


# instance fields
.field final synthetic a:Lcly;

.field final synthetic b:Lcyy;


# direct methods
.method public constructor <init>(Lcyy;Lcly;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcyx;->a:Lcly;

    .line 2
    .line 3
    iput-object p1, p0, Lcyx;->b:Lcyy;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a()Lman;
    .locals 0

    .line 1
    iget-object p0, p0, Lcyx;->a:Lcly;

    .line 2
    .line 3
    invoke-interface {p0}, Lcly;->a()Lman;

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
.end method

.method public final b(Z)V
    .locals 6

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcja;->b(Ljava/lang/Boolean;)Lcix;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Lcyw;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, Lcyw;-><init>(Lcyx;Lcix;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 15
    .line 16
    iget-object v2, p0, Lcyx;->b:Lcyy;

    .line 17
    .line 18
    iget-object v3, v2, Lcyy;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 19
    .line 20
    check-cast v3, Leeg;

    .line 21
    .line 22
    const-wide/16 v4, 0x7d0

    .line 23
    .line 24
    invoke-virtual {v3, v0, v4, v5, v1}, Leeg;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, v2, Lcyy;->e:Ljava/util/concurrent/ScheduledFuture;

    .line 29
    .line 30
    iget-boolean p1, p1, Lcix;->a:Z

    .line 31
    .line 32
    iget-object p0, p0, Lcyx;->b:Lcyy;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcyy;->a()Ljava/util/function/Function;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    if-eqz p0, :cond_0

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    invoke-interface {p0, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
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
.end method
