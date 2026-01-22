.class Lio/flutter/plugin/editing/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le7/s$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/flutter/plugin/editing/k;-><init>(Landroid/view/View;Le7/s;Lio/flutter/plugin/platform/y;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lio/flutter/plugin/editing/k;


# direct methods
.method constructor <init>(Lio/flutter/plugin/editing/k;)V
    .locals 0

    iput-object p1, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->b(Lio/flutter/plugin/editing/k;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/flutter/plugin/editing/k;->E(Landroid/view/View;)V

    return-void
.end method

.method public b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-virtual {v0, p1, p2}, Lio/flutter/plugin/editing/k;->A(Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method public c(IZ)V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0, p1, p2}, Lio/flutter/plugin/editing/k;->h(Lio/flutter/plugin/editing/k;IZ)V

    return-void
.end method

.method public d(DD[D)V
    .locals 6

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-static/range {v0 .. v5}, Lio/flutter/plugin/editing/k;->i(Lio/flutter/plugin/editing/k;DD[D)V

    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->f(Lio/flutter/plugin/editing/k;)V

    return-void
.end method

.method public f(Z)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_2

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->g(Lio/flutter/plugin/editing/k;)Landroid/view/autofill/AutofillManager;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {p1}, Lio/flutter/plugin/editing/k;->g(Lio/flutter/plugin/editing/k;)Landroid/view/autofill/AutofillManager;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/autofill/AutofillManager;->commit()V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {p1}, Lio/flutter/plugin/editing/k;->g(Lio/flutter/plugin/editing/k;)Landroid/view/autofill/AutofillManager;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/autofill/AutofillManager;->cancel()V

    :cond_2
    :goto_0
    return-void
.end method

.method public g()V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-virtual {v0}, Lio/flutter/plugin/editing/k;->l()V

    return-void
.end method

.method public h(ILe7/s$b;)V
    .locals 1

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-virtual {v0, p1, p2}, Lio/flutter/plugin/editing/k;->C(ILe7/s$b;)V

    return-void
.end method

.method public i(Le7/s$e;)V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->b(Lio/flutter/plugin/editing/k;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lio/flutter/plugin/editing/k;->D(Landroid/view/View;Le7/s$e;)V

    return-void
.end method

.method public j()V
    .locals 2

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->c(Lio/flutter/plugin/editing/k;)Lio/flutter/plugin/editing/k$c;

    move-result-object v0

    iget-object v0, v0, Lio/flutter/plugin/editing/k$c;->a:Lio/flutter/plugin/editing/k$c$a;

    sget-object v1, Lio/flutter/plugin/editing/k$c$a;->PHYSICAL_DISPLAY_PLATFORM_VIEW:Lio/flutter/plugin/editing/k$c$a;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->d(Lio/flutter/plugin/editing/k;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/flutter/plugin/editing/k$a;->a:Lio/flutter/plugin/editing/k;

    invoke-static {v0}, Lio/flutter/plugin/editing/k;->b(Lio/flutter/plugin/editing/k;)Landroid/view/View;

    move-result-object v1

    invoke-static {v0, v1}, Lio/flutter/plugin/editing/k;->e(Lio/flutter/plugin/editing/k;Landroid/view/View;)V

    :goto_0
    return-void
.end method
