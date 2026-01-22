.class public final Lq2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Lr2/x;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ls2/d;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lr2/f;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lu2/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Landroid/content/Context;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lr2/f;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq2/i;->a:Ln7/a;

    iput-object p2, p0, Lq2/i;->b:Ln7/a;

    iput-object p3, p0, Lq2/i;->c:Ln7/a;

    iput-object p4, p0, Lq2/i;->d:Ln7/a;

    return-void
.end method

.method public static a(Ln7/a;Ln7/a;Ln7/a;Ln7/a;)Lq2/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Landroid/content/Context;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lr2/f;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;)",
            "Lq2/i;"
        }
    .end annotation

    new-instance v0, Lq2/i;

    invoke-direct {v0, p0, p1, p2, p3}, Lq2/i;-><init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V

    return-object v0
.end method

.method public static c(Landroid/content/Context;Ls2/d;Lr2/f;Lu2/a;)Lr2/x;
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lq2/h;->a(Landroid/content/Context;Ls2/d;Lr2/f;Lu2/a;)Lr2/x;

    move-result-object p0

    const-string p1, "Cannot return null from a non-@Nullable @Provides method"

    invoke-static {p0, p1}, Lm2/d;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lr2/x;

    return-object p0
.end method


# virtual methods
.method public b()Lr2/x;
    .locals 4

    iget-object v0, p0, Lq2/i;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Lq2/i;->b:Ln7/a;

    invoke-interface {v1}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls2/d;

    iget-object v2, p0, Lq2/i;->c:Ln7/a;

    invoke-interface {v2}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr2/f;

    iget-object v3, p0, Lq2/i;->d:Ln7/a;

    invoke-interface {v3}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu2/a;

    invoke-static {v0, v1, v2, v3}, Lq2/i;->c(Landroid/content/Context;Ls2/d;Lr2/f;Lu2/a;)Lr2/x;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lq2/i;->b()Lr2/x;

    move-result-object v0

    return-object v0
.end method
