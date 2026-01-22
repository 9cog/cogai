.class final synthetic Lext;
.super Logn;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 6

    .line 1
    iput p2, p0, Lext;->a:I

    const-class v3, Lexo;

    const-string v4, "postPredictionTargets"

    const-string v5, "postPredictionTargets(Lcom/google/android/apps/miphone/aiai/echo/commons/PredictionUpdate;)V"

    const/4 v1, 0x1

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Logn;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;I[B)V
    .locals 6

    .line 2
    iput p2, p0, Lext;->a:I

    const-class v3, Lexo;

    const-string v4, "postSharesheetPredictionTargets"

    const-string v5, "postSharesheetPredictionTargets(Lcom/google/android/apps/miphone/aiai/echo/commons/PredictionUpdate;)V"

    const/4 v1, 0x1

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Logn;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lext;->a:I

    .line 2
    .line 3
    const-string v1, "p0"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lewx;

    .line 8
    .line 9
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lext;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lexo;

    .line 15
    .line 16
    invoke-interface {p0, p1}, Lexo;->d(Lewx;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Locn;->a:Locn;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lewx;

    .line 23
    .line 24
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lext;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lexo;

    .line 30
    .line 31
    invoke-interface {p0, p1}, Lexo;->c(Lewx;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Locn;->a:Locn;

    .line 35
    .line 36
    return-object p0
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
