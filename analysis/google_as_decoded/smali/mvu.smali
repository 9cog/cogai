.class final Lmvu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmog;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lmvu;->a:I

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
.method public final synthetic a(I)Ljava/lang/Object;
    .locals 3

    .line 1
    iget p0, p0, Lmvu;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz p0, :cond_4

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    if-eq p1, v2, :cond_1

    .line 11
    .line 12
    if-eq p1, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v0, Lmvs;->c:Lmvs;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object v0, Lmvs;->b:Lmvs;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    sget-object v0, Lmvs;->a:Lmvs;

    .line 22
    .line 23
    :goto_0
    if-nez v0, :cond_3

    .line 24
    .line 25
    sget-object p0, Lmvs;->d:Lmvs;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_3
    return-object v0

    .line 29
    :cond_4
    if-eqz p1, :cond_7

    .line 30
    .line 31
    if-eq p1, v2, :cond_6

    .line 32
    .line 33
    if-eq p1, v1, :cond_5

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_5
    sget-object v0, Lmvw;->c:Lmvw;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_6
    sget-object v0, Lmvw;->b:Lmvw;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_7
    sget-object v0, Lmvw;->a:Lmvw;

    .line 43
    .line 44
    :goto_1
    if-nez v0, :cond_8

    .line 45
    .line 46
    sget-object p0, Lmvw;->d:Lmvw;

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_8
    return-object v0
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
