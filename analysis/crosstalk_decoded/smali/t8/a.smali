.class public Lt8/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld9/e;
.implements Ld9/a;
.implements Ld9/d;


# static fields
.field public static h:Ljava/lang/Boolean;

.field public static i:Ljava/lang/Class;

.field public static j:Ljava/lang/Class;

.field public static k:Ljava/lang/Class;

.field public static l:Ljava/lang/Class;

.field private static m:Ljava/lang/String;

.field public static n:Lt8/b;

.field public static o:Z

.field static p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld9/e;",
            ">;"
        }
    .end annotation
.end field

.field static q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld9/a;",
            ">;"
        }
    .end annotation
.end field

.field static r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld9/b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lk9/o;

.field private c:Ljava/lang/Long;

.field private d:Ljava/lang/Long;

.field private e:Ljava/lang/Long;

.field private f:Ljava/lang/Long;

.field private g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sput-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    const-class v0, Lv8/e;

    sput-object v0, Lt8/a;->i:Ljava/lang/Class;

    const-class v0, Lv8/d;

    sput-object v0, Lt8/a;->j:Ljava/lang/Class;

    const-class v0, Lv8/g;

    sput-object v0, Lt8/a;->k:Ljava/lang/Class;

    const/4 v0, 0x0

    sput-boolean v0, Lt8/a;->o:Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lt8/a;->p:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lt8/a;->q:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lt8/a;->r:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lt8/a;->c:Ljava/lang/Long;

    iput-object v0, p0, Lt8/a;->d:Ljava/lang/Long;

    iput-object v0, p0, Lt8/a;->e:Ljava/lang/Long;

    iput-object v0, p0, Lt8/a;->f:Ljava/lang/Long;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lt8/a;->g:Z

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    invoke-virtual {p0, p1}, Lt8/a;->P(Landroid/content/Context;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    sput-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v0

    iput-object v0, p0, Lt8/a;->b:Lk9/o;

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->c()Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->f(Ld9/d;)Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    move-result-object v0

    invoke-virtual {v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->e()V

    invoke-static {p1}, Lt8/a;->N(Landroid/content/Context;)V

    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lx8/d;->h0(Landroid/content/Context;)Lx8/d;

    move-result-object v0

    new-instance v1, Landroid/support/v4/media/session/MediaSessionCompat;

    const-string v2, "PUSH_MEDIA"

    invoke-direct {v1, p1, v2}, Landroid/support/v4/media/session/MediaSessionCompat;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lx8/d;->O(Landroid/support/v4/media/session/MediaSessionCompat;)Lx8/d;

    return-void
.end method

.method public static D()Lme/carda/awesome_notifications/core/enumerators/k;
    .locals 1

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->a()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v0

    return-object v0
.end method

.method public static K(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lt8/a;->m:Ljava/lang/String;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lt8/a;->m:Ljava/lang/String;

    :cond_0
    sget-object p0, Lt8/a;->m:Ljava/lang/String;

    return-object p0
.end method

.method public static N(Landroid/content/Context;)V
    .locals 4

    sget-boolean v0, Lt8/a;->o:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lg9/a;->h:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lg9/a;->h:Ljava/util/Map;

    sget-object v1, Lt8/c;->a:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_1
    sget-object v0, Lt8/a;->n:Lt8/b;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p0}, Lt8/b;->a(Landroid/content/Context;)V

    const/4 p0, 0x1

    sput-boolean p0, Lt8/a;->o:Z

    return-void

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p0

    const-string v0, "AwesomeNotifications"

    const-string v1, "CLASS_NOT_FOUND"

    const-string v2, "Awesome\'s plugin extension reference was not found."

    const-string v3, "initialization.awesomeNotifications.extensions"

    invoke-virtual {p0, v0, v1, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p0

    throw p0
.end method

.method private S(Ljava/lang/String;Lh9/a;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Lt8/a;->T(Ljava/lang/String;Lh9/a;)V

    sget-object v0, Lt8/a;->q:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld9/a;

    invoke-interface {v1, p1, p2}, Ld9/a;->d(Ljava/lang/String;Lh9/a;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private T(Ljava/lang/String;Lh9/a;)V
    .locals 3

    sget-object v0, Lt8/a;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld9/b;

    invoke-virtual {p2}, Lh9/a;->P()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v1, p1, v2}, Ld9/b;->a(Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private U(Ljava/lang/String;Lh9/b;)V
    .locals 3

    sget-object v0, Lt8/a;->r:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld9/b;

    invoke-virtual {p2}, Lh9/b;->P()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v1, p1, v2}, Ld9/b;->a(Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private V(Ljava/lang/String;Lh9/b;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Lt8/a;->U(Ljava/lang/String;Lh9/b;)V

    sget-object v0, Lt8/a;->p:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld9/e;

    invoke-interface {v1, p1, p2}, Ld9/e;->c(Ljava/lang/String;Lh9/b;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private a0(Landroid/content/Context;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_0

    check-cast v1, Ljava/util/Map;

    new-instance v2, Lg9/e;

    invoke-direct {v2}, Lg9/e;-><init>()V

    invoke-virtual {v2, v1}, Lg9/e;->S(Ljava/util/Map;)Lg9/e;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Invalid channel group: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1}, Lk9/j;->g(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "AwesomeNotifications"

    const-string v1, "INITIALIZATION_EXCEPTION"

    const-string v2, "arguments.invalid.channelGroup.data"

    invoke-virtual {p1, v0, v1, p2, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_2
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg9/e;

    invoke-static {p1, v0}, Lf9/d;->b(Landroid/content/Context;Lg9/e;)V

    goto :goto_1

    :cond_3
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object p2

    invoke-virtual {p2, p1}, Lf9/e;->c(Landroid/content/Context;)V

    return-void
.end method

.method private b0(Landroid/content/Context;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v1, 0x0

    const/4 v2, 0x0

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/util/Map;

    if-eqz v4, :cond_3

    move-object v2, v3

    check-cast v2, Ljava/util/Map;

    new-instance v4, Lg9/f;

    invoke-direct {v4}, Lg9/f;-><init>()V

    invoke-virtual {v4, v2}, Lg9/f;->T(Ljava/util/Map;)Lg9/f;

    move-result-object v4

    const-string v5, "forceUpdate"

    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v5, 0x1

    goto :goto_1

    :cond_1
    const/4 v5, 0x0

    :goto_1
    if-eqz v4, :cond_2

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v2, v5

    goto :goto_2

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Invalid channel: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, Lk9/j;->g(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "AwesomeNotifications"

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "arguments.invalid.channel.data"

    invoke-virtual {p1, v0, v1, p2, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_3
    :goto_2
    instance-of v4, v3, Lg9/f;

    if-eqz v4, :cond_0

    check-cast v3, Lg9/f;

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object p2

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg9/f;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {p2, p1, v1, v3, v4}, Lf9/e;->o(Landroid/content/Context;Lg9/f;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lf9/e;

    goto :goto_3

    :cond_5
    invoke-virtual {p2, p1}, Lf9/e;->c(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    invoke-static {}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->c()Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->h(Ld9/d;)Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    return-void
.end method

.method public B()Ljava/lang/Long;
    .locals 2

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/g;->b(Landroid/content/Context;)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method public C()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->h()Ljava/util/Collection;

    move-result-object v0

    return-object v0
.end method

.method public E(Ljava/lang/String;Ly8/b;)V
    .locals 2

    new-instance v0, La9/a;

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1, p1, p2}, La9/a;-><init>(Landroid/content/Context;Ljava/lang/String;Ly8/b;)V

    invoke-virtual {v0}, Lj9/g;->b()V

    return-void
.end method

.method public F()I
    .locals 2

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/b;->b(Landroid/content/Context;)I

    move-result v0

    return v0
.end method

.method public G(Z)Lh9/a;
    .locals 3

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v0

    invoke-virtual {v0}, Lf9/a;->e()Lh9/a;

    move-result-object v0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    if-nez v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    iget-object p1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v1

    iget-object v2, v0, Lg9/g;->k:Ljava/lang/Integer;

    invoke-virtual {v1, p1, v2}, Lf9/a;->h(Landroid/content/Context;Ljava/lang/Integer;)Z

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v1

    invoke-virtual {v1, p1}, Lf9/a;->d(Landroid/content/Context;)Z

    return-object v0
.end method

.method public H()Ljava/lang/String;
    .locals 1

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0}, Lk9/d;->h()Ljava/util/TimeZone;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public I()Ljava/lang/String;
    .locals 2

    invoke-static {}, Lf9/k;->a()Lf9/k;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/k;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public J(Lg9/m;Ljava/util/Calendar;)Ljava/util/Calendar;
    .locals 0

    invoke-virtual {p1, p2}, Lg9/m;->S(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object p1

    return-object p1
.end method

.method public L()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0}, Lk9/d;->k()Ljava/util/TimeZone;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public M()I
    .locals 2

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/b;->d(Landroid/content/Context;)I

    move-result v0

    return v0
.end method

.method public O(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Long;",
            "Z)V"
        }
    .end annotation

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object v1

    invoke-virtual {v1, v0, p1}, Lf9/g;->k(Landroid/content/Context;Ljava/lang/String;)Z

    invoke-static {v0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object p1

    invoke-virtual {p1, v0, p4}, Lf9/g;->j(Landroid/content/Context;Ljava/lang/Long;)Z

    invoke-static {v0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object p1

    invoke-virtual {p1, v0}, Lf9/g;->a(Landroid/content/Context;)V

    invoke-static {p3}, Lk9/k;->a(Ljava/util/List;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-direct {p0, p1, p3}, Lt8/a;->a0(Landroid/content/Context;Ljava/util/List;)V

    :cond_0
    invoke-static {p2}, Lk9/k;->a(Ljava/util/List;)Z

    move-result p1

    const-string p3, "AwesomeNotifications"

    if-nez p1, :cond_3

    invoke-direct {p0, v0, p2}, Lt8/a;->b0(Landroid/content/Context;Ljava/util/List;)V

    if-eqz p5, :cond_1

    invoke-virtual {p0, v0}, Lt8/a;->P(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    sput-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-static {v0}, Lj9/e;->s(Landroid/content/Context;)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "Awesome Notifications initialized"

    invoke-static {p3, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "INITIALIZATION_EXCEPTION"

    const-string p4, "At least one channel is required"

    const-string p5, "arguments.required.channelList"

    invoke-virtual {p1, p3, p2, p4, p5}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public P(Landroid/content/Context;)Z
    .locals 0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public Q(I)Z
    .locals 1

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->k(Landroid/content/Context;)Lme/carda/awesome_notifications/core/managers/StatusBarManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lme/carda/awesome_notifications/core/managers/StatusBarManager;->p(I)Z

    move-result p1

    return p1
.end method

.method public R()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lg9/l;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lj9/e;->s(Landroid/content/Context;)V

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lf9/r;->n(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public W(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/e;->k(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/e;->c(Landroid/content/Context;)V

    return p1
.end method

.method public X(Landroid/app/Activity;Ljava/lang/String;Ljava/util/List;Ly8/d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ly8/d;",
            ")V"
        }
    .end annotation

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Landroid/content/Context;

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lf9/o;->s(Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    return-void
.end method

.method public Y()V
    .locals 2

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/b;->h(Landroid/content/Context;)V

    return-void
.end method

.method public Z(Lg9/f;Z)Z
    .locals 3

    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v0, v1, p1, v2, p2}, Lf9/e;->o(Landroid/content/Context;Lg9/f;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lf9/e;

    move-result-object p1

    iget-object p2, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/content/Context;

    invoke-virtual {p1, p2}, Lf9/e;->c(Landroid/content/Context;)V

    const/4 p1, 0x1

    return p1
.end method

.method public a(Ljava/lang/String;Lh9/a;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public b(Lme/carda/awesome_notifications/core/enumerators/k;)V
    .locals 2

    iget-boolean v0, p0, Lt8/a;->g:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lt8/a$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object p1

    const/16 v0, 0x65

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1}, Lf9/o;->l(I[Ljava/lang/String;[I)Z

    :goto_0
    return-void
.end method

.method public c(Ljava/lang/String;Lh9/b;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lt8/a;->V(Ljava/lang/String;Lh9/b;)V

    return-void
.end method

.method public c0(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 9

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/content/Context;

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lf9/g;->f(Landroid/content/Context;)Lf9/g;

    move-result-object v0

    iput-object p1, p0, Lt8/a;->c:Ljava/lang/Long;

    iput-object p2, p0, Lt8/a;->d:Ljava/lang/Long;

    iput-object p3, p0, Lt8/a;->e:Ljava/lang/Long;

    iput-object p4, p0, Lt8/a;->f:Ljava/lang/Long;

    invoke-virtual {v0, v2, p1}, Lf9/g;->i(Landroid/content/Context;Ljava/lang/Long;)Z

    invoke-virtual {v0, v2, p2}, Lf9/g;->m(Landroid/content/Context;Ljava/lang/Long;)Z

    invoke-virtual {v0, v2, p3}, Lf9/g;->h(Landroid/content/Context;Ljava/lang/Long;)Z

    invoke-virtual {v0, v2, p4}, Lf9/g;->l(Landroid/content/Context;Ljava/lang/Long;)Z

    invoke-virtual {v0, v2}, Lf9/g;->a(Landroid/content/Context;)V

    invoke-static {}, Lf9/l;->b()Lf9/l;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    const/4 p1, 0x1

    const/4 v0, 0x0

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    if-eqz v7, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    cmp-long p2, v7, v5

    if-eqz p2, :cond_1

    const/4 v4, 0x1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    cmp-long v7, p2, v5

    if-eqz v7, :cond_2

    const/4 p2, 0x1

    goto :goto_2

    :cond_2
    const/4 p2, 0x0

    :goto_2
    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    move-result-wide p3

    cmp-long v7, p3, v5

    if-eqz v7, :cond_3

    const/4 v6, 0x1

    goto :goto_3

    :cond_3
    const/4 v6, 0x0

    :goto_3
    move v5, p2

    invoke-virtual/range {v1 .. v6}, Lf9/l;->c(Landroid/content/Context;ZZZZ)V

    return-void
.end method

.method public d(Ljava/lang/String;Lh9/a;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lt8/a;->S(Ljava/lang/String;Lh9/a;)V

    return-void
.end method

.method public d0(Ljava/lang/Integer;)V
    .locals 2

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, v1, p1}, Lf9/b;->i(Landroid/content/Context;I)V

    return-void
.end method

.method public e()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/o;->b(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public e0(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/k;->a()Lf9/k;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/k;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public f(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1, p2}, Lf9/o;->c(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public f0(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1, p2}, Lf9/o;->v(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public g(Ld9/b;)V
    .locals 1

    iget-boolean v0, p0, Lt8/a;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lt8/a;->g:Z

    invoke-virtual {p0, p1}, Lt8/a;->l0(Ld9/b;)Lt8/a;

    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object p1

    invoke-virtual {p1, p0}, Lv8/b;->n(Ld9/a;)Lv8/b;

    move-result-object p1

    invoke-virtual {p1, p0}, Lv8/b;->o(Ld9/e;)Lv8/b;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Awesome notifications ("

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") attached to activity"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "AwesomeNotifications"

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public g0(Ly8/d;)V
    .locals 2

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/o;->y(Landroid/content/Context;Ly8/d;)V

    return-void
.end method

.method public h()V
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/c;->a(Landroid/content/Context;)V

    return-void
.end method

.method public h0(Ljava/lang/String;Ly8/d;)V
    .locals 2

    iget-object v0, p0, Lt8/a;->b:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object p1

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {p1, v0, p2}, Lf9/o;->z(Landroid/content/Context;Ly8/d;)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1, p2}, Lf9/o;->x(Landroid/content/Context;Ljava/lang/String;Ly8/d;)V

    :goto_0
    return-void
.end method

.method public i()V
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/c;->b(Landroid/content/Context;)V

    return-void
.end method

.method public i0(Ly8/d;)V
    .locals 2

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/o;->A(Landroid/content/Context;Ly8/d;)V

    return-void
.end method

.method public j(Ljava/lang/Integer;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->c(Landroid/content/Context;Ljava/lang/Integer;)Z

    move-result p1

    return p1
.end method

.method public j0(Lg9/l;Lme/carda/awesome_notifications/core/enumerators/d;Lme/carda/awesome_notifications/core/enumerators/c;)V
    .locals 1

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0, p1, p2, p3}, Lme/carda/awesome_notifications/core/services/ForegroundService;->b(Landroid/content/Context;Lg9/l;Lme/carda/awesome_notifications/core/enumerators/d;Lme/carda/awesome_notifications/core/enumerators/c;)V

    return-void
.end method

.method public k(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->d(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public k0(Ljava/lang/Integer;)V
    .locals 0

    invoke-static {p1}, Lme/carda/awesome_notifications/core/services/ForegroundService;->c(Ljava/lang/Integer;)V

    return-void
.end method

.method public l(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public l0(Ld9/b;)Lt8/a;
    .locals 1

    sget-object v0, Lt8/a;->r:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public m(Ljava/lang/Integer;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->f(Landroid/content/Context;Ljava/lang/Integer;)Z

    move-result p1

    return p1
.end method

.method public m0(Ld9/b;)Lt8/a;
    .locals 1

    sget-object v0, Lt8/a;->r:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public n(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->g(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public o(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->h(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public p(Landroid/app/Activity;)Z
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lt8/a;->r(Landroid/content/Intent;Z)Z

    move-result p1

    return p1
.end method

.method public q(Landroid/content/Intent;)Z
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lt8/a;->r(Landroid/content/Intent;Z)Z

    move-result p1

    return p1
.end method

.method public r(Landroid/content/Intent;Z)Z
    .locals 4

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    return v0

    :cond_1
    const-string v2, "SELECT_NOTIFICATION"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const-string v3, "ACTION_NOTIFICATION"

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    :cond_2
    const/4 v0, 0x1

    :cond_3
    if-eqz v0, :cond_4

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-static {v1, p1, p2}, Lv8/e;->d(Landroid/content/Context;Landroid/content/Intent;Z)V

    :cond_4
    return v0
.end method

.method public s()V
    .locals 2

    invoke-static {}, Lf9/a;->f()Lf9/a;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/a;->i(Landroid/content/Context;)Z

    return-void
.end method

.method public t(Lg9/l;Ly8/c;)V
    .locals 8

    invoke-static {}, Lf9/o;->e()Lf9/o;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/o;->b(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lg9/l;->l:Lg9/m;

    if-nez v0, :cond_0

    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    invoke-static {}, Lx8/d;->n()Lx8/d;

    move-result-object v2

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/o;->Local:Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-static {}, Lt8/a;->D()Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v4

    const/4 v6, 0x0

    move-object v5, p1

    move-object v7, p2

    invoke-static/range {v1 .. v7}, Lj9/f;->m(Landroid/content/Context;Lx8/d;Lme/carda/awesome_notifications/core/enumerators/o;Lme/carda/awesome_notifications/core/enumerators/k;Lg9/l;Landroid/content/Intent;Ly8/c;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/o;->Schedule:Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-static {v0, v1, p1, p2}, Lj9/e;->u(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/o;Lg9/l;Ly8/c;)V

    :goto_0
    return-void

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "AwesomeNotifications"

    const-string v0, "INSUFFICIENT_PERMISSIONS"

    const-string v1, "Notifications are disabled"

    const-string v2, "insufficientPermissions.global"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public u()I
    .locals 2

    invoke-static {}, Lf9/b;->c()Lf9/b;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/b;->a(Landroid/content/Context;)I

    move-result v0

    return v0
.end method

.method public v(Ld9/b;)V
    .locals 1

    iget-boolean v0, p0, Lt8/a;->g:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lt8/a;->g:Z

    invoke-virtual {p0, p1}, Lt8/a;->m0(Ld9/b;)Lt8/a;

    invoke-static {}, Lv8/b;->c()Lv8/b;

    move-result-object p1

    invoke-virtual {p1, p0}, Lv8/b;->q(Ld9/e;)Lv8/b;

    move-result-object p1

    invoke-virtual {p1, p0}, Lv8/b;->p(Ld9/a;)Lv8/b;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Awesome notifications ("

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") detached from activity"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "AwesomeNotifications"

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public w()V
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lf9/c;->i(Landroid/content/Context;)V

    return-void
.end method

.method public x(Ljava/lang/Integer;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->j(Landroid/content/Context;Ljava/lang/Integer;)Z

    move-result p1

    return p1
.end method

.method public y(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->k(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public z(Ljava/lang/String;)Z
    .locals 2

    invoke-static {}, Lf9/c;->m()Lf9/c;

    move-result-object v0

    iget-object v1, p0, Lt8/a;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, p1}, Lf9/c;->l(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
