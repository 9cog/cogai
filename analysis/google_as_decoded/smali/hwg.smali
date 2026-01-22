.class public final synthetic Lhwg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lhwg;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhwg;->a:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 3

    .line 1
    iget v0, p0, Lhwg;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Void;

    .line 9
    .line 10
    iget-object p0, p0, Lhwg;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/lang/Throwable;

    .line 13
    .line 14
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 20
    .line 21
    iget-object p0, p0, Lhwg;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lhxj;

    .line 24
    .line 25
    invoke-virtual {p0}, Lhxj;->o()Lman;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 31
    .line 32
    sget p1, Liey;->a:I

    .line 33
    .line 34
    iget-object p0, p0, Lhwg;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Lhxj;

    .line 37
    .line 38
    iget-object p1, p0, Lhxj;->d:Liba;

    .line 39
    .line 40
    invoke-virtual {p1}, Liba;->e()Lman;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v2, Liau;

    .line 45
    .line 46
    iget-object p0, p0, Lhxj;->h:Llzc;

    .line 47
    .line 48
    invoke-direct {v2, p1, p0, v1}, Liau;-><init>(Liba;Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p1, Liba;->j:Ljava/util/concurrent/Executor;

    .line 52
    .line 53
    invoke-static {v0, v2, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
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
