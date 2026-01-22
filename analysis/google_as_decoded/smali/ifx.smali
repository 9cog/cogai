.class public final synthetic Lifx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljzm;


# direct methods
.method public synthetic constructor <init>(Ljzm;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lifx;->b:Ljzm;

    .line 5
    .line 6
    iput p2, p0, Lifx;->a:I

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
    iget-object v0, p0, Lifx;->b:Ljzm;

    .line 2
    .line 3
    check-cast p1, Ljava/util/List;

    .line 4
    .line 5
    iget p0, p0, Lifx;->a:I

    .line 6
    .line 7
    iget-object v1, v0, Ljzm;->g:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-interface {v1}, Lhzw;->e()Lman;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lifs;

    .line 14
    .line 15
    invoke-direct {v2, v0, p1, p0}, Lifs;-><init>(Ljzm;Ljava/util/List;I)V

    .line 16
    .line 17
    .line 18
    iget-object p0, v0, Ljzm;->c:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {v1, v2, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
    .line 25
.end method
