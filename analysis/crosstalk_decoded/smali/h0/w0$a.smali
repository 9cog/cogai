.class Lh0/w0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh0/w0;->d(Lh0/o0;Ljava/util/Map$Entry;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb0/c<",
        "Lx/a1;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lh0/w0;


# direct methods
.method constructor <init>(Lh0/w0;)V
    .locals 0

    iput-object p1, p0, Lh0/w0$a;->a:Lh0/w0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lx/a1;

    invoke-virtual {p0, p1}, Lh0/w0$a;->c(Lx/a1;)V

    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 2

    const-string v0, "SurfaceProcessorNode"

    const-string v1, "Downstream node failed to provide Surface."

    invoke-static {v0, v1, p1}, Lx/r0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public c(Lx/a1;)V
    .locals 1

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lh0/w0$a;->a:Lh0/w0;

    iget-object v0, v0, Lh0/w0;->a:Lh0/s0;

    invoke-interface {v0, p1}, Lx/b1;->a(Lx/a1;)V

    return-void
.end method
