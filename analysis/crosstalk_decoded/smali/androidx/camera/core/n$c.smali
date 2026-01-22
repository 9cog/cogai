.class public final Landroidx/camera/core/n$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field private static final a:Li0/c;

.field private static final b:Landroidx/camera/core/impl/j1;

.field private static final c:Lx/z;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Li0/c$a;

    invoke-direct {v0}, Li0/c$a;-><init>()V

    sget-object v1, Li0/a;->c:Li0/a;

    invoke-virtual {v0, v1}, Li0/c$a;->d(Li0/a;)Li0/c$a;

    move-result-object v0

    sget-object v1, Li0/d;->c:Li0/d;

    invoke-virtual {v0, v1}, Li0/c$a;->f(Li0/d;)Li0/c$a;

    move-result-object v0

    invoke-virtual {v0}, Li0/c$a;->a()Li0/c;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/n$c;->a:Li0/c;

    sget-object v1, Lx/z;->d:Lx/z;

    sput-object v1, Landroidx/camera/core/n$c;->c:Lx/z;

    new-instance v2, Landroidx/camera/core/n$b;

    invoke-direct {v2}, Landroidx/camera/core/n$b;-><init>()V

    const/4 v3, 0x4

    invoke-virtual {v2, v3}, Landroidx/camera/core/n$b;->i(I)Landroidx/camera/core/n$b;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroidx/camera/core/n$b;->j(I)Landroidx/camera/core/n$b;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/camera/core/n$b;->h(Li0/c;)Landroidx/camera/core/n$b;

    move-result-object v0

    sget-object v2, Landroidx/camera/core/impl/v2$b;->IMAGE_CAPTURE:Landroidx/camera/core/impl/v2$b;

    invoke-virtual {v0, v2}, Landroidx/camera/core/n$b;->f(Landroidx/camera/core/impl/v2$b;)Landroidx/camera/core/n$b;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/camera/core/n$b;->g(Lx/z;)Landroidx/camera/core/n$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/camera/core/n$b;->e()Landroidx/camera/core/impl/j1;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/n$c;->b:Landroidx/camera/core/impl/j1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Landroidx/camera/core/impl/j1;
    .locals 1

    sget-object v0, Landroidx/camera/core/n$c;->b:Landroidx/camera/core/impl/j1;

    return-object v0
.end method
