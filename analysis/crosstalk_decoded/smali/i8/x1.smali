.class public Li8/x1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li8/q1;
.implements Li8/t;
.implements Li8/e2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li8/x1$a;,
        Li8/x1$b;,
        Li8/x1$c;
    }
.end annotation


# static fields
.field private static final e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field private static final f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile _parentHandle:Ljava/lang/Object;

.field private volatile _state:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, Ljava/lang/Object;

    const-class v1, Li8/x1;

    const-string v2, "_state"

    invoke-static {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v2

    sput-object v2, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const-string v2, "_parentHandle"

    invoke-static {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v0

    sput-object v0, Li8/x1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    invoke-static {}, Li8/y1;->c()Li8/z0;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {}, Li8/y1;->d()Li8/z0;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Li8/x1;->_state:Ljava/lang/Object;

    return-void
.end method

.method private final A0(Li8/l1;Ljava/lang/Object;)Z
    .locals 2

    sget-object v0, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {p2}, Li8/y1;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, p0, p1, v1}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Li8/x1;->o0(Ljava/lang/Throwable;)V

    invoke-virtual {p0, p2}, Li8/x1;->p0(Ljava/lang/Object;)V

    invoke-direct {p0, p1, p2}, Li8/x1;->P(Li8/l1;Ljava/lang/Object;)V

    const/4 p1, 0x1

    return p1
.end method

.method private final B0(Li8/l1;Ljava/lang/Throwable;)Z
    .locals 4

    invoke-direct {p0, p1}, Li8/x1;->Y(Li8/l1;)Li8/b2;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    new-instance v2, Li8/x1$c;

    invoke-direct {v2, v0, v1, p2}, Li8/x1$c;-><init>(Li8/b2;ZLjava/lang/Throwable;)V

    sget-object v3, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {v3, p0, p1, v2}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    return v1

    :cond_1
    invoke-direct {p0, v0, p2}, Li8/x1;->m0(Li8/b2;Ljava/lang/Throwable;)V

    const/4 p1, 0x1

    return p1
.end method

.method private final C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Li8/l1;

    if-nez v0, :cond_0

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, Li8/z0;

    if-nez v0, :cond_1

    instance-of v0, p1, Li8/w1;

    if-eqz v0, :cond_3

    :cond_1
    instance-of v0, p1, Li8/s;

    if-nez v0, :cond_3

    instance-of v0, p2, Li8/z;

    if-nez v0, :cond_3

    check-cast p1, Li8/l1;

    invoke-direct {p0, p1, p2}, Li8/x1;->A0(Li8/l1;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return-object p2

    :cond_2
    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object p1

    return-object p1

    :cond_3
    check-cast p1, Li8/l1;

    invoke-direct {p0, p1, p2}, Li8/x1;->D0(Li8/l1;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method private final D0(Li8/l1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-direct {p0, p1}, Li8/x1;->Y(Li8/l1;)Li8/b2;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v1, p1, Li8/x1$c;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    move-object v1, p1

    check-cast v1, Li8/x1$c;

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    const/4 v3, 0x0

    if-nez v1, :cond_2

    new-instance v1, Li8/x1$c;

    invoke-direct {v1, v0, v3, v2}, Li8/x1$c;-><init>(Li8/b2;ZLjava/lang/Throwable;)V

    :cond_2
    new-instance v4, Lkotlin/jvm/internal/t;

    invoke-direct {v4}, Lkotlin/jvm/internal/t;-><init>()V

    monitor-enter v1

    :try_start_0
    invoke-virtual {v1}, Li8/x1$c;->h()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-object p1

    :cond_3
    const/4 v5, 0x1

    :try_start_1
    invoke-virtual {v1, v5}, Li8/x1$c;->k(Z)V

    if-eq v1, p1, :cond_4

    sget-object v6, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {v6, p0, p1, v1}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    return-object p1

    :cond_4
    :try_start_2
    invoke-virtual {v1}, Li8/x1$c;->g()Z

    move-result v6

    instance-of v7, p2, Li8/z;

    if-eqz v7, :cond_5

    move-object v7, p2

    check-cast v7, Li8/z;

    goto :goto_1

    :cond_5
    move-object v7, v2

    :goto_1
    if-eqz v7, :cond_6

    iget-object v7, v7, Li8/z;->a:Ljava/lang/Throwable;

    invoke-virtual {v1, v7}, Li8/x1$c;->b(Ljava/lang/Throwable;)V

    :cond_6
    invoke-virtual {v1}, Li8/x1$c;->f()Ljava/lang/Throwable;

    move-result-object v7

    if-nez v6, :cond_7

    const/4 v3, 0x1

    :cond_7
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_8

    move-object v2, v7

    :cond_8
    iput-object v2, v4, Lkotlin/jvm/internal/t;->e:Ljava/lang/Object;

    sget-object v3, Lo7/r;->a:Lo7/r;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v1

    move-object v3, v2

    check-cast v3, Ljava/lang/Throwable;

    if-eqz v2, :cond_9

    invoke-direct {p0, v0, v2}, Li8/x1;->m0(Li8/b2;Ljava/lang/Throwable;)V

    :cond_9
    invoke-direct {p0, p1}, Li8/x1;->T(Li8/l1;)Li8/s;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-direct {p0, v1, p1, p2}, Li8/x1;->E0(Li8/x1$c;Li8/s;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    sget-object p1, Li8/y1;->b:Ln8/h0;

    return-object p1

    :cond_a
    invoke-direct {p0, v1, p2}, Li8/x1;->S(Li8/x1$c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method private final E(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    :cond_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Li8/l1;

    if-eqz v1, :cond_2

    instance-of v1, v0, Li8/x1$c;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, Li8/x1$c;

    invoke-virtual {v1}, Li8/x1$c;->h()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v1, Li8/z;

    invoke-direct {p0, p1}, Li8/x1;->R(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-direct {v1, v2, v3, v4, v5}, Li8/z;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/g;)V

    invoke-direct {p0, v0, v1}, Li8/x1;->C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object v1

    if-eq v0, v1, :cond_0

    return-object v0

    :cond_2
    :goto_0
    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object p1

    return-object p1
.end method

.method private final E0(Li8/x1$c;Li8/s;Ljava/lang/Object;)Z
    .locals 6

    :cond_0
    iget-object v0, p2, Li8/s;->i:Li8/t;

    const/4 v1, 0x0

    const/4 v2, 0x0

    new-instance v3, Li8/x1$b;

    invoke-direct {v3, p0, p1, p2, p3}, Li8/x1$b;-><init>(Li8/x1;Li8/x1$c;Li8/s;Ljava/lang/Object;)V

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Li8/q1$a;->d(Li8/q1;ZZLy7/l;ILjava/lang/Object;)Li8/x0;

    move-result-object v0

    sget-object v1, Li8/c2;->e:Li8/c2;

    if-eq v0, v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    invoke-direct {p0, p2}, Li8/x1;->l0(Ln8/s;)Li8/s;

    move-result-object p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return p1
.end method

.method private final H(Ljava/lang/Throwable;)Z
    .locals 4

    invoke-virtual {p0}, Li8/x1;->f0()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    invoke-virtual {p0}, Li8/x1;->Z()Li8/r;

    move-result-object v2

    if-eqz v2, :cond_4

    sget-object v3, Li8/c2;->e:Li8/c2;

    if-ne v2, v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v2, p1}, Li8/r;->i(Ljava/lang/Throwable;)Z

    move-result p1

    if-nez p1, :cond_3

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :cond_3
    :goto_0
    return v1

    :cond_4
    :goto_1
    return v0
.end method

.method private final P(Li8/l1;Ljava/lang/Object;)V
    .locals 3

    invoke-virtual {p0}, Li8/x1;->Z()Li8/r;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Li8/x0;->dispose()V

    sget-object v0, Li8/c2;->e:Li8/c2;

    invoke-virtual {p0, v0}, Li8/x1;->u0(Li8/r;)V

    :cond_0
    instance-of v0, p2, Li8/z;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p2, Li8/z;

    goto :goto_0

    :cond_1
    move-object p2, v1

    :goto_0
    if-eqz p2, :cond_2

    iget-object v1, p2, Li8/z;->a:Ljava/lang/Throwable;

    :cond_2
    instance-of p2, p1, Li8/w1;

    if-eqz p2, :cond_3

    :try_start_0
    move-object p2, p1

    check-cast p2, Li8/w1;

    invoke-virtual {p2, v1}, Li8/b0;->u(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    new-instance v0, Li8/c0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Exception in completion handler "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " for "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, p2}, Li8/c0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0, v0}, Li8/x1;->c0(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_3
    invoke-interface {p1}, Li8/l1;->d()Li8/b2;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-direct {p0, p1, v1}, Li8/x1;->n0(Li8/b2;Ljava/lang/Throwable;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private final Q(Li8/x1$c;Li8/s;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p2}, Li8/x1;->l0(Ln8/s;)Li8/s;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-direct {p0, p1, p2, p3}, Li8/x1;->E0(Li8/x1$c;Li8/s;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p1, p3}, Li8/x1;->S(Li8/x1$c;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Li8/x1;->s(Ljava/lang/Object;)V

    return-void
.end method

.method private final R(Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 2

    if-nez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    instance-of v0, p1, Ljava/lang/Throwable;

    :goto_0
    if-eqz v0, :cond_1

    check-cast p1, Ljava/lang/Throwable;

    if-nez p1, :cond_2

    const/4 p1, 0x0

    new-instance v0, Li8/r1;

    invoke-static {p0}, Li8/x1;->f(Li8/x1;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1, p0}, Li8/r1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Li8/q1;)V

    move-object p1, v0

    goto :goto_1

    :cond_1
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Li8/e2;

    invoke-interface {p1}, Li8/e2;->J()Ljava/util/concurrent/CancellationException;

    move-result-object p1

    :cond_2
    :goto_1
    return-object p1
.end method

.method private final S(Li8/x1$c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Li8/z;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Li8/z;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, Li8/z;->a:Ljava/lang/Throwable;

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    monitor-enter p1

    :try_start_0
    invoke-virtual {p1}, Li8/x1$c;->g()Z

    move-result v2

    invoke-virtual {p1, v0}, Li8/x1$c;->j(Ljava/lang/Throwable;)Ljava/util/List;

    move-result-object v3

    invoke-direct {p0, p1, v3}, Li8/x1;->V(Li8/x1$c;Ljava/util/List;)Ljava/lang/Throwable;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-direct {p0, v4, v3}, Li8/x1;->q(Ljava/lang/Throwable;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit p1

    const/4 v3, 0x0

    if-nez v4, :cond_3

    goto :goto_2

    :cond_3
    if-ne v4, v0, :cond_4

    goto :goto_2

    :cond_4
    new-instance p2, Li8/z;

    const/4 v0, 0x2

    invoke-direct {p2, v4, v3, v0, v1}, Li8/z;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/g;)V

    :goto_2
    if-eqz v4, :cond_7

    invoke-direct {p0, v4}, Li8/x1;->H(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {p0, v4}, Li8/x1;->b0(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    const/4 v3, 0x1

    :cond_6
    if-eqz v3, :cond_7

    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p2

    check-cast v0, Li8/z;

    invoke-virtual {v0}, Li8/z;->b()Z

    :cond_7
    if-nez v2, :cond_8

    invoke-virtual {p0, v4}, Li8/x1;->o0(Ljava/lang/Throwable;)V

    :cond_8
    invoke-virtual {p0, p2}, Li8/x1;->p0(Ljava/lang/Object;)V

    sget-object v0, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {p2}, Li8/y1;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, p0, p1, v1}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-direct {p0, p1, p2}, Li8/x1;->P(Li8/l1;Ljava/lang/Object;)V

    return-object p2

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2
.end method

.method private final T(Li8/l1;)Li8/s;
    .locals 2

    instance-of v0, p1, Li8/s;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Li8/s;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_1

    invoke-interface {p1}, Li8/l1;->d()Li8/b2;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-direct {p0, p1}, Li8/x1;->l0(Ln8/s;)Li8/s;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v0

    :cond_2
    :goto_1
    return-object v1
.end method

.method private final U(Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 2

    instance-of v0, p1, Li8/z;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Li8/z;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    iget-object v1, p1, Li8/z;->a:Ljava/lang/Throwable;

    :cond_1
    return-object v1
.end method

.method private final V(Li8/x1$c;Ljava/util/List;)Ljava/lang/Throwable;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/x1$c;",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Ljava/lang/Throwable;"
        }
    .end annotation

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Li8/x1$c;->g()Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Li8/r1;

    invoke-static {p0}, Li8/x1;->f(Li8/x1;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, v1, p0}, Li8/r1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Li8/q1;)V

    return-object p1

    :cond_0
    return-object v1

    :cond_1
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/lang/Throwable;

    instance-of v2, v2, Ljava/util/concurrent/CancellationException;

    xor-int/lit8 v2, v2, 0x1

    if-eqz v2, :cond_2

    move-object v1, v0

    :cond_3
    check-cast v1, Ljava/lang/Throwable;

    if-eqz v1, :cond_4

    return-object v1

    :cond_4
    const/4 p1, 0x0

    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Throwable;

    return-object p1
.end method

.method private final Y(Li8/l1;)Li8/b2;
    .locals 3

    invoke-interface {p1}, Li8/l1;->d()Li8/b2;

    move-result-object v0

    if-nez v0, :cond_2

    instance-of v0, p1, Li8/z0;

    if-eqz v0, :cond_0

    new-instance v0, Li8/b2;

    invoke-direct {v0}, Li8/b2;-><init>()V

    goto :goto_0

    :cond_0
    instance-of v0, p1, Li8/w1;

    if-eqz v0, :cond_1

    check-cast p1, Li8/w1;

    invoke-direct {p0, p1}, Li8/x1;->s0(Li8/w1;)V

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "State should have list: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_0
    return-object v0
.end method

.method public static final synthetic f(Li8/x1;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Li8/x1;->L()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final g0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    const/4 v0, 0x0

    move-object v1, v0

    :cond_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Li8/x1$c;

    if-eqz v3, :cond_7

    monitor-enter v2

    :try_start_0
    move-object v3, v2

    check-cast v3, Li8/x1$c;

    invoke-virtual {v3}, Li8/x1$c;->i()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-static {}, Li8/y1;->f()Ln8/h0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    return-object p1

    :cond_1
    :try_start_1
    move-object v3, v2

    check-cast v3, Li8/x1$c;

    invoke-virtual {v3}, Li8/x1$c;->g()Z

    move-result v3

    if-nez p1, :cond_2

    if-nez v3, :cond_4

    :cond_2
    if-nez v1, :cond_3

    invoke-direct {p0, p1}, Li8/x1;->R(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    :cond_3
    move-object p1, v2

    check-cast p1, Li8/x1$c;

    invoke-virtual {p1, v1}, Li8/x1$c;->b(Ljava/lang/Throwable;)V

    :cond_4
    move-object p1, v2

    check-cast p1, Li8/x1$c;

    invoke-virtual {p1}, Li8/x1$c;->f()Ljava/lang/Throwable;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    xor-int/lit8 v1, v3, 0x1

    if-eqz v1, :cond_5

    move-object v0, p1

    :cond_5
    monitor-exit v2

    if-eqz v0, :cond_6

    check-cast v2, Li8/x1$c;

    invoke-virtual {v2}, Li8/x1$c;->d()Li8/b2;

    move-result-object p1

    invoke-direct {p0, p1, v0}, Li8/x1;->m0(Li8/b2;Ljava/lang/Throwable;)V

    :cond_6
    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_7
    instance-of v3, v2, Li8/l1;

    if-eqz v3, :cond_b

    if-nez v1, :cond_8

    invoke-direct {p0, p1}, Li8/x1;->R(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    :cond_8
    move-object v3, v2

    check-cast v3, Li8/l1;

    invoke-interface {v3}, Li8/l1;->a()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-direct {p0, v3, v1}, Li8/x1;->B0(Li8/l1;Ljava/lang/Throwable;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object p1

    return-object p1

    :cond_9
    new-instance v3, Li8/z;

    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-direct {v3, v1, v4, v5, v0}, Li8/z;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/g;)V

    invoke-direct {p0, v2, v3}, Li8/x1;->C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object v4

    if-eq v3, v4, :cond_a

    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object v2

    if-eq v3, v2, :cond_0

    return-object v3

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Cannot happen in "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    invoke-static {}, Li8/y1;->f()Ln8/h0;

    move-result-object p1

    return-object p1
.end method

.method private final j0(Ly7/l;Z)Li8/w1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;Z)",
            "Li8/w1;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    instance-of p2, p1, Li8/s1;

    if-eqz p2, :cond_0

    move-object v0, p1

    check-cast v0, Li8/s1;

    :cond_0
    if-nez v0, :cond_4

    new-instance v0, Li8/o1;

    invoke-direct {v0, p1}, Li8/o1;-><init>(Ly7/l;)V

    goto :goto_0

    :cond_1
    instance-of p2, p1, Li8/w1;

    if-eqz p2, :cond_2

    move-object v0, p1

    check-cast v0, Li8/w1;

    :cond_2
    if-eqz v0, :cond_3

    goto :goto_0

    :cond_3
    new-instance v0, Li8/p1;

    invoke-direct {v0, p1}, Li8/p1;-><init>(Ly7/l;)V

    :cond_4
    :goto_0
    invoke-virtual {v0, p0}, Li8/w1;->w(Li8/x1;)V

    return-object v0
.end method

.method private final l0(Ln8/s;)Li8/s;
    .locals 1

    :goto_0
    invoke-virtual {p1}, Ln8/s;->p()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ln8/s;->o()Ln8/s;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ln8/s;->n()Ln8/s;

    move-result-object p1

    invoke-virtual {p1}, Ln8/s;->p()Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p1, Li8/s;

    if-eqz v0, :cond_1

    check-cast p1, Li8/s;

    return-object p1

    :cond_1
    instance-of v0, p1, Li8/b2;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1
.end method

.method public static final synthetic m(Li8/x1;Li8/x1$c;Li8/s;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Li8/x1;->Q(Li8/x1$c;Li8/s;Ljava/lang/Object;)V

    return-void
.end method

.method private final m0(Li8/b2;Ljava/lang/Throwable;)V
    .locals 6

    invoke-virtual {p0, p2}, Li8/x1;->o0(Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Ln8/s;->m()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ln8/s;

    const/4 v1, 0x0

    :goto_0
    invoke-static {v0, p1}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    instance-of v2, v0, Li8/s1;

    if-eqz v2, :cond_1

    move-object v2, v0

    check-cast v2, Li8/w1;

    :try_start_0
    invoke-virtual {v2, p2}, Li8/b0;->u(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v3

    if-eqz v1, :cond_0

    invoke-static {v1, v3}, Lo7/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_0
    new-instance v1, Li8/c0;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Exception in completion handler "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " for "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v3}, Li8/c0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v2, Lo7/r;->a:Lo7/r;

    :cond_1
    :goto_1
    invoke-virtual {v0}, Ln8/s;->n()Ln8/s;

    move-result-object v0

    goto :goto_0

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {p0, v1}, Li8/x1;->c0(Ljava/lang/Throwable;)V

    :cond_3
    invoke-direct {p0, p2}, Li8/x1;->H(Ljava/lang/Throwable;)Z

    return-void
.end method

.method private final n0(Li8/b2;Ljava/lang/Throwable;)V
    .locals 6

    invoke-virtual {p1}, Ln8/s;->m()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ln8/s;

    const/4 v1, 0x0

    :goto_0
    invoke-static {v0, p1}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    instance-of v2, v0, Li8/w1;

    if-eqz v2, :cond_1

    move-object v2, v0

    check-cast v2, Li8/w1;

    :try_start_0
    invoke-virtual {v2, p2}, Li8/b0;->u(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v3

    if-eqz v1, :cond_0

    invoke-static {v1, v3}, Lo7/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_0
    new-instance v1, Li8/c0;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Exception in completion handler "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " for "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v3}, Li8/c0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v2, Lo7/r;->a:Lo7/r;

    :cond_1
    :goto_1
    invoke-virtual {v0}, Ln8/s;->n()Ln8/s;

    move-result-object v0

    goto :goto_0

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {p0, v1}, Li8/x1;->c0(Ljava/lang/Throwable;)V

    :cond_3
    return-void
.end method

.method private final o(Ljava/lang/Object;Li8/b2;Li8/w1;)Z
    .locals 2

    new-instance v0, Li8/x1$d;

    invoke-direct {v0, p3, p0, p1}, Li8/x1$d;-><init>(Ln8/s;Li8/x1;Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {p2}, Ln8/s;->o()Ln8/s;

    move-result-object p1

    invoke-virtual {p1, p3, p2, v0}, Ln8/s;->t(Ln8/s;Ln8/s;Ln8/s$a;)I

    move-result p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_1

    const/4 v1, 0x2

    if-eq p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :cond_1
    return v1
.end method

.method private final q(Ljava/lang/Throwable;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    if-gt v0, v1, :cond_0

    return-void

    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    new-instance v1, Ljava/util/IdentityHashMap;

    invoke-direct {v1, v0}, Ljava/util/IdentityHashMap;-><init>(I)V

    invoke-static {v1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v0

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Throwable;

    if-eq v1, p1, :cond_1

    if-eq v1, p1, :cond_1

    instance-of v2, v1, Ljava/util/concurrent/CancellationException;

    if-nez v2, :cond_1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {p1, v1}, Lo7/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method private final r0(Li8/z0;)V
    .locals 2

    new-instance v0, Li8/b2;

    invoke-direct {v0}, Li8/b2;-><init>()V

    invoke-virtual {p1}, Li8/z0;->a()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Li8/k1;

    invoke-direct {v1, v0}, Li8/k1;-><init>(Li8/b2;)V

    move-object v0, v1

    :goto_0
    sget-object v1, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {v1, p0, p1, v0}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method private final s0(Li8/w1;)V
    .locals 2

    new-instance v0, Li8/b2;

    invoke-direct {v0}, Li8/b2;-><init>()V

    invoke-virtual {p1, v0}, Ln8/s;->h(Ln8/s;)Z

    invoke-virtual {p1}, Ln8/s;->n()Ln8/s;

    move-result-object v0

    sget-object v1, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {v1, p0, p1, v0}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method private final v0(Ljava/lang/Object;)I
    .locals 4

    instance-of v0, p1, Li8/z0;

    const/4 v1, -0x1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    move-object v0, p1

    check-cast v0, Li8/z0;

    invoke-virtual {v0}, Li8/z0;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    return v3

    :cond_0
    sget-object v0, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {}, Li8/y1;->c()Li8/z0;

    move-result-object v3

    invoke-static {v0, p0, p1, v3}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    return v1

    :cond_1
    invoke-virtual {p0}, Li8/x1;->q0()V

    return v2

    :cond_2
    instance-of v0, p1, Li8/k1;

    if-eqz v0, :cond_4

    sget-object v0, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-object v3, p1

    check-cast v3, Li8/k1;

    invoke-virtual {v3}, Li8/k1;->d()Li8/b2;

    move-result-object v3

    invoke-static {v0, p0, p1, v3}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v1

    :cond_3
    invoke-virtual {p0}, Li8/x1;->q0()V

    return v2

    :cond_4
    return v3
.end method

.method private final w0(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    instance-of v0, p1, Li8/x1$c;

    const-string v1, "Active"

    if-eqz v0, :cond_1

    check-cast p1, Li8/x1$c;

    invoke-virtual {p1}, Li8/x1$c;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v1, "Cancelling"

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Li8/x1$c;->h()Z

    move-result p1

    if-eqz p1, :cond_5

    const-string v1, "Completing"

    goto :goto_0

    :cond_1
    instance-of v0, p1, Li8/l1;

    if-eqz v0, :cond_3

    check-cast p1, Li8/l1;

    invoke-interface {p1}, Li8/l1;->a()Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    const-string v1, "New"

    goto :goto_0

    :cond_3
    instance-of p1, p1, Li8/z;

    if-eqz p1, :cond_4

    const-string v1, "Cancelled"

    goto :goto_0

    :cond_4
    const-string v1, "Completed"

    :cond_5
    :goto_0
    return-object v1
.end method

.method private final x(Lq7/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Li8/x1$a;

    invoke-static {p1}, Lr7/b;->b(Lq7/d;)Lq7/d;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Li8/x1$a;-><init>(Lq7/d;Li8/x1;)V

    invoke-virtual {v0}, Li8/m;->z()V

    new-instance v1, Li8/f2;

    invoke-direct {v1, v0}, Li8/f2;-><init>(Li8/m;)V

    invoke-virtual {p0, v1}, Li8/x1;->h(Ly7/l;)Li8/x0;

    move-result-object v1

    invoke-static {v0, v1}, Li8/o;->a(Li8/l;Li8/x0;)V

    invoke-virtual {v0}, Li8/m;->w()Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/h;->c(Lq7/d;)V

    :cond_0
    return-object v0
.end method

.method public static synthetic y0(Li8/x1;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException;
    .locals 0

    if-nez p4, :cond_1

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Li8/x1;->x0(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: toCancellationException"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 3

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object v0

    invoke-virtual {p0}, Li8/x1;->X()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    invoke-direct {p0, p1}, Li8/x1;->E(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Li8/y1;->b:Ln8/h0;

    if-ne v0, v1, :cond_0

    return v2

    :cond_0
    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object v1

    if-ne v0, v1, :cond_1

    invoke-direct {p0, p1}, Li8/x1;->g0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :cond_1
    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object p1

    if-ne v0, p1, :cond_2

    goto :goto_0

    :cond_2
    sget-object p1, Li8/y1;->b:Ln8/h0;

    if-ne v0, p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {}, Li8/y1;->f()Ln8/h0;

    move-result-object p1

    if-ne v0, p1, :cond_4

    const/4 v2, 0x0

    goto :goto_0

    :cond_4
    invoke-virtual {p0, v0}, Li8/x1;->s(Ljava/lang/Object;)V

    :goto_0
    return v2
.end method

.method public C(Ljava/lang/Throwable;)V
    .locals 0

    invoke-virtual {p0, p1}, Li8/x1;->A(Ljava/lang/Object;)Z

    return-void
.end method

.method public final F(Li8/t;)Li8/r;
    .locals 6

    new-instance v3, Li8/s;

    invoke-direct {v3, p1}, Li8/s;-><init>(Li8/t;)V

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    move-object v0, p0

    invoke-static/range {v0 .. v5}, Li8/q1$a;->d(Li8/q1;ZZLy7/l;ILjava/lang/Object;)Li8/x0;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Li8/r;

    return-object p1
.end method

.method public final I(ZZLy7/l;)Li8/x0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)",
            "Li8/x0;"
        }
    .end annotation

    invoke-direct {p0, p3, p1}, Li8/x1;->j0(Ly7/l;Z)Li8/w1;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Li8/z0;

    if-eqz v2, :cond_2

    move-object v2, v1

    check-cast v2, Li8/z0;

    invoke-virtual {v2}, Li8/z0;->a()Z

    move-result v3

    if-eqz v3, :cond_1

    sget-object v2, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {v2, p0, v1, v0}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_1
    invoke-direct {p0, v2}, Li8/x1;->r0(Li8/z0;)V

    goto :goto_0

    :cond_2
    instance-of v2, v1, Li8/l1;

    const/4 v3, 0x0

    if-eqz v2, :cond_b

    move-object v2, v1

    check-cast v2, Li8/l1;

    invoke-interface {v2}, Li8/l1;->d()Li8/b2;

    move-result-object v2

    if-nez v2, :cond_3

    const-string v2, "null cannot be cast to non-null type kotlinx.coroutines.JobNode"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Li8/w1;

    invoke-direct {p0, v1}, Li8/x1;->s0(Li8/w1;)V

    goto :goto_0

    :cond_3
    sget-object v4, Li8/c2;->e:Li8/c2;

    if-eqz p1, :cond_8

    instance-of v5, v1, Li8/x1$c;

    if-eqz v5, :cond_8

    monitor-enter v1

    :try_start_0
    move-object v3, v1

    check-cast v3, Li8/x1$c;

    invoke-virtual {v3}, Li8/x1$c;->f()Ljava/lang/Throwable;

    move-result-object v3

    if-eqz v3, :cond_4

    instance-of v5, p3, Li8/s;

    if-eqz v5, :cond_7

    move-object v5, v1

    check-cast v5, Li8/x1$c;

    invoke-virtual {v5}, Li8/x1$c;->h()Z

    move-result v5

    if-nez v5, :cond_7

    :cond_4
    invoke-direct {p0, v1, v2, v0}, Li8/x1;->o(Ljava/lang/Object;Li8/b2;Li8/w1;)Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v4, :cond_5

    monitor-exit v1

    goto :goto_0

    :cond_5
    if-nez v3, :cond_6

    monitor-exit v1

    return-object v0

    :cond_6
    move-object v4, v0

    :cond_7
    :try_start_1
    sget-object v5, Lo7/r;->a:Lo7/r;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_8
    :goto_1
    if-eqz v3, :cond_a

    if-eqz p2, :cond_9

    invoke-interface {p3, v3}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    return-object v4

    :cond_a
    invoke-direct {p0, v1, v2, v0}, Li8/x1;->o(Ljava/lang/Object;Li8/b2;Li8/w1;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_b
    if-eqz p2, :cond_e

    instance-of p1, v1, Li8/z;

    if-eqz p1, :cond_c

    check-cast v1, Li8/z;

    goto :goto_2

    :cond_c
    move-object v1, v3

    :goto_2
    if-eqz v1, :cond_d

    iget-object v3, v1, Li8/z;->a:Ljava/lang/Throwable;

    :cond_d
    invoke-interface {p3, v3}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    sget-object p1, Li8/c2;->e:Li8/c2;

    return-object p1
.end method

.method public J()Ljava/util/concurrent/CancellationException;
    .locals 5

    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Li8/x1$c;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Li8/x1$c;

    invoke-virtual {v1}, Li8/x1$c;->f()Ljava/lang/Throwable;

    move-result-object v1

    goto :goto_0

    :cond_0
    instance-of v1, v0, Li8/z;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, Li8/z;

    iget-object v1, v1, Li8/z;->a:Ljava/lang/Throwable;

    goto :goto_0

    :cond_1
    instance-of v1, v0, Li8/l1;

    if-nez v1, :cond_4

    move-object v1, v2

    :goto_0
    instance-of v3, v1, Ljava/util/concurrent/CancellationException;

    if-eqz v3, :cond_2

    move-object v2, v1

    check-cast v2, Ljava/util/concurrent/CancellationException;

    :cond_2
    if-nez v2, :cond_3

    new-instance v2, Li8/r1;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Parent job is "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-direct {p0, v0}, Li8/x1;->w0(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0, v1, p0}, Li8/r1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Li8/q1;)V

    :cond_3
    return-object v2

    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Cannot be cancelling child in this state: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public K(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    new-instance v0, Li8/r1;

    invoke-static {p0}, Li8/x1;->f(Li8/x1;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1, p0}, Li8/r1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Li8/q1;)V

    move-object p1, v0

    :cond_0
    invoke-virtual {p0, p1}, Li8/x1;->C(Ljava/lang/Throwable;)V

    return-void
.end method

.method protected L()Ljava/lang/String;
    .locals 1

    const-string v0, "Job was cancelled"

    return-object v0
.end method

.method public M(Ljava/lang/Throwable;)Z
    .locals 2

    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0, p1}, Li8/x1;->A(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Li8/x1;->W()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public W()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public X()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Li8/r;
    .locals 1

    sget-object v0, Li8/x1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li8/r;

    return-object v0
.end method

.method public a()Z
    .locals 2

    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Li8/l1;

    if-eqz v1, :cond_0

    check-cast v0, Li8/l1;

    invoke-interface {v0}, Li8/l1;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final a0()Ljava/lang/Object;
    .locals 3

    sget-object v0, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ln8/a0;

    if-nez v2, :cond_0

    return-object v1

    :cond_0
    check-cast v1, Ln8/a0;

    invoke-virtual {v1, p0}, Ln8/a0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0
.end method

.method public b(Lq7/g$c;)Lq7/g$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lq7/g$b;",
            ">(",
            "Lq7/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    invoke-static {p0, p1}, Li8/q1$a;->c(Li8/q1;Lq7/g$c;)Lq7/g$b;

    move-result-object p1

    return-object p1
.end method

.method protected b0(Ljava/lang/Throwable;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final c(Li8/e2;)V
    .locals 0

    invoke-virtual {p0, p1}, Li8/x1;->A(Ljava/lang/Object;)Z

    return-void
.end method

.method public c0(Ljava/lang/Throwable;)V
    .locals 0

    throw p1
.end method

.method protected final d0(Li8/q1;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, Li8/c2;->e:Li8/c2;

    invoke-virtual {p0, p1}, Li8/x1;->u0(Li8/r;)V

    return-void

    :cond_0
    invoke-interface {p1}, Li8/q1;->start()Z

    invoke-interface {p1, p0}, Li8/q1;->F(Li8/t;)Li8/r;

    move-result-object p1

    invoke-virtual {p0, p1}, Li8/x1;->u0(Li8/r;)V

    invoke-virtual {p0}, Li8/x1;->e0()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Li8/x0;->dispose()V

    sget-object p1, Li8/c2;->e:Li8/c2;

    invoke-virtual {p0, p1}, Li8/x1;->u0(Li8/r;)V

    :cond_1
    return-void
.end method

.method public final e0()Z
    .locals 1

    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Li8/l1;

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method protected f0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final getKey()Lq7/g$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq7/g$c<",
            "*>;"
        }
    .end annotation

    sget-object v0, Li8/q1;->b:Li8/q1$b;

    return-object v0
.end method

.method public getParent()Li8/q1;
    .locals 1

    invoke-virtual {p0}, Li8/x1;->Z()Li8/r;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Li8/r;->getParent()Li8/q1;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final h(Ly7/l;)Li8/x0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)",
            "Li8/x0;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, p1}, Li8/x1;->I(ZZLy7/l;)Li8/x0;

    move-result-object p1

    return-object p1
.end method

.method public final h0(Ljava/lang/Object;)Z
    .locals 3

    :cond_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Li8/x1;->C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object v1

    if-ne v0, v1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    sget-object v1, Li8/y1;->b:Ln8/h0;

    const/4 v2, 0x1

    if-ne v0, v1, :cond_2

    return v2

    :cond_2
    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object v1

    if-eq v0, v1, :cond_0

    invoke-virtual {p0, v0}, Li8/x1;->s(Ljava/lang/Object;)V

    return v2
.end method

.method public i(Lq7/g$c;)Lq7/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g$c<",
            "*>;)",
            "Lq7/g;"
        }
    .end annotation

    invoke-static {p0, p1}, Li8/q1$a;->e(Li8/q1;Lq7/g$c;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public final i0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    :cond_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Li8/x1;->C0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {}, Li8/y1;->a()Ln8/h0;

    move-result-object v1

    if-eq v0, v1, :cond_1

    invoke-static {}, Li8/y1;->b()Ln8/h0;

    move-result-object v1

    if-eq v0, v1, :cond_0

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Job "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " is already complete or completing, but is being completed with "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1}, Li8/x1;->U(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public k0()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Li8/n0;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public l(Lq7/g;)Lq7/g;
    .locals 0

    invoke-static {p0, p1}, Li8/q1$a;->f(Li8/q1;Lq7/g;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public final n()Ljava/util/concurrent/CancellationException;
    .locals 4

    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Li8/x1$c;

    const-string v2, "Job is still new or active: "

    if-eqz v1, :cond_1

    check-cast v0, Li8/x1$c;

    invoke-virtual {v0}, Li8/x1$c;->f()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Li8/n0;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " is cancelling"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Li8/x1;->x0(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    instance-of v1, v0, Li8/l1;

    if-nez v1, :cond_3

    instance-of v1, v0, Li8/z;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast v0, Li8/z;

    iget-object v0, v0, Li8/z;->a:Ljava/lang/Throwable;

    const/4 v1, 0x1

    invoke-static {p0, v0, v2, v1, v2}, Li8/x1;->y0(Li8/x1;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException;

    move-result-object v0

    goto :goto_0

    :cond_2
    new-instance v0, Li8/r1;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Li8/n0;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " has completed normally"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v2, p0}, Li8/r1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Li8/q1;)V

    :goto_0
    return-object v0

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method protected o0(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method protected p0(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method protected q0()V
    .locals 0

    return-void
.end method

.method protected s(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public final start()Z
    .locals 2

    :goto_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0}, Li8/x1;->v0(Ljava/lang/Object;)I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return v1

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final t0(Li8/w1;)V
    .locals 3

    :cond_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Li8/w1;

    if-eqz v1, :cond_2

    if-eq v0, p1, :cond_1

    return-void

    :cond_1
    sget-object v1, Li8/x1;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-static {}, Li8/y1;->c()Li8/z0;

    move-result-object v2

    invoke-static {v1, p0, v0, v2}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_2
    instance-of v1, v0, Li8/l1;

    if-eqz v1, :cond_3

    check-cast v0, Li8/l1;

    invoke-interface {v0}, Li8/l1;->d()Li8/b2;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Ln8/s;->q()Z

    :cond_3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Li8/x1;->z0()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Li8/n0;->b(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Ly7/p<",
            "-TR;-",
            "Lq7/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, Li8/q1$a;->b(Li8/q1;Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final u0(Li8/r;)V
    .locals 1

    sget-object v0, Li8/x1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method protected final w(Lq7/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    :cond_0
    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Li8/l1;

    if-nez v1, :cond_2

    instance-of p1, v0, Li8/z;

    if-nez p1, :cond_1

    invoke-static {v0}, Li8/y1;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    check-cast v0, Li8/z;

    iget-object p1, v0, Li8/z;->a:Ljava/lang/Throwable;

    throw p1

    :cond_2
    invoke-direct {p0, v0}, Li8/x1;->v0(Ljava/lang/Object;)I

    move-result v0

    if-ltz v0, :cond_0

    invoke-direct {p0, p1}, Li8/x1;->x(Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method protected final x0(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;
    .locals 1

    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ljava/util/concurrent/CancellationException;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    new-instance v0, Li8/r1;

    if-nez p2, :cond_1

    invoke-static {p0}, Li8/x1;->f(Li8/x1;)Ljava/lang/String;

    move-result-object p2

    :cond_1
    invoke-direct {v0, p2, p1, p0}, Li8/r1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Li8/q1;)V

    :cond_2
    return-object v0
.end method

.method public final z(Ljava/lang/Throwable;)Z
    .locals 0

    invoke-virtual {p0, p1}, Li8/x1;->A(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final z0()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Li8/x1;->k0()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object v1

    invoke-direct {p0, v1}, Li8/x1;->w0(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
