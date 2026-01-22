.class Landroidx/core/view/p$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field final a:Landroidx/lifecycle/g;

.field private b:Landroidx/lifecycle/j;


# direct methods
.method constructor <init>(Landroidx/lifecycle/g;Landroidx/lifecycle/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/core/view/p$a;->a:Landroidx/lifecycle/g;

    iput-object p2, p0, Landroidx/core/view/p$a;->b:Landroidx/lifecycle/j;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/g;->a(Landroidx/lifecycle/k;)V

    return-void
.end method


# virtual methods
.method a()V
    .locals 2

    iget-object v0, p0, Landroidx/core/view/p$a;->a:Landroidx/lifecycle/g;

    iget-object v1, p0, Landroidx/core/view/p$a;->b:Landroidx/lifecycle/j;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/g;->c(Landroidx/lifecycle/k;)V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/core/view/p$a;->b:Landroidx/lifecycle/j;

    return-void
.end method
