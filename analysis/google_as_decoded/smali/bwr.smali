.class public final Lbwr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lecx;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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
.end method


# virtual methods
.method public final a(I)Ledf;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    const/16 v1, 0x4e20

    .line 5
    .line 6
    if-eq p1, v1, :cond_2

    .line 7
    .line 8
    const/16 v1, 0x4e23

    .line 9
    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    const/16 v1, 0x7530

    .line 13
    .line 14
    if-eq p1, v1, :cond_0

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v1, Lbvn;->a:Lgav;

    .line 19
    .line 20
    sget-object v1, Lbvn;->b:Lgav;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object v1, Lbvn;->a:Lgav;

    .line 24
    .line 25
    sget-object v1, Lbvn;->d:Lgav;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    sget-object v1, Lbvn;->a:Lgav;

    .line 29
    .line 30
    sget-object v1, Lbvn;->a:Lgav;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    sget-object v1, Lbvn;->c:Lgav;

    .line 34
    .line 35
    :goto_0
    if-nez v1, :cond_4

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_4
    new-instance v0, Ledf;

    .line 39
    .line 40
    invoke-direct {v0, v1, p1}, Ledf;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    :goto_1
    if-nez v0, :cond_5

    .line 44
    .line 45
    sget-object v0, Lbws;->a:Llph;

    .line 46
    .line 47
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Llpe;

    .line 52
    .line 53
    const-string v1, "AutofillR: Invalid builtin model %d"

    .line 54
    .line 55
    invoke-interface {v0, v1, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lbwr;->b()Ledf;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_5
    return-object v0
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final b()Ledf;
    .locals 2

    .line 1
    sget-object p0, Lbvn;->a:Lgav;

    .line 2
    .line 3
    sget-object p0, Lbvn;->a:Lgav;

    .line 4
    .line 5
    new-instance v0, Ledf;

    .line 6
    .line 7
    const/16 v1, 0x4e20

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ledf;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    return-object v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
