.class final Leqa;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lof;


# instance fields
.field final synthetic a:Lmbc;


# direct methods
.method public constructor <init>(Lmbc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Leqa;->a:Lmbc;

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
.method public final bridge synthetic a(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Loe;

    .line 2
    .line 3
    iget p1, p1, Loe;->a:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    sget-object p1, Leqb;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Llpe;

    .line 15
    .line 16
    const-string v0, "onActivityResult"

    .line 17
    .line 18
    const/16 v1, 0xdf

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerClientImpl$3"

    .line 21
    .line 22
    const-string v3, "SurveyManagerClientImpl.java"

    .line 23
    .line 24
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Llpe;

    .line 29
    .line 30
    const-string v0, "Survey uploadded"

    .line 31
    .line 32
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Leqa;->a:Lmbc;

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-virtual {p0, p1}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    iget-object p0, p0, Leqa;->a:Lmbc;

    .line 43
    .line 44
    new-instance p1, Ljava/lang/Exception;

    .line 45
    .line 46
    const-string v0, "Survey cancelled"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lmbc;->n(Ljava/lang/Throwable;)Z

    .line 52
    .line 53
    .line 54
    return-void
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
