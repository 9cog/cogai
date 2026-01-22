.class final Lag;
.super Lam;
.source "PG"

# interfaces
.implements Lty;
.implements Ltz;
.implements Lbx;
.implements Lby;
.implements Lack;
.implements Lny;
.implements Lom;
.implements Lajg;
.implements Lbi;
.implements Lvz;


# instance fields
.field final synthetic a:Lah;


# direct methods
.method public constructor <init>(Lah;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lag;->a:Lah;

    .line 2
    .line 3
    new-instance v0, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1, p1, v0}, Lam;-><init>(Landroid/app/Activity;Landroid/content/Context;Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final J()Laaz;
    .locals 0

    .line 1
    iget-object p0, p0, Lag;->a:Lah;

    .line 2
    .line 3
    iget-object p0, p0, Lah;->d:Laaz;

    .line 4
    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final a(I)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lag;->a:Lah;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lah;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final au()Lchy;
    .locals 0

    .line 1
    iget-object p0, p0, Lag;->a:Lah;

    .line 2
    .line 3
    invoke-virtual {p0}, Lni;->au()Lchy;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final av()Lbdx;
    .locals 0

    .line 1
    iget-object p0, p0, Lag;->a:Lah;

    .line 2
    .line 3
    invoke-virtual {p0}, Lni;->av()Lbdx;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lag;->a:Lah;

    .line 2
    .line 3
    invoke-virtual {p0}, Lah;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final c()V
    .locals 0

    .line 1
    iget-object p0, p0, Lag;->a:Lah;

    .line 2
    .line 3
    invoke-virtual {p0}, Lni;->invalidateOptionsMenu()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final d()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
