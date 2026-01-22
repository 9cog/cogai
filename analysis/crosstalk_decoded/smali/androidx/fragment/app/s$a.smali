.class Landroidx/fragment/app/s$a;
.super Landroidx/fragment/app/x;
.source "SourceFile"

# interfaces
.implements Landroidx/core/content/h;
.implements Landroidx/core/content/i;
.implements Landroidx/core/app/m1;
.implements Landroidx/core/app/n1;
.implements Landroidx/lifecycle/k0;
.implements Landroidx/activity/v;
.implements Lf/f;
.implements Lv1/d;
.implements Landroidx/fragment/app/j0;
.implements Landroidx/core/view/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/fragment/app/x<",
        "Landroidx/fragment/app/s;",
        ">;",
        "Landroidx/core/content/h;",
        "Landroidx/core/content/i;",
        "Landroidx/core/app/m1;",
        "Landroidx/core/app/n1;",
        "Landroidx/lifecycle/k0;",
        "Landroidx/activity/v;",
        "Lf/f;",
        "Lv1/d;",
        "Landroidx/fragment/app/j0;",
        "Landroidx/core/view/m;"
    }
.end annotation


# instance fields
.field final synthetic j:Landroidx/fragment/app/s;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/s;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-direct {p0, p1}, Landroidx/fragment/app/x;-><init>(Landroidx/fragment/app/s;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/fragment/app/f0;Landroidx/fragment/app/Fragment;)V
    .locals 0

    iget-object p1, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {p1, p2}, Landroidx/fragment/app/s;->onAttachFragment(Landroidx/fragment/app/Fragment;)V

    return-void
.end method

.method public addMenuProvider(Landroidx/core/view/e0;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addMenuProvider(Landroidx/core/view/e0;)V

    return-void
.end method

.method public addOnConfigurationChangedListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnConfigurationChangedListener(Lw0/a;)V

    return-void
.end method

.method public addOnMultiWindowModeChangedListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Landroidx/core/app/t;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnMultiWindowModeChangedListener(Lw0/a;)V

    return-void
.end method

.method public addOnPictureInPictureModeChangedListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Landroidx/core/app/p1;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnPictureInPictureModeChangedListener(Lw0/a;)V

    return-void
.end method

.method public addOnTrimMemoryListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->addOnTrimMemoryListener(Lw0/a;)V

    return-void
.end method

.method public c(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public d()Z
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getActivityResultRegistry()Lf/e;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getActivityResultRegistry()Lf/e;

    move-result-object v0

    return-object v0
.end method

.method public getLifecycle()Landroidx/lifecycle/g;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    iget-object v0, v0, Landroidx/fragment/app/s;->mFragmentLifecycleRegistry:Landroidx/lifecycle/m;

    return-object v0
.end method

.method public getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher;

    move-result-object v0

    return-object v0
.end method

.method public getSavedStateRegistry()Landroidx/savedstate/a;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getSavedStateRegistry()Landroidx/savedstate/a;

    move-result-object v0

    return-object v0
.end method

.method public getViewModelStore()Landroidx/lifecycle/j0;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getViewModelStore()Landroidx/lifecycle/j0;

    move-result-object v0

    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/s;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic i()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/s$a;->o()Landroidx/fragment/app/s;

    move-result-object v0

    return-object v0
.end method

.method public j()Landroid/view/LayoutInflater;
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, v1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    return-object v0
.end method

.method public m()V
    .locals 0

    invoke-virtual {p0}, Landroidx/fragment/app/s$a;->n()V

    return-void
.end method

.method public n()V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->invalidateMenu()V

    return-void
.end method

.method public o()Landroidx/fragment/app/s;
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    return-object v0
.end method

.method public removeMenuProvider(Landroidx/core/view/e0;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeMenuProvider(Landroidx/core/view/e0;)V

    return-void
.end method

.method public removeOnConfigurationChangedListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnConfigurationChangedListener(Lw0/a;)V

    return-void
.end method

.method public removeOnMultiWindowModeChangedListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Landroidx/core/app/t;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnMultiWindowModeChangedListener(Lw0/a;)V

    return-void
.end method

.method public removeOnPictureInPictureModeChangedListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Landroidx/core/app/p1;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnPictureInPictureModeChangedListener(Lw0/a;)V

    return-void
.end method

.method public removeOnTrimMemoryListener(Lw0/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/a<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/fragment/app/s$a;->j:Landroidx/fragment/app/s;

    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->removeOnTrimMemoryListener(Lw0/a;)V

    return-void
.end method
