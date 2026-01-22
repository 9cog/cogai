.class public final Ldyo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Llph;

.field final synthetic b:Lman;


# direct methods
.method public constructor <init>(Llph;Lman;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldyo;->a:Llph;

    .line 2
    .line 3
    iput-object p2, p0, Ldyo;->b:Lman;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 6

    .line 1
    iget-object v0, p0, Ldyo;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/16 v1, 0x39

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/common/FutureUtils$1"

    .line 12
    .line 13
    const-string v3, "onFailure"

    .line 14
    .line 15
    const-string v4, "FutureUtils.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v5, "ListenableFuture failed with exception: %s"

    .line 32
    .line 33
    invoke-interface {v0, v5, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Ldyo;->a:Llph;

    .line 37
    .line 38
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Llpe;

    .line 47
    .line 48
    const/16 v0, 0x3b

    .line 49
    .line 50
    invoke-interface {p1, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Llpe;

    .line 55
    .line 56
    const-string v0, "ListenableFuture did not complete: %s"

    .line 57
    .line 58
    iget-object p0, p0, Ldyo;->b:Lman;

    .line 59
    .line 60
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
