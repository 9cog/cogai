.class Landroidx/core/view/e3$c$a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/e3$c$a;->onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Landroid/view/View;

.field final synthetic f:Landroidx/core/view/e3;

.field final synthetic g:Landroidx/core/view/e3$a;

.field final synthetic h:Landroid/animation/ValueAnimator;

.field final synthetic i:Landroidx/core/view/e3$c$a;


# direct methods
.method constructor <init>(Landroidx/core/view/e3$c$a;Landroid/view/View;Landroidx/core/view/e3;Landroidx/core/view/e3$a;Landroid/animation/ValueAnimator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Landroidx/core/view/e3$c$a$c;->i:Landroidx/core/view/e3$c$a;

    iput-object p2, p0, Landroidx/core/view/e3$c$a$c;->e:Landroid/view/View;

    iput-object p3, p0, Landroidx/core/view/e3$c$a$c;->f:Landroidx/core/view/e3;

    iput-object p4, p0, Landroidx/core/view/e3$c$a$c;->g:Landroidx/core/view/e3$a;

    iput-object p5, p0, Landroidx/core/view/e3$c$a$c;->h:Landroid/animation/ValueAnimator;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Landroidx/core/view/e3$c$a$c;->e:Landroid/view/View;

    iget-object v1, p0, Landroidx/core/view/e3$c$a$c;->f:Landroidx/core/view/e3;

    iget-object v2, p0, Landroidx/core/view/e3$c$a$c;->g:Landroidx/core/view/e3$a;

    invoke-static {v0, v1, v2}, Landroidx/core/view/e3$c;->l(Landroid/view/View;Landroidx/core/view/e3;Landroidx/core/view/e3$a;)V

    iget-object v0, p0, Landroidx/core/view/e3$c$a$c;->h:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method
