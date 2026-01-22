.class final Lisb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Liye;


# instance fields
.field final synthetic a:Lisc;


# direct methods
.method public constructor <init>(Lisc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lisb;->a:Lisc;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final c()V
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
.end method

.method public final d()V
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "downloadEnqueued"

    .line 8
    .line 9
    const/16 v2, 0x13c

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/packs/HttpDownloadProtocol$LifecycleCallbackImpl"

    .line 12
    .line 13
    const-string v4, "HttpDownloadProtocol.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "A download has been enqueued."

    .line 22
    .line 23
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lisb;->a:Lisc;

    .line 27
    .line 28
    iget-object v0, v0, Lisc;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-object p0, p0, Lisb;->a:Lisc;

    .line 39
    .line 40
    new-instance v0, Lisa;

    .line 41
    .line 42
    invoke-direct {v0}, Lisa;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lisc;->a:Lilm;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lilm;->c(Lihn;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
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

.method public final e()V
    .locals 5

    .line 1
    sget-object v0, Lilj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "pausedForConnectivity"

    .line 10
    .line 11
    const/16 v2, 0x131

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/micore/superpacks/packs/HttpDownloadProtocol$LifecycleCallbackImpl"

    .line 14
    .line 15
    const-string v4, "HttpDownloadProtocol.java"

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
    const-string v1, "All downloads are paused waiting for connectivity."

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lisb;->a:Lisc;

    .line 29
    .line 30
    iget-object v0, v0, Lisc;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object p0, p0, Lisb;->a:Lisc;

    .line 41
    .line 42
    new-instance v0, Lisa;

    .line 43
    .line 44
    invoke-direct {v0}, Lisa;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lisc;->a:Lilm;

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lilm;->c(Lihn;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
