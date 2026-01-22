.class public final synthetic Lhaf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Lhal;

.field public final synthetic b:Llgy;


# direct methods
.method public synthetic constructor <init>(Lhal;Llgy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhaf;->a:Lhal;

    .line 5
    .line 6
    iput-object p2, p0, Lhaf;->b:Llgy;

    .line 7
    .line 8
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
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


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lhal;

    .line 2
    .line 3
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 4
    .line 5
    sget-object v1, Lhao;->a:Llph;

    .line 6
    .line 7
    iget-object v1, p0, Lhaf;->a:Lhal;

    .line 8
    .line 9
    iget-object v1, v1, Lhal;->f:Lhdg;

    .line 10
    .line 11
    if-ne v1, v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 14
    .line 15
    sget-object p1, Lmft;->l:Lmft;

    .line 16
    .line 17
    new-instance v0, Lhan;

    .line 18
    .line 19
    invoke-direct {v0, p1, p0}, Lhan;-><init>(Lmft;Landroid/graphics/Rect;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p0, p0, Lhaf;->b:Llgy;

    .line 24
    .line 25
    iget-object v0, p1, Lhal;->f:Lhdg;

    .line 26
    .line 27
    sget-object v1, Lmft;->a:Lmft;

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Llgy;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lmft;

    .line 34
    .line 35
    iget-object p1, p1, Lhal;->e:Landroid/graphics/Rect;

    .line 36
    .line 37
    new-instance v0, Lhan;

    .line 38
    .line 39
    invoke-direct {v0, p0, p1}, Lhan;-><init>(Lmft;Landroid/graphics/Rect;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-object v0
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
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
