.class public abstract Lq3/jh;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static d(Ljava/lang/String;)Lq3/ih;
    .locals 1

    new-instance v0, Lq3/dh;

    invoke-direct {v0}, Lq3/dh;-><init>()V

    invoke-virtual {v0, p0}, Lq3/dh;->d(Ljava/lang/String;)Lq3/ih;

    const/4 p0, 0x1

    invoke-virtual {v0, p0}, Lq3/ih;->a(Z)Lq3/ih;

    invoke-virtual {v0, p0}, Lq3/ih;->b(I)Lq3/ih;

    return-object v0
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract b()Ljava/lang/String;
.end method

.method public abstract c()Z
.end method
