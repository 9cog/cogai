.class final Lgqn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lgqh;

.field final synthetic b:Lgqp;


# direct methods
.method public constructor <init>(Lgqp;Lgqh;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lgqn;->a:Lgqh;

    .line 2
    .line 3
    iput-object p1, p0, Lgqn;->b:Lgqp;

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
    .locals 4

    .line 1
    sget-object p1, Lgqp;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "onFailure"

    .line 8
    .line 9
    const/16 v1, 0xcd

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl$1"

    .line 12
    .line 13
    const-string v3, "TcLibModelManagerImpl.java"

    .line 14
    .line 15
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "[TcLibModelManagerImpl]: loadExistingOrDownloadNewModel: Model was not found on device, proceeding to download."

    .line 22
    .line 23
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lgqn;->b:Lgqp;

    .line 27
    .line 28
    iget-object p0, p0, Lgqn;->a:Lgqh;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p1, p0, v0}, Lgqp;->b(Lgqh;Z)V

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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, Lgqp;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "onSuccess"

    .line 10
    .line 11
    const/16 v2, 0xb8

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl$1"

    .line 14
    .line 15
    const-string v4, "TcLibModelManagerImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "[TcLibModelManagerImpl]: loadExistingOrDownloadNewModel: Model was found on device, loading model from: %s."

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lgqn;->a:Lgqh;

    .line 29
    .line 30
    iget-object v1, p0, Lgqn;->b:Lgqp;

    .line 31
    .line 32
    iget-object v1, v1, Lgqp;->b:Lgrk;

    .line 33
    .line 34
    invoke-static {v0, v1}, Lgqg;->f(Lgqh;Lgrk;)Ljava/util/concurrent/atomic/AtomicReference;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lgqn;->b:Lgqp;

    .line 39
    .line 40
    iget-object v2, v1, Lgqp;->e:Lgqi;

    .line 41
    .line 42
    iget-object p0, p0, Lgqn;->a:Lgqh;

    .line 43
    .line 44
    invoke-interface {v2, p0}, Lgqi;->b(Lgqh;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-virtual {v1, p1, v0, p0, v2}, Lgqp;->e(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    return-void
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
