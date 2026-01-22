.class public final Landroidx/core/view/p3;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/p3$d;,
        Landroidx/core/view/p3$e;,
        Landroidx/core/view/p3$c;,
        Landroidx/core/view/p3$b;,
        Landroidx/core/view/p3$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/core/view/p3$e;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/core/view/q0;

    invoke-direct {v0, p2}, Landroidx/core/view/q0;-><init>(Landroid/view/View;)V

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt p2, v1, :cond_0

    new-instance p2, Landroidx/core/view/p3$d;

    invoke-direct {p2, p1, p0, v0}, Landroidx/core/view/p3$d;-><init>(Landroid/view/Window;Landroidx/core/view/p3;Landroidx/core/view/q0;)V

    :goto_0
    iput-object p2, p0, Landroidx/core/view/p3;->a:Landroidx/core/view/p3$e;

    goto :goto_1

    :cond_0
    const/16 v1, 0x1a

    if-lt p2, v1, :cond_1

    new-instance p2, Landroidx/core/view/p3$c;

    invoke-direct {p2, p1, v0}, Landroidx/core/view/p3$c;-><init>(Landroid/view/Window;Landroidx/core/view/q0;)V

    goto :goto_0

    :cond_1
    const/16 v1, 0x17

    if-lt p2, v1, :cond_2

    new-instance p2, Landroidx/core/view/p3$b;

    invoke-direct {p2, p1, v0}, Landroidx/core/view/p3$b;-><init>(Landroid/view/Window;Landroidx/core/view/q0;)V

    goto :goto_0

    :cond_2
    new-instance p2, Landroidx/core/view/p3$a;

    invoke-direct {p2, p1, v0}, Landroidx/core/view/p3$a;-><init>(Landroid/view/Window;Landroidx/core/view/q0;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method private constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/core/view/p3$d;

    new-instance v1, Landroidx/core/view/q0;

    invoke-direct {v1, p1}, Landroidx/core/view/q0;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, p0, v1}, Landroidx/core/view/p3$d;-><init>(Landroid/view/WindowInsetsController;Landroidx/core/view/p3;Landroidx/core/view/q0;)V

    iput-object v0, p0, Landroidx/core/view/p3;->a:Landroidx/core/view/p3$e;

    return-void
.end method

.method public static d(Landroid/view/WindowInsetsController;)Landroidx/core/view/p3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Landroidx/core/view/p3;

    invoke-direct {v0, p0}, Landroidx/core/view/p3;-><init>(Landroid/view/WindowInsetsController;)V

    return-object v0
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/core/view/p3;->a:Landroidx/core/view/p3$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/p3$e;->a(Z)V

    return-void
.end method

.method public b(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/core/view/p3;->a:Landroidx/core/view/p3$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/p3$e;->b(Z)V

    return-void
.end method

.method public c(I)V
    .locals 1

    iget-object v0, p0, Landroidx/core/view/p3;->a:Landroidx/core/view/p3$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/p3$e;->c(I)V

    return-void
.end method
