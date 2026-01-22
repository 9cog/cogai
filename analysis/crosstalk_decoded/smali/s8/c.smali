.class public Ls8/c;
.super Lu8/a;
.source "SourceFile"

# interfaces
.implements Lf7/k$c;


# static fields
.field private static final m:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field public static n:Landroid/content/Context;


# instance fields
.field private i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private j:Lf7/k;

.field private k:Lio/flutter/embedding/engine/a;

.field private final l:Lf7/k$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/LinkedBlockingDeque;

    invoke-direct {v0}, Ljava/util/concurrent/LinkedBlockingDeque;-><init>()V

    sput-object v0, Ls8/c;->m:Ljava/util/concurrent/BlockingQueue;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lu8/a;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Ls8/c;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance v0, Ls8/c$c;

    invoke-direct {v0, p0}, Ls8/c$c;-><init>(Ls8/c;)V

    iput-object v0, p0, Ls8/c;->l:Lf7/k$d;

    return-void
.end method

.method static synthetic e(Ls8/c;)Lio/flutter/embedding/engine/a;
    .locals 0

    iget-object p0, p0, Ls8/c;->k:Lio/flutter/embedding/engine/a;

    return-object p0
.end method

.method static synthetic f(Ls8/c;Lio/flutter/embedding/engine/a;)Lio/flutter/embedding/engine/a;
    .locals 0

    iput-object p1, p0, Ls8/c;->k:Lio/flutter/embedding/engine/a;

    return-object p1
.end method

.method static synthetic g(Ls8/c;Lf7/c;)V
    .locals 0

    invoke-direct {p0, p1}, Ls8/c;->n(Lf7/c;)V

    return-void
.end method

.method static synthetic h(Ls8/c;)V
    .locals 0

    invoke-direct {p0}, Ls8/c;->m()V

    return-void
.end method

.method private static i(Landroid/content/Intent;)V
    .locals 1

    sget-object v0, Ls8/c;->m:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0, p0}, Ljava/util/concurrent/BlockingQueue;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private m()V
    .locals 4

    sget-object v0, Ls8/c;->m:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const-string v2, "DartBackgroundExec"

    if-eqz v1, :cond_1

    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "All silent data fetched."

    invoke-static {v2, v0}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Ls8/c;->j()V

    goto :goto_0

    :cond_1
    sget-object v1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Remaining "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " silents to finish"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    invoke-virtual {p0}, Ls8/c;->k()V

    :goto_0
    return-void
.end method

.method private n(Lf7/c;)V
    .locals 2

    new-instance v0, Lf7/k;

    const-string v1, "awesome_notifications_reverse"

    invoke-direct {v0, p1, v1}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Ls8/c;->j:Lf7/k;

    invoke-virtual {v0, p0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget-object v0, p0, Ls8/c;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public b(Landroid/content/Context;Landroid/content/Intent;)Z
    .locals 5

    iget-object v0, p0, Lu8/a;->e:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sput-object p1, Ls8/c;->n:Landroid/content/Context;

    invoke-static {p2}, Ls8/c;->i(Landroid/content/Intent;)V

    iget-object p1, p0, Ls8/c;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x1

    if-nez p1, :cond_1

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Ls8/c;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object p1, p0, Lu8/a;->e:Ljava/lang/Long;

    invoke-virtual {p0, p1}, Ls8/c;->o(Ljava/lang/Long;)V

    :cond_1
    return p2
.end method

.method public j()V
    .locals 2

    invoke-virtual {p0}, Ls8/c;->a()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ls8/c;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Ls8/c$b;

    invoke-direct {v1, p0}, Ls8/c$b;-><init>(Ls8/c;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public k()V
    .locals 5

    sget-object v0, Ls8/c;->m:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Intent;

    invoke-virtual {p0, v0}, Ls8/c;->l(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v1

    const-string v2, "DartBackgroundExec"

    const-string v3, "BACKGROUND_EXECUTION_EXCEPTION"

    const-string v4, "unexpectedError.background.silentExecution"

    invoke-virtual {v1, v2, v3, v4, v0}, Lb9/b;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ls8/c;->j()V

    :goto_0
    return-void
.end method

.method public l(Landroid/content/Intent;)V
    .locals 4

    iget-object v0, p0, Ls8/c;->k:Lio/flutter/embedding/engine/a;

    const-string v1, "DartBackgroundExec"

    if-nez v0, :cond_0

    const-string p1, "A background message could not be handled since dart callback handler has not been registered."

    invoke-static {v1, p1}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v0

    sget-object v2, Ls8/c;->n:Landroid/content/Context;

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->a()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v3

    invoke-virtual {v0, v2, p1, v3}, Lx8/d;->a(Landroid/content/Context;Landroid/content/Intent;Lme/carda/awesome_notifications/core/enumerators/k;)Lh9/a;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lh9/a;->P()Ljava/util/Map;

    move-result-object p1

    iget-object v0, p0, Lu8/a;->f:Ljava/lang/Long;

    const-string v1, "actionHandle"

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ls8/c;->j:Lf7/k;

    iget-object v1, p0, Ls8/c;->l:Lf7/k$d;

    const-string v2, "silentCallbackReference"

    invoke-virtual {v0, v2, p1, v1}, Lf7/k;->d(Ljava/lang/String;Ljava/lang/Object;Lf7/k$d;)V

    goto :goto_0

    :cond_1
    const-string p1, "Silent data model not found inside Intent content."

    invoke-static {v1, p1}, Le9/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0}, Ls8/c;->m()V

    :goto_0
    return-void
.end method

.method public o(Ljava/lang/Long;)V
    .locals 2

    iget-object v0, p0, Ls8/c;->k:Lio/flutter/embedding/engine/a;

    if-eqz v0, :cond_0

    const-string p1, "DartBackgroundExec"

    const-string v0, "Background isolate already started."

    invoke-static {p1, v0}, Le9/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Ls8/c$a;

    invoke-direct {v1, p0, v0, p1}, Ls8/c$a;-><init>(Ls8/c;Landroid/os/Handler;Ljava/lang/Long;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onMethodCall(Lf7/j;Lf7/k$d;)V
    .locals 4

    iget-object p1, p1, Lf7/j;->a:Ljava/lang/String;

    :try_start_0
    const-string v0, "pushNext"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Ls8/c;->k()V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Lf7/k$d;->notImplemented()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "DartBackgroundExec"

    const-string v1, "UNKNOWN_EXCEPTION"

    const-string v2, "An unexpected exception was found in a silent background execution"

    const-string v3, "unexpectedError"

    invoke-virtual {p1, v0, v1, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    invoke-virtual {p1}, Lb9/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lb9/a;->b()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v0, v1, p1}, Lf7/k$d;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
