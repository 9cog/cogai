.class public final Lhps;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lhps;->a:I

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget p0, p0, Lhps;->a:I

    .line 2
    .line 3
    const-string v0, "onFailure"

    .line 4
    .line 5
    const-string v1, "Soda.java"

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/google/android/libraries/assistant/soda/Soda;->a:Llob;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llnz;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llnz;

    .line 22
    .line 23
    const-string p1, "com/google/android/libraries/assistant/soda/Soda$1"

    .line 24
    .line 25
    const/16 v2, 0x18e

    .line 26
    .line 27
    invoke-interface {p0, p1, v0, v2, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llnz;

    .line 32
    .line 33
    const-string p1, "Error setting up data provider."

    .line 34
    .line 35
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    sget-object p0, Lcom/google/android/libraries/assistant/soda/Soda;->a:Llob;

    .line 40
    .line 41
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llnz;

    .line 46
    .line 47
    invoke-interface {p0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Llnz;

    .line 52
    .line 53
    const-string p1, "com/google/android/libraries/assistant/soda/Soda$2"

    .line 54
    .line 55
    const/16 v2, 0x485

    .line 56
    .line 57
    invoke-interface {p0, p1, v0, v2, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Llnz;

    .line 62
    .line 63
    const-string p1, "Error tearing down data provider."

    .line 64
    .line 65
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
    .line 69
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget p0, p0, Lhps;->a:I

    .line 2
    .line 3
    const-string p1, "onSuccess"

    .line 4
    .line 5
    const-string v0, "Soda.java"

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/google/android/libraries/assistant/soda/Soda;->a:Llob;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llnz;

    .line 16
    .line 17
    const-string v1, "com/google/android/libraries/assistant/soda/Soda$1"

    .line 18
    .line 19
    const/16 v2, 0x189

    .line 20
    .line 21
    invoke-interface {p0, v1, p1, v2, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llnz;

    .line 26
    .line 27
    const-string p1, "Successfully set up data provider."

    .line 28
    .line 29
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    sget-object p0, Lcom/google/android/libraries/assistant/soda/Soda;->a:Llob;

    .line 34
    .line 35
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Llnz;

    .line 40
    .line 41
    const-string v1, "com/google/android/libraries/assistant/soda/Soda$2"

    .line 42
    .line 43
    const/16 v2, 0x480

    .line 44
    .line 45
    invoke-interface {p0, v1, p1, v2, v0}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Llnz;

    .line 50
    .line 51
    const-string p1, "Successfully tore down data provider."

    .line 52
    .line 53
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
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
