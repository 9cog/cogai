.class public final Ls2/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Ls2/m0;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lu2/a;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lu2/a;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ls2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ls2/t0;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Ls2/e;",
            ">;",
            "Ln7/a<",
            "Ls2/t0;",
            ">;",
            "Ln7/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls2/n0;->a:Ln7/a;

    iput-object p2, p0, Ls2/n0;->b:Ln7/a;

    iput-object p3, p0, Ls2/n0;->c:Ln7/a;

    iput-object p4, p0, Ls2/n0;->d:Ln7/a;

    iput-object p5, p0, Ls2/n0;->e:Ln7/a;

    return-void
.end method

.method public static a(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)Ls2/n0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Ls2/e;",
            ">;",
            "Ln7/a<",
            "Ls2/t0;",
            ">;",
            "Ln7/a<",
            "Ljava/lang/String;",
            ">;)",
            "Ls2/n0;"
        }
    .end annotation

    new-instance v6, Ls2/n0;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Ls2/n0;-><init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V

    return-object v6
.end method

.method public static c(Lu2/a;Lu2/a;Ljava/lang/Object;Ljava/lang/Object;Ln7/a;)Ls2/m0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu2/a;",
            "Lu2/a;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ln7/a<",
            "Ljava/lang/String;",
            ">;)",
            "Ls2/m0;"
        }
    .end annotation

    new-instance v6, Ls2/m0;

    move-object v3, p2

    check-cast v3, Ls2/e;

    move-object v4, p3

    check-cast v4, Ls2/t0;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Ls2/m0;-><init>(Lu2/a;Lu2/a;Ls2/e;Ls2/t0;Ln7/a;)V

    return-object v6
.end method


# virtual methods
.method public b()Ls2/m0;
    .locals 5

    iget-object v0, p0, Ls2/n0;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu2/a;

    iget-object v1, p0, Ls2/n0;->b:Ln7/a;

    invoke-interface {v1}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu2/a;

    iget-object v2, p0, Ls2/n0;->c:Ln7/a;

    invoke-interface {v2}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, p0, Ls2/n0;->d:Ln7/a;

    invoke-interface {v3}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v3

    iget-object v4, p0, Ls2/n0;->e:Ln7/a;

    invoke-static {v0, v1, v2, v3, v4}, Ls2/n0;->c(Lu2/a;Lu2/a;Ljava/lang/Object;Ljava/lang/Object;Ln7/a;)Ls2/m0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Ls2/n0;->b()Ls2/m0;

    move-result-object v0

    return-object v0
.end method
