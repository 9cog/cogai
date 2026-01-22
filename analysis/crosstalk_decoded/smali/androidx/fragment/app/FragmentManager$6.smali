.class Landroidx/fragment/app/FragmentManager$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/j;


# instance fields
.field final synthetic e:Ljava/lang/String;

.field final synthetic f:Landroidx/fragment/app/k0;

.field final synthetic g:Landroidx/lifecycle/g;

.field final synthetic h:Landroidx/fragment/app/f0;


# virtual methods
.method public g(Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V
    .locals 2

    sget-object p1, Landroidx/lifecycle/g$a;->ON_START:Landroidx/lifecycle/g$a;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Landroidx/fragment/app/FragmentManager$6;->h:Landroidx/fragment/app/f0;

    invoke-static {p1}, Landroidx/fragment/app/f0;->f(Landroidx/fragment/app/f0;)Ljava/util/Map;

    move-result-object p1

    iget-object v0, p0, Landroidx/fragment/app/FragmentManager$6;->e:Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/fragment/app/FragmentManager$6;->f:Landroidx/fragment/app/k0;

    iget-object v1, p0, Landroidx/fragment/app/FragmentManager$6;->e:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroidx/fragment/app/k0;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object p1, p0, Landroidx/fragment/app/FragmentManager$6;->h:Landroidx/fragment/app/f0;

    iget-object v0, p0, Landroidx/fragment/app/FragmentManager$6;->e:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroidx/fragment/app/f0;->t(Ljava/lang/String;)V

    :cond_0
    sget-object p1, Landroidx/lifecycle/g$a;->ON_DESTROY:Landroidx/lifecycle/g$a;

    if-ne p2, p1, :cond_1

    iget-object p1, p0, Landroidx/fragment/app/FragmentManager$6;->g:Landroidx/lifecycle/g;

    invoke-virtual {p1, p0}, Landroidx/lifecycle/g;->c(Landroidx/lifecycle/k;)V

    iget-object p1, p0, Landroidx/fragment/app/FragmentManager$6;->h:Landroidx/fragment/app/f0;

    invoke-static {p1}, Landroidx/fragment/app/f0;->g(Landroidx/fragment/app/f0;)Ljava/util/Map;

    move-result-object p1

    iget-object p2, p0, Landroidx/fragment/app/FragmentManager$6;->e:Ljava/lang/String;

    invoke-interface {p1, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method
