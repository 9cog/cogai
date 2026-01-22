.class public final Lcja;
.super Lcit;
.source "PG"


# instance fields
.field private final a:Lcrk;

.field private final b:Lcly;


# direct methods
.method public constructor <init>(Lcrk;Lcly;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcit;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcja;->a:Lcrk;

    .line 5
    .line 6
    iput-object p2, p0, Lcja;->b:Lcly;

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

.method public static b(Ljava/lang/Boolean;)Lcix;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "Unexpected null response"

    .line 4
    .line 5
    invoke-static {p0}, Lcix;->a(Ljava/lang/String;)Lcix;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcix;->b()Lcix;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    const-string p0, "Models aren\'t available"

    .line 22
    .line 23
    invoke-static {p0}, Lcix;->a(Ljava/lang/String;)Lcix;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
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
.end method


# virtual methods
.method public final a()Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Lcja;->b:Lcly;

    .line 2
    .line 3
    invoke-interface {v0}, Lcly;->a()Lman;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lcja;->a:Lcrk;

    .line 12
    .line 13
    invoke-static {p0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v1, Lciy;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lciy;-><init>(Lcrk;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Llzj;->a:Llzj;

    .line 22
    .line 23
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v0, Lciz;

    .line 28
    .line 29
    invoke-direct {v0}, Lciz;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v1, Llzj;->a:Llzj;

    .line 33
    .line 34
    invoke-static {p0, v0, v1}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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
