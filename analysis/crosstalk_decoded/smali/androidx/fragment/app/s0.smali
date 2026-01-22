.class Landroidx/fragment/app/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/f;
.implements Lv1/d;
.implements Landroidx/lifecycle/k0;


# instance fields
.field private final e:Landroidx/fragment/app/Fragment;

.field private final f:Landroidx/lifecycle/j0;

.field private final g:Ljava/lang/Runnable;

.field private h:Landroidx/lifecycle/g0$b;

.field private i:Landroidx/lifecycle/m;

.field private j:Lv1/c;


# direct methods
.method constructor <init>(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/j0;Ljava/lang/Runnable;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    iput-object v0, p0, Landroidx/fragment/app/s0;->j:Lv1/c;

    iput-object p1, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    iput-object p2, p0, Landroidx/fragment/app/s0;->f:Landroidx/lifecycle/j0;

    iput-object p3, p0, Landroidx/fragment/app/s0;->g:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method a(Landroidx/lifecycle/g$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/m;->h(Landroidx/lifecycle/g$a;)V

    return-void
.end method

.method b()V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/lifecycle/m;

    invoke-direct {v0, p0}, Landroidx/lifecycle/m;-><init>(Landroidx/lifecycle/l;)V

    iput-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    invoke-static {p0}, Lv1/c;->a(Lv1/d;)Lv1/c;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/s0;->j:Lv1/c;

    invoke-virtual {v0}, Lv1/c;->c()V

    iget-object v0, p0, Landroidx/fragment/app/s0;->g:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_0
    return-void
.end method

.method c()Z
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method d(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s0;->j:Lv1/c;

    invoke-virtual {v0, p1}, Lv1/c;->d(Landroid/os/Bundle;)V

    return-void
.end method

.method e(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s0;->j:Lv1/c;

    invoke-virtual {v0, p1}, Lv1/c;->e(Landroid/os/Bundle;)V

    return-void
.end method

.method f(Landroidx/lifecycle/g$b;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/m;->m(Landroidx/lifecycle/g$b;)V

    return-void
.end method

.method public getDefaultViewModelCreationExtras()Lp1/a;
    .locals 3

    iget-object v0, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->M1()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_1

    instance-of v1, v0, Landroid/app/Application;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Application;

    goto :goto_1

    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_1
    new-instance v1, Lp1/d;

    invoke-direct {v1}, Lp1/d;-><init>()V

    if-eqz v0, :cond_2

    sget-object v2, Landroidx/lifecycle/g0$a;->g:Lp1/a$b;

    invoke-virtual {v1, v2, v0}, Lp1/d;->c(Lp1/a$b;Ljava/lang/Object;)V

    :cond_2
    sget-object v0, Landroidx/lifecycle/a0;->a:Lp1/a$b;

    iget-object v2, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v1, v0, v2}, Lp1/d;->c(Lp1/a$b;Ljava/lang/Object;)V

    sget-object v0, Landroidx/lifecycle/a0;->b:Lp1/a$b;

    invoke-virtual {v1, v0, p0}, Lp1/d;->c(Lp1/a$b;Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->P()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_3

    sget-object v0, Landroidx/lifecycle/a0;->c:Lp1/a$b;

    iget-object v2, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->P()Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lp1/d;->c(Lp1/a$b;Ljava/lang/Object;)V

    :cond_3
    return-object v1
.end method

.method public getDefaultViewModelProviderFactory()Landroidx/lifecycle/g0$b;
    .locals 4

    iget-object v0, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/g0$b;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->a0:Landroidx/lifecycle/g0$b;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iput-object v0, p0, Landroidx/fragment/app/s0;->h:Landroidx/lifecycle/g0$b;

    return-object v0

    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/s0;->h:Landroidx/lifecycle/g0$b;

    if-nez v0, :cond_3

    const/4 v0, 0x0

    iget-object v1, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->M1()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    :goto_0
    instance-of v2, v1, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_2

    instance-of v2, v1, Landroid/app/Application;

    if-eqz v2, :cond_1

    move-object v0, v1

    check-cast v0, Landroid/app/Application;

    goto :goto_1

    :cond_1
    check-cast v1, Landroid/content/ContextWrapper;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    goto :goto_0

    :cond_2
    :goto_1
    new-instance v1, Landroidx/lifecycle/d0;

    iget-object v2, p0, Landroidx/fragment/app/s0;->e:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->P()Landroid/os/Bundle;

    move-result-object v3

    invoke-direct {v1, v0, v2, v3}, Landroidx/lifecycle/d0;-><init>(Landroid/app/Application;Lv1/d;Landroid/os/Bundle;)V

    iput-object v1, p0, Landroidx/fragment/app/s0;->h:Landroidx/lifecycle/g0$b;

    :cond_3
    iget-object v0, p0, Landroidx/fragment/app/s0;->h:Landroidx/lifecycle/g0$b;

    return-object v0
.end method

.method public getLifecycle()Landroidx/lifecycle/g;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/s0;->b()V

    iget-object v0, p0, Landroidx/fragment/app/s0;->i:Landroidx/lifecycle/m;

    return-object v0
.end method

.method public getSavedStateRegistry()Landroidx/savedstate/a;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/s0;->b()V

    iget-object v0, p0, Landroidx/fragment/app/s0;->j:Lv1/c;

    invoke-virtual {v0}, Lv1/c;->b()Landroidx/savedstate/a;

    move-result-object v0

    return-object v0
.end method

.method public getViewModelStore()Landroidx/lifecycle/j0;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/s0;->b()V

    iget-object v0, p0, Landroidx/fragment/app/s0;->f:Landroidx/lifecycle/j0;

    return-object v0
.end method
