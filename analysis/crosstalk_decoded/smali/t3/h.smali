.class public Lt3/h;
.super Lz2/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lz2/k<",
        "Lt3/i;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lt3/i;)V
    .locals 0

    invoke-direct {p0, p1}, Lz2/k;-><init>(Lz2/l;)V

    return-void
.end method


# virtual methods
.method public b()Lt3/j;
    .locals 1

    invoke-virtual {p0}, Lz2/k;->a()Lz2/l;

    move-result-object v0

    check-cast v0, Lt3/i;

    invoke-virtual {v0}, Lt3/i;->b()Lt3/j;

    move-result-object v0

    return-object v0
.end method
