.class public Lme/carda/awesome_notifications/core/managers/LifeCycleManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/k;


# static fields
.field protected static i:Lme/carda/awesome_notifications/core/enumerators/k;

.field static j:Lme/carda/awesome_notifications/core/managers/LifeCycleManager;


# instance fields
.field e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld9/d;",
            ">;"
        }
    .end annotation
.end field

.field f:Z

.field g:Z

.field h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    sput-object v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i:Lme/carda/awesome_notifications/core/enumerators/k;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->e:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->f:Z

    iput-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->g:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->h:Z

    return-void
.end method

.method public static a()Lme/carda/awesome_notifications/core/enumerators/k;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i:Lme/carda/awesome_notifications/core/enumerators/k;

    return-object v0
.end method

.method public static c()Lme/carda/awesome_notifications/core/managers/LifeCycleManager;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->j:Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    if-nez v0, :cond_0

    new-instance v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    invoke-direct {v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;-><init>()V

    sput-object v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->j:Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    :cond_0
    sget-object v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->j:Lme/carda/awesome_notifications/core/managers/LifeCycleManager;

    return-object v0
.end method


# virtual methods
.method public d(Lme/carda/awesome_notifications/core/enumerators/k;)V
    .locals 2

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld9/d;

    invoke-interface {v1, p1}, Ld9/d;->b(Lme/carda/awesome_notifications/core/enumerators/k;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public e()V
    .locals 2

    iget-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->f:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->f:Z

    invoke-static {}, Landroidx/lifecycle/w;->l()Landroidx/lifecycle/l;

    move-result-object v0

    invoke-interface {v0}, Landroidx/lifecycle/l;->getLifecycle()Landroidx/lifecycle/g;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/g;->a(Landroidx/lifecycle/k;)V

    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "LifeCycleManager"

    const-string v1, "LiceCycleManager listener successfully attached to Android"

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public f(Ld9/d;)Lme/carda/awesome_notifications/core/managers/LifeCycleManager;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public h(Ld9/d;)Lme/carda/awesome_notifications/core/managers/LifeCycleManager;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public i(Lme/carda/awesome_notifications/core/enumerators/k;)V
    .locals 2

    sget-object v0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i:Lme/carda/awesome_notifications/core/enumerators/k;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iget-boolean v1, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->g:Z

    if-nez v1, :cond_2

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/k;->Foreground:Lme/carda/awesome_notifications/core/enumerators/k;

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    :goto_1
    iput-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->g:Z

    sput-object p1, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {p0, p1}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->d(Lme/carda/awesome_notifications/core/enumerators/k;)V

    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "App is now "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "LifeCycleManager"

    invoke-static {v0, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public onCreated()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_CREATE:Landroidx/lifecycle/g$a;
    .end annotation

    iget-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->g:Z

    if-eqz v0, :cond_0

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Background:Lme/carda/awesome_notifications/core/enumerators/k;

    goto :goto_0

    :cond_0
    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    :goto_0
    invoke-virtual {p0, v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i(Lme/carda/awesome_notifications/core/enumerators/k;)V

    return-void
.end method

.method public onDestroyed()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_DESTROY:Landroidx/lifecycle/g$a;
    .end annotation

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {p0, v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i(Lme/carda/awesome_notifications/core/enumerators/k;)V

    return-void
.end method

.method public onPaused()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_PAUSE:Landroidx/lifecycle/g$a;
    .end annotation

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Foreground:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {p0, v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i(Lme/carda/awesome_notifications/core/enumerators/k;)V

    return-void
.end method

.method public onResumed()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_RESUME:Landroidx/lifecycle/g$a;
    .end annotation

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Foreground:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {p0, v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i(Lme/carda/awesome_notifications/core/enumerators/k;)V

    return-void
.end method

.method public onStarted()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_START:Landroidx/lifecycle/g$a;
    .end annotation

    iget-boolean v0, p0, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->g:Z

    if-eqz v0, :cond_0

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Background:Lme/carda/awesome_notifications/core/enumerators/k;

    goto :goto_0

    :cond_0
    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    :goto_0
    invoke-virtual {p0, v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i(Lme/carda/awesome_notifications/core/enumerators/k;)V

    return-void
.end method

.method public onStopped()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_STOP:Landroidx/lifecycle/g$a;
    .end annotation

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/k;->Background:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {p0, v0}, Lme/carda/awesome_notifications/core/managers/LifeCycleManager;->i(Lme/carda/awesome_notifications/core/enumerators/k;)V

    return-void
.end method
