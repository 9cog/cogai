.class public abstract Lp3/k0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static d(Ljava/lang/String;)Lp3/j0;
    .locals 1

    new-instance p0, Lp3/f0;

    invoke-direct {p0}, Lp3/f0;-><init>()V

    const-string v0, "common"

    invoke-virtual {p0, v0}, Lp3/f0;->d(Ljava/lang/String;)Lp3/j0;

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lp3/j0;->a(Z)Lp3/j0;

    invoke-virtual {p0, v0}, Lp3/j0;->b(I)Lp3/j0;

    return-object p0
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract b()Ljava/lang/String;
.end method

.method public abstract c()Z
.end method
