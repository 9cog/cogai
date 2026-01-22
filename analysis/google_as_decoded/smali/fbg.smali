.class public final synthetic Lfbg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfbg;->a:I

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
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget p0, p0, Lfbg;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lfcd;

    .line 6
    .line 7
    check-cast p2, Lfcd;

    .line 8
    .line 9
    sget p0, Lfbo;->e:I

    .line 10
    .line 11
    iget p0, p1, Lfcd;->b:F

    .line 12
    .line 13
    iget p1, p2, Lfcd;->b:F

    .line 14
    .line 15
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    :goto_0
    neg-int p0, p0

    .line 20
    return p0

    .line 21
    :cond_0
    check-cast p1, Lfcd;

    .line 22
    .line 23
    check-cast p2, Lfcd;

    .line 24
    .line 25
    sget p0, Lfbo;->e:I

    .line 26
    .line 27
    iget p0, p1, Lfcd;->b:F

    .line 28
    .line 29
    iget p1, p2, Lfcd;->b:F

    .line 30
    .line 31
    invoke-static {p0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    goto :goto_0
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
