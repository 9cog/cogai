.class public Lf2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/lang/Integer;

.field private final c:Ljava/lang/String;

.field private d:Landroidx/core/app/w$e;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Lf2/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/b;->a:Landroid/content/Context;

    iput-object p3, p0, Lf2/b;->b:Ljava/lang/Integer;

    iput-object p2, p0, Lf2/b;->c:Ljava/lang/String;

    new-instance p3, Landroidx/core/app/w$e;

    invoke-direct {p3, p1, p2}, Landroidx/core/app/w$e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const/4 p1, 0x1

    invoke-virtual {p3, p1}, Landroidx/core/app/w$e;->A(I)Landroidx/core/app/w$e;

    move-result-object p1

    iput-object p1, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    const/4 p1, 0x0

    invoke-direct {p0, p4, p1}, Lf2/b;->e(Lf2/d;Z)V

    return-void
.end method

.method private b()Landroid/app/PendingIntent;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnspecifiedImmutableFlag"
        }
    .end annotation

    iget-object v0, p0, Lf2/b;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    iget-object v1, p0, Lf2/b;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v1, 0x10200000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const/high16 v1, 0x8000000

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x17

    if-le v2, v3, :cond_0

    const/high16 v1, 0xc000000

    :cond_0
    iget-object v2, p0, Lf2/b;->a:Landroid/content/Context;

    const/4 v3, 0x0

    invoke-static {v2, v3, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v1
.end method

.method private c(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2

    iget-object v0, p0, Lf2/b;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v1, p0, Lf2/b;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, p2, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method private e(Lf2/d;Z)V
    .locals 3

    invoke-virtual {p1}, Lf2/d;->c()Lf2/a;

    move-result-object v0

    invoke-virtual {v0}, Lf2/a;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lf2/d;->c()Lf2/a;

    move-result-object v1

    invoke-virtual {v1}, Lf2/a;->a()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lf2/b;->c(Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    const-string v1, "ic_launcher.png"

    const-string v2, "mipmap"

    invoke-direct {p0, v1, v2}, Lf2/b;->c(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object v1, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    invoke-virtual {p1}, Lf2/d;->e()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/core/app/w$e;->n(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/core/app/w$e;->E(I)Landroidx/core/app/w$e;

    move-result-object v0

    invoke-virtual {p1}, Lf2/d;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/core/app/w$e;->m(Ljava/lang/CharSequence;)Landroidx/core/app/w$e;

    move-result-object v0

    invoke-direct {p0}, Lf2/b;->b()Landroid/app/PendingIntent;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/core/app/w$e;->l(Landroid/app/PendingIntent;)Landroidx/core/app/w$e;

    move-result-object v0

    invoke-virtual {p1}, Lf2/d;->h()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/core/app/w$e;->y(Z)Landroidx/core/app/w$e;

    move-result-object v0

    iput-object v0, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    invoke-virtual {p1}, Lf2/d;->a()Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v0, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/core/app/w$e;->j(I)Landroidx/core/app/w$e;

    move-result-object p1

    iput-object p1, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    :cond_1
    if-eqz p2, :cond_2

    iget-object p1, p0, Lf2/b;->a:Landroid/content/Context;

    invoke-static {p1}, Landroidx/core/app/c1;->f(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object p1

    iget-object p2, p0, Lf2/b;->b:Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    iget-object v0, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    invoke-virtual {v0}, Landroidx/core/app/w$e;->c()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroidx/core/app/c1;->h(ILandroid/app/Notification;)V

    :cond_2
    return-void
.end method


# virtual methods
.method public a()Landroid/app/Notification;
    .locals 1

    iget-object v0, p0, Lf2/b;->d:Landroidx/core/app/w$e;

    invoke-virtual {v0}, Landroidx/core/app/w$e;->c()Landroid/app/Notification;

    move-result-object v0

    return-object v0
.end method

.method public d(Ljava/lang/String;)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lf2/b;->a:Landroid/content/Context;

    invoke-static {v0}, Landroidx/core/app/c1;->f(Landroid/content/Context;)Landroidx/core/app/c1;

    move-result-object v0

    new-instance v1, Landroid/app/NotificationChannel;

    iget-object v2, p0, Lf2/b;->c:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-direct {v1, v2, p1, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    invoke-virtual {v1, v3}, Landroid/app/NotificationChannel;->setLockscreenVisibility(I)V

    invoke-virtual {v0, v1}, Landroidx/core/app/c1;->e(Landroid/app/NotificationChannel;)V

    :cond_0
    return-void
.end method

.method public f(Lf2/d;Z)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lf2/b;->e(Lf2/d;Z)V

    return-void
.end method
