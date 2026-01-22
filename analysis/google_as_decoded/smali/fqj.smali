.class public final synthetic Lfqj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/ToDoubleFunction;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfqj;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final applyAsDouble(Ljava/lang/Object;)D
    .locals 0

    .line 1
    iget p0, p0, Lfqj;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lmlr;

    .line 6
    .line 7
    sget p0, Lfqk;->b:I

    .line 8
    .line 9
    iget p0, p1, Lmlr;->b:F

    .line 10
    .line 11
    :goto_0
    float-to-double p0, p0

    .line 12
    return-wide p0

    .line 13
    :cond_0
    check-cast p1, Lmlr;

    .line 14
    .line 15
    sget p0, Lfqk;->b:I

    .line 16
    .line 17
    iget p0, p1, Lmlr;->b:F

    .line 18
    .line 19
    goto :goto_0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
