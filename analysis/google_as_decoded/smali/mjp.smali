.class public final Lmjp;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Lmaq;

.field public final b:Z

.field public c:Ljava/util/List;

.field public d:Ljava/util/List;

.field private final e:Lpac;


# direct methods
.method public constructor <init>(Lpac;Lkzi;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lmjp;->c:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lmjp;->d:Ljava/util/List;

    .line 17
    .line 18
    iput-object p1, p0, Lmjp;->e:Lpac;

    .line 19
    .line 20
    invoke-virtual {p2}, Lkzi;->d()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lmaq;

    .line 25
    .line 26
    iput-object p1, p0, Lmjp;->a:Lmaq;

    .line 27
    .line 28
    invoke-virtual {p2}, Lkzi;->e()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput-boolean p1, p0, Lmjp;->b:Z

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
.end method


# virtual methods
.method public final a()Lman;
    .locals 2

    .line 1
    new-instance v0, Lmbc;

    .line 2
    .line 3
    invoke-direct {v0}, Lmbc;-><init>()V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v1, p0, Lmjp;->d:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lmjp;->d:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-boolean v1, p0, Lmjp;->b:Z

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lmgb;->B(Ljava/util/concurrent/ExecutorService;)Lmaq;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lmjp;->a:Lmaq;

    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0}, Lmjp;->b()V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    :try_start_1
    iget-object v1, p0, Lmjp;->c:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw v0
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

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lmjp;->a:Lmaq;

    .line 2
    .line 3
    iget-object v1, p0, Lmjp;->e:Lpac;

    .line 4
    .line 5
    iget-object v1, v1, Lpac;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;->m(Lmaq;)Lman;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lmjo;

    .line 14
    .line 15
    invoke-direct {v1, p0, v0}, Lmjo;-><init>(Lmjp;Lman;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lmjp;->a:Lmaq;

    .line 19
    .line 20
    invoke-interface {v0, v1, p0}, Lman;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 21
    .line 22
    .line 23
    return-void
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
