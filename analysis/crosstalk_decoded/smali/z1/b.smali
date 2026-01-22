.class public Lz1/b;
.super Lz1/p;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lz1/p;-><init>()V

    invoke-direct {p0}, Lz1/b;->v0()V

    return-void
.end method

.method private v0()V
    .locals 3

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lz1/p;->s0(I)Lz1/p;

    new-instance v1, Lz1/d;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lz1/d;-><init>(I)V

    invoke-virtual {p0, v1}, Lz1/p;->k0(Lz1/l;)Lz1/p;

    move-result-object v1

    new-instance v2, Lz1/c;

    invoke-direct {v2}, Lz1/c;-><init>()V

    invoke-virtual {v1, v2}, Lz1/p;->k0(Lz1/l;)Lz1/p;

    move-result-object v1

    new-instance v2, Lz1/d;

    invoke-direct {v2, v0}, Lz1/d;-><init>(I)V

    invoke-virtual {v1, v2}, Lz1/p;->k0(Lz1/l;)Lz1/p;

    return-void
.end method
