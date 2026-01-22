.class public Lp;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lce;


# direct methods
.method public constructor <init>(Lce;)V
    .locals 1

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp;->a:Lce;

    .line 10
    .line 11
    return-void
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
.method public final b()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lp;->a:Lce;

    .line 2
    .line 3
    iget-object v0, v0, Lce;->c:Lac;

    .line 4
    .line 5
    iget-object v0, v0, Lac;->P:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, La;->V(Landroid/view/View;)Lcd;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object p0, p0, Lp;->a:Lce;

    .line 16
    .line 17
    iget-object p0, p0, Lce;->a:Lcd;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, p0, :cond_3

    .line 21
    .line 22
    sget-object v2, Lcd;->b:Lcd;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v0, v2, :cond_2

    .line 26
    .line 27
    if-eq p0, v2, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    return v3

    .line 31
    :cond_2
    move v1, v3

    .line 32
    :cond_3
    :goto_1
    return v1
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
