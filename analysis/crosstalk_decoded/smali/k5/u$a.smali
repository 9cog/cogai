.class final enum Lk5/u$a;
.super Lk5/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk5/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lk5/u;-><init>(Ljava/lang/String;ILk5/u$a;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic g(Ls5/a;)Ljava/lang/Number;
    .locals 0

    invoke-virtual {p0, p1}, Lk5/u$a;->i(Ls5/a;)Ljava/lang/Double;

    move-result-object p1

    return-object p1
.end method

.method public i(Ls5/a;)Ljava/lang/Double;
    .locals 2

    invoke-virtual {p1}, Ls5/a;->D()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1
.end method
