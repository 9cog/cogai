.class Lz1/p$b;
.super Lz1/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz1/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# instance fields
.field a:Lz1/p;


# direct methods
.method constructor <init>(Lz1/p;)V
    .locals 0

    invoke-direct {p0}, Lz1/m;-><init>()V

    iput-object p1, p0, Lz1/p$b;->a:Lz1/p;

    return-void
.end method


# virtual methods
.method public a(Lz1/l;)V
    .locals 1

    iget-object p1, p0, Lz1/p$b;->a:Lz1/p;

    iget-boolean v0, p1, Lz1/p;->Q:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lz1/l;->g0()V

    iget-object p1, p0, Lz1/p$b;->a:Lz1/p;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lz1/p;->Q:Z

    :cond_0
    return-void
.end method

.method public c(Lz1/l;)V
    .locals 2

    iget-object v0, p0, Lz1/p$b;->a:Lz1/p;

    iget v1, v0, Lz1/p;->P:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lz1/p;->P:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lz1/p;->Q:Z

    invoke-virtual {v0}, Lz1/l;->v()V

    :cond_0
    invoke-virtual {p1, p0}, Lz1/l;->V(Lz1/l$f;)Lz1/l;

    return-void
.end method
