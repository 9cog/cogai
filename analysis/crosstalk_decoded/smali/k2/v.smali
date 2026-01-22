.class public final Lk2/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Lk2/t;",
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
            "Lq2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lr2/r;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lr2/v;",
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
            "Lq2/e;",
            ">;",
            "Ln7/a<",
            "Lr2/r;",
            ">;",
            "Ln7/a<",
            "Lr2/v;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk2/v;->a:Ln7/a;

    iput-object p2, p0, Lk2/v;->b:Ln7/a;

    iput-object p3, p0, Lk2/v;->c:Ln7/a;

    iput-object p4, p0, Lk2/v;->d:Ln7/a;

    iput-object p5, p0, Lk2/v;->e:Ln7/a;

    return-void
.end method

.method public static a(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)Lk2/v;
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
            "Lq2/e;",
            ">;",
            "Ln7/a<",
            "Lr2/r;",
            ">;",
            "Ln7/a<",
            "Lr2/v;",
            ">;)",
            "Lk2/v;"
        }
    .end annotation

    new-instance v6, Lk2/v;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lk2/v;-><init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V

    return-object v6
.end method

.method public static c(Lu2/a;Lu2/a;Lq2/e;Lr2/r;Lr2/v;)Lk2/t;
    .locals 7

    new-instance v6, Lk2/t;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lk2/t;-><init>(Lu2/a;Lu2/a;Lq2/e;Lr2/r;Lr2/v;)V

    return-object v6
.end method


# virtual methods
.method public b()Lk2/t;
    .locals 5

    iget-object v0, p0, Lk2/v;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu2/a;

    iget-object v1, p0, Lk2/v;->b:Ln7/a;

    invoke-interface {v1}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu2/a;

    iget-object v2, p0, Lk2/v;->c:Ln7/a;

    invoke-interface {v2}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq2/e;

    iget-object v3, p0, Lk2/v;->d:Ln7/a;

    invoke-interface {v3}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr2/r;

    iget-object v4, p0, Lk2/v;->e:Ln7/a;

    invoke-interface {v4}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lr2/v;

    invoke-static {v0, v1, v2, v3, v4}, Lk2/v;->c(Lu2/a;Lu2/a;Lq2/e;Lr2/r;Lr2/v;)Lk2/t;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lk2/v;->b()Lk2/t;

    move-result-object v0

    return-object v0
.end method
