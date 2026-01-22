.class public Landroidx/core/view/p;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/p$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Runnable;

.field private final b:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Landroidx/core/view/e0;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/core/view/e0;",
            "Landroidx/core/view/p$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/core/view/p;->c:Ljava/util/Map;

    iput-object p1, p0, Landroidx/core/view/p;->a:Ljava/lang/Runnable;

    return-void
.end method

.method public static synthetic a(Landroidx/core/view/p;Landroidx/lifecycle/g$b;Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/core/view/p;->g(Landroidx/lifecycle/g$b;Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V

    return-void
.end method

.method public static synthetic b(Landroidx/core/view/p;Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/core/view/p;->f(Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V

    return-void
.end method

.method private synthetic f(Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V
    .locals 0

    sget-object p2, Landroidx/lifecycle/g$a;->ON_DESTROY:Landroidx/lifecycle/g$a;

    if-ne p3, p2, :cond_0

    invoke-virtual {p0, p1}, Landroidx/core/view/p;->l(Landroidx/core/view/e0;)V

    :cond_0
    return-void
.end method

.method private synthetic g(Landroidx/lifecycle/g$b;Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V
    .locals 0

    invoke-static {p1}, Landroidx/lifecycle/g$a;->m(Landroidx/lifecycle/g$b;)Landroidx/lifecycle/g$a;

    move-result-object p3

    if-ne p4, p3, :cond_0

    invoke-virtual {p0, p2}, Landroidx/core/view/p;->c(Landroidx/core/view/e0;)V

    goto :goto_0

    :cond_0
    sget-object p3, Landroidx/lifecycle/g$a;->ON_DESTROY:Landroidx/lifecycle/g$a;

    if-ne p4, p3, :cond_1

    invoke-virtual {p0, p2}, Landroidx/core/view/p;->l(Landroidx/core/view/e0;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Landroidx/lifecycle/g$a;->i(Landroidx/lifecycle/g$b;)Landroidx/lifecycle/g$a;

    move-result-object p1

    if-ne p4, p1, :cond_2

    iget-object p1, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/core/view/p;->a:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public c(Landroidx/core/view/e0;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/core/view/p;->a:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public d(Landroidx/core/view/e0;Landroidx/lifecycle/l;)V
    .locals 3

    invoke-virtual {p0, p1}, Landroidx/core/view/p;->c(Landroidx/core/view/e0;)V

    invoke-interface {p2}, Landroidx/lifecycle/l;->getLifecycle()Landroidx/lifecycle/g;

    move-result-object p2

    iget-object v0, p0, Landroidx/core/view/p;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/core/view/p$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/core/view/p$a;->a()V

    :cond_0
    new-instance v0, Landroidx/core/view/n;

    invoke-direct {v0, p0, p1}, Landroidx/core/view/n;-><init>(Landroidx/core/view/p;Landroidx/core/view/e0;)V

    iget-object v1, p0, Landroidx/core/view/p;->c:Ljava/util/Map;

    new-instance v2, Landroidx/core/view/p$a;

    invoke-direct {v2, p2, v0}, Landroidx/core/view/p$a;-><init>(Landroidx/lifecycle/g;Landroidx/lifecycle/j;)V

    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public e(Landroidx/core/view/e0;Landroidx/lifecycle/l;Landroidx/lifecycle/g$b;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    invoke-interface {p2}, Landroidx/lifecycle/l;->getLifecycle()Landroidx/lifecycle/g;

    move-result-object p2

    iget-object v0, p0, Landroidx/core/view/p;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/core/view/p$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/core/view/p$a;->a()V

    :cond_0
    new-instance v0, Landroidx/core/view/o;

    invoke-direct {v0, p0, p3, p1}, Landroidx/core/view/o;-><init>(Landroidx/core/view/p;Landroidx/lifecycle/g$b;Landroidx/core/view/e0;)V

    iget-object p3, p0, Landroidx/core/view/p;->c:Ljava/util/Map;

    new-instance v1, Landroidx/core/view/p$a;

    invoke-direct {v1, p2, v0}, Landroidx/core/view/p$a;-><init>(Landroidx/lifecycle/g;Landroidx/lifecycle/j;)V

    invoke-interface {p3, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public h(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/core/view/e0;

    invoke-interface {v1, p1, p2}, Landroidx/core/view/e0;->c(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public i(Landroid/view/Menu;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/core/view/e0;

    invoke-interface {v1, p1}, Landroidx/core/view/e0;->b(Landroid/view/Menu;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public j(Landroid/view/MenuItem;)Z
    .locals 2

    iget-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/core/view/e0;

    invoke-interface {v1, p1}, Landroidx/core/view/e0;->a(Landroid/view/MenuItem;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public k(Landroid/view/Menu;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/core/view/e0;

    invoke-interface {v1, p1}, Landroidx/core/view/e0;->d(Landroid/view/Menu;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public l(Landroidx/core/view/e0;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/view/p;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/core/view/p;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/core/view/p$a;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/core/view/p$a;->a()V

    :cond_0
    iget-object p1, p0, Landroidx/core/view/p;->a:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method
