.class final Lgrm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lgrn;


# direct methods
.method public constructor <init>(Lgrn;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgrm;->a:Lgrn;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    sget-object p0, Lgrn;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string p1, "onFailure"

    .line 10
    .line 11
    const/16 v0, 0x7e

    .line 12
    .line 13
    const-string v1, "com/google/android/apps/miphone/aiai/textclassifier/tclib/impl/TextClassifierLibProviderImpl$1"

    .line 14
    .line 15
    const-string v2, "TextClassifierLibProviderImpl.java"

    .line 16
    .line 17
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string p1, "[TextClassifierLibProviderImpl]: setTcLibModelDownloadListener: Failed to initialize TcLib model download."

    .line 24
    .line 25
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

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
    .locals 4

    .line 1
    check-cast p1, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLib;

    .line 2
    .line 3
    iget-object p1, p0, Lgrm;->a:Lgrn;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget-object p0, p0, Lgrm;->a:Lgrn;

    .line 7
    .line 8
    iget-object v0, p0, Lgrn;->c:Lgqf;

    .line 9
    .line 10
    iget-object v1, p0, Lgrn;->f:Lj$/util/Optional;

    .line 11
    .line 12
    iget-object v2, p0, Lgrn;->b:Lgrk;

    .line 13
    .line 14
    iget-object v3, p0, Lgrn;->d:Lefw;

    .line 15
    .line 16
    iget-object p0, p0, Lgrn;->e:Lmar;

    .line 17
    .line 18
    invoke-interface {v0, v1, v2, v3, p0}, Lgqf;->a(Lj$/util/Optional;Lgrk;Lefw;Lmar;)V

    .line 19
    .line 20
    .line 21
    monitor-exit p1

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p0
.end method
