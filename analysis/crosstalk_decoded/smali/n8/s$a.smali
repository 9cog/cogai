.class public abstract Ln8/s$a;
.super Ln8/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln8/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ln8/b<",
        "Ln8/s;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Ln8/s;

.field public c:Ln8/s;


# direct methods
.method public constructor <init>(Ln8/s;)V
    .locals 0

    invoke-direct {p0}, Ln8/b;-><init>()V

    iput-object p1, p0, Ln8/s$a;->b:Ln8/s;

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ln8/s;

    invoke-virtual {p0, p1, p2}, Ln8/s$a;->e(Ln8/s;Ljava/lang/Object;)V

    return-void
.end method

.method public e(Ln8/s;Ljava/lang/Object;)V
    .locals 2

    if-nez p2, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_1

    iget-object v0, p0, Ln8/s$a;->b:Ln8/s;

    goto :goto_1

    :cond_1
    iget-object v0, p0, Ln8/s$a;->c:Ln8/s;

    :goto_1
    if-eqz v0, :cond_2

    invoke-static {}, Ln8/s;->g()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v1

    invoke-static {v1, p1, p0, v0}, Landroidx/concurrent/futures/b;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    iget-object p1, p0, Ln8/s$a;->b:Ln8/s;

    iget-object p2, p0, Ln8/s$a;->c:Ln8/s;

    invoke-static {p2}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    invoke-static {p1, p2}, Ln8/s;->e(Ln8/s;Ln8/s;)V

    :cond_2
    return-void
.end method
