.class public final Lq2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Lr2/f;",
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


# direct methods
.method public constructor <init>(Ln7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Lu2/a;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq2/g;->a:Ln7/a;

    return-void
.end method

.method public static a(Lu2/a;)Lr2/f;
    .locals 1

    invoke-static {p0}, Lq2/f;->a(Lu2/a;)Lr2/f;

    move-result-object p0

    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    invoke-static {p0, v0}, Lm2/d;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lr2/f;

    return-object p0
.end method

.method public static b(Ln7/a;)Lq2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Lu2/a;",
            ">;)",
            "Lq2/g;"
        }
    .end annotation

    new-instance v0, Lq2/g;

    invoke-direct {v0, p0}, Lq2/g;-><init>(Ln7/a;)V

    return-object v0
.end method


# virtual methods
.method public c()Lr2/f;
    .locals 1

    iget-object v0, p0, Lq2/g;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu2/a;

    invoke-static {v0}, Lq2/g;->a(Lu2/a;)Lr2/f;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lq2/g;->c()Lr2/f;

    move-result-object v0

    return-object v0
.end method
