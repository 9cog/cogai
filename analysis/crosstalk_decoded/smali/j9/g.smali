.class public abstract Lj9/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "NotificationThread"

    iput-object v0, p0, Lj9/g;->a:Ljava/lang/String;

    return-void
.end method

.method private d(Lg9/l;)Z
    .locals 3

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v0

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/g;->Network:Lme/carda/awesome_notifications/core/enumerators/g;

    iget-object v2, p1, Lg9/l;->k:Lg9/g;

    iget-object v2, v2, Lg9/g;->y:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lk9/m;->b(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/g;

    move-result-object v2

    if-eq v1, v2, :cond_1

    iget-object p1, p1, Lg9/l;->k:Lg9/g;

    iget-object p1, p1, Lg9/g;->w:Ljava/lang/String;

    invoke-virtual {v0, p1}, Lk9/m;->b(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/g;

    move-result-object p1

    if-ne v1, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method private f()V
    .locals 3

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Lj9/g$a;

    invoke-direct {v2, p0, p0, v1}, Lj9/g$a;-><init>(Lj9/g;Lj9/g;Landroid/os/Handler;)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private g()V
    .locals 6

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Lj9/g;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p0, v1}, Lj9/g;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p0, v1, v0}, Lj9/g;->h(Ljava/lang/Object;Lb9/a;)V
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v2

    const-string v3, "NotificationThread"

    const-string v4, "NOTIFICATION_THREAD_EXCEPTION"

    const-string v5, "unexpectedError"

    invoke-virtual {v2, v3, v4, v5, v1}, Lb9/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lj9/g;->h(Ljava/lang/Object;Lb9/a;)V

    goto :goto_0

    :catch_1
    move-exception v1

    invoke-virtual {p0, v0, v1}, Lj9/g;->h(Ljava/lang/Object;Lb9/a;)V
    :try_end_1
    .catch Lb9/a; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_0

    :catch_2
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lj9/g$b;

    invoke-direct {v1, p0, p0}, Lj9/g$b;-><init>(Lj9/g;Lj9/g;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method


# virtual methods
.method protected abstract a()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public b()V
    .locals 0

    invoke-direct {p0}, Lj9/g;->f()V

    return-void
.end method

.method public c(Lg9/l;)V
    .locals 0

    invoke-direct {p0, p1}, Lj9/g;->d(Lg9/l;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-direct {p0}, Lj9/g;->f()V

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lj9/g;->g()V

    :goto_0
    return-void
.end method

.method protected abstract e(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation
.end method

.method protected abstract h(Ljava/lang/Object;Lb9/a;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lb9/a;",
            ")V"
        }
    .end annotation
.end method
